package com.tencent.thumbplayer.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class TPThreadSwitch {
    private static final int API_CALL_TIME_OUT_MS = 500;
    private static final boolean ENV_DEBUG = false;
    private Class<?> mClass;
    private EventHandler mEventHandler;
    private Object mHandleListener;
    private TPReadWriteLock mLock = new TPReadWriteLock();
    private String mLogTag;
    private Looper mLooper;

    public class EventHandler extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            TPThreadSwitch.this.handleEventMessage(message);
        }

        private EventHandler(Looper looper) {
            super(looper);
        }
    }

    public static class MessageParams {
        Object params;
        TPFutureResult result;

        private MessageParams() {
        }
    }

    public TPThreadSwitch(String str, Looper looper, Object obj) {
        this.mLogTag = str;
        this.mLooper = looper;
        this.mEventHandler = new EventHandler(this.mLooper);
        this.mHandleListener = obj;
        Class<?> cls = obj.getClass();
        this.mClass = cls;
        if (TPThreadAnnotations.register(cls, 0)) {
            return;
        }
        TPLogUtil.e(this.mLogTag, "Register " + this.mClass.getName() + " @ThreadSwitch method failed, version: 2.33.0.1206");
        throw new RuntimeException("register @ThreadSwitch method failed, player can not work");
    }

    private Object dealResult(String str, Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        String name = TPThreadAnnotations.getMethod(this.mClass, str, getMethodParams(obj2)).getReturnType().getName();
        if (name.equals(DownloadSetting.TYPE_BOOLEAN)) {
            return Boolean.FALSE;
        }
        if (name.equals("int")) {
            return 0;
        }
        if (name.equals("long")) {
            return 0L;
        }
        if (name.equals("float")) {
            return Float.valueOf(0.0f);
        }
        return null;
    }

    private Object[] getMethodParams(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof MessageParams)) {
            return (Object[]) obj;
        }
        Object obj2 = ((MessageParams) obj).params;
        if (obj2 == null) {
            return null;
        }
        return (Object[]) obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEventMessage(Message message) {
        if (this.mHandleListener == null) {
            TPLogUtil.e(this.mLogTag, "handle listener is null, return");
        } else {
            invokeMethod(message.what, message.obj);
        }
    }

    private boolean internalMessage(int i16, Object obj) {
        return internalMessage(i16, 0, 0, obj, false, false, 0L);
    }

    private Object internalMessageLock(int i16, int i17, int i18, Object obj, boolean z16, boolean z17, long j16) {
        TPFutureResult tPFutureResult = new TPFutureResult();
        MessageParams messageParams = new MessageParams();
        messageParams.params = obj;
        messageParams.result = tPFutureResult;
        internalMessage(i16, i17, i18, messageParams, z16, z17, j16);
        return tPFutureResult.getResult(500L);
    }

    private void invokeMethod(int i16, Object obj) {
        TPFutureResult tPFutureResult = obj instanceof MessageParams ? ((MessageParams) obj).result : null;
        Method methodByMsgId = TPThreadAnnotations.getMethodByMsgId(this.mClass, i16);
        if (methodByMsgId == null) {
            TPLogUtil.e(this.mLogTag, "invokeMethod, handle method name is empty, msg:" + i16);
            if (tPFutureResult != null) {
                tPFutureResult.setException(new RuntimeException("invokeMethod, handle method name is empty"));
                return;
            }
            return;
        }
        try {
            Object objInvoke = methodByMsgId.getParameterTypes().length == 0 ? methodByMsgId.invoke(this.mHandleListener, new Object[0]) : methodByMsgId.invoke(this.mHandleListener, getMethodParams(obj));
            if (tPFutureResult != null) {
                tPFutureResult.setResult(objInvoke);
            }
        } catch (InvocationTargetException e16) {
            TPLogUtil.e(this.mLogTag, "invokeMethod " + methodByMsgId.getName() + " has excecption: " + e16.getTargetException().toString());
            if (tPFutureResult == null) {
                return;
            }
            if (e16.getTargetException() instanceof IllegalArgumentException) {
                tPFutureResult.setException(new IllegalArgumentException("invokeMethod " + methodByMsgId.getName() + " failed, params invalid", e16.getCause()));
                return;
            }
            if (!(e16.getTargetException() instanceof IllegalStateException)) {
                tPFutureResult.setException(e16.getTargetException());
                return;
            }
            tPFutureResult.setException(new IllegalStateException("invokeMethod " + methodByMsgId.getName() + " failed, state invalid", e16.getCause()));
        } catch (Exception e17) {
            TPLogUtil.e(this.mLogTag, "invokeMethod " + methodByMsgId.getName() + " has excecption: " + e17.toString());
            if (tPFutureResult != null) {
                tPFutureResult.setException(e17);
            }
        }
    }

    private boolean isSameLooper() {
        return Looper.myLooper() == this.mLooper;
    }

    private String messageToCommand(int i16) {
        String api = TPThreadAnnotations.getApi(this.mClass, i16);
        if (!TextUtils.isEmpty(api) && !api.equals(Platform.UNKNOWN)) {
            return api;
        }
        return i16 + " not find";
    }

    private void recycle() {
        this.mEventHandler.removeCallbacksAndMessages(null);
    }

    public Object dealThreadSwitch(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            TPLogUtil.e(this.mLogTag, "dealThreadSwitch failed , methodName is null");
            throw new RuntimeException("dealThreadSwitch failed , methodName is null");
        }
        int methodMsgId = TPThreadAnnotations.getMethodMsgId(this.mClass, str, getMethodParams(obj));
        if (methodMsgId >= 0) {
            boolean zRemoveRepeat = TPThreadAnnotations.removeRepeat(this.mClass, methodMsgId);
            boolean zCheckObj = TPThreadAnnotations.checkObj(this.mClass, methodMsgId);
            if (TPThreadAnnotations.isNeedWait(this.mClass, methodMsgId)) {
                return internalMessageLock(methodMsgId, 0, 0, obj, zCheckObj, zRemoveRepeat, 0L);
            }
            internalMessage(methodMsgId, 0, 0, obj, zCheckObj, zRemoveRepeat, 0L);
            return null;
        }
        TPLogUtil.e(this.mLogTag, "dealThreadSwitch failed , not match method:" + str);
        throw new RuntimeException("dealThreadSwitch failed , not match method:" + str);
    }

    public Object dealThreadSwitchWithResult(String str, Object obj) {
        return dealResult(str, dealThreadSwitch(str, obj), obj);
    }

    private boolean internalMessage(int i16, int i17, int i18, Object obj, boolean z16, boolean z17, long j16) {
        if (this.mEventHandler == null) {
            TPLogUtil.e(this.mLogTag, messageToCommand(i16) + " , send failed , handler null");
            return false;
        }
        if (z16 && obj == null) {
            TPLogUtil.e(this.mLogTag, messageToCommand(i16) + ", send failed , params null");
            return false;
        }
        if (!this.mLooper.getThread().isAlive()) {
            TPLogUtil.e(this.mLogTag, messageToCommand(i16) + ", send failed , thread had dead");
            return false;
        }
        if (!isSameLooper()) {
            this.mLock.readLock().lock();
        }
        if (z17) {
            this.mEventHandler.removeMessages(i16);
        }
        Message messageObtainMessage = this.mEventHandler.obtainMessage();
        messageObtainMessage.what = i16;
        messageObtainMessage.arg1 = i17;
        messageObtainMessage.arg2 = i18;
        messageObtainMessage.obj = obj;
        if (isSameLooper()) {
            handleEventMessage(messageObtainMessage);
            return true;
        }
        this.mEventHandler.sendMessageDelayed(messageObtainMessage, j16);
        this.mLock.readLock().unlock();
        return true;
    }
}
