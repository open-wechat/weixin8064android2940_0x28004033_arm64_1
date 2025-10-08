package com.tencent.mars.app;

import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.d0;

/* loaded from: classes11.dex */
public class Context {
    private static final String TAG = "MicroMsg.MMContext";
    public static final String libMarsBase = "wechatbase";
    public static final String libMarsMM = "wechatmm";
    public static final String libMarsNetwork = "wechatnetwork";
    private long nativeHandle = 0;
    private BridgeMap interfaceMap = new BridgeMap();

    public Context(String str) {
        if (!d0.d("wechatbase")) {
            getClass().getClassLoader();
            d0.n("wechatbase");
        }
        OnJniCreateContext(str);
    }

    private native void OnJniAddManager(String str, Object obj);

    private native void OnJniCreateContext(String str);

    private native void OnJniCreateContextFromHandle(long j16);

    private native void OnJniDestroyContext();

    private native long OnJniGetManager(String str);

    private native int OnJniInit();

    private native void OnJniRemoveManager(String str, Object obj);

    private native int OnJniUnInit();

    public <T> void addManager(Class<T> cls, BaseManager baseManager) {
        if (baseManager == null) {
            m2.e(TAG, "mars2 addManager fail. empty manager. clazz:%s, process:%s", cls.getName(), z.f51272c);
            return;
        }
        m2.j(TAG, "mars2 addManager clazz:%s, process:%s", cls.getName(), z.f51272c);
        OnJniAddManager(cls.getName(), baseManager);
        this.interfaceMap.put(baseManager.getNativeHandle(), baseManager);
    }

    public <T extends BaseManager> T getManager(Class<T> cls) {
        cls.getName();
        boolean z16 = x8.f182599a;
        Object objTransfer = this.interfaceMap.transfer(OnJniGetManager(cls.getName()), cls.getName());
        if (objTransfer != null) {
            return (T) objTransfer;
        }
        return null;
    }

    public long getNativeHandle() {
        return this.nativeHandle;
    }

    public int init() {
        return OnJniInit();
    }

    public void onDestroy() {
        OnJniDestroyContext();
        this.nativeHandle = -1L;
    }

    public <T> void removeManager(Class<T> cls, BaseManager baseManager) {
        if (baseManager == null) {
            m2.e(TAG, "mars2 removeManager fail. empty manager. clazz:%s, process:%s", cls.getName(), z.f51272c);
            return;
        }
        m2.j(TAG, "mars2 removeManager clazz:%s, process:%s", cls.getName(), z.f51272c);
        OnJniRemoveManager(cls.getName(), baseManager);
        this.interfaceMap.delete(baseManager);
    }

    public int unInit() {
        return OnJniUnInit();
    }

    public Context(long j16) {
        OnJniCreateContextFromHandle(j16);
    }
}
