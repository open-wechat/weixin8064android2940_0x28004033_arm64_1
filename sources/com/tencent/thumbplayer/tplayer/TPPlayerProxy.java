package com.tencent.thumbplayer.tplayer;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPThreadAnnotations;
import com.tencent.thumbplayer.utils.TPThreadSwitch;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes11.dex */
public class TPPlayerProxy implements InvocationHandler {
    private TPPlayer mPlayer;
    private TPThreadSwitch mSwitch;

    public TPPlayerProxy(TPPlayer tPPlayer) {
        this.mPlayer = tPPlayer;
        this.mSwitch = new TPThreadSwitch(tPPlayer.getTag(), this.mPlayer.getLooper(), this.mPlayer);
    }

    private Object[] beforeSetDataSource(Object[] objArr) throws IOException {
        Object obj = objArr[0];
        if (obj != null && (obj instanceof ParcelFileDescriptor)) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                objArr[0] = ParcelFileDescriptor.fromFd(parcelFileDescriptor.detachFd());
                parcelFileDescriptor.close();
            } catch (Exception e16) {
                TPLogUtil.e(this.mPlayer.getTag(), "setDataSource, fromFd has exception:" + e16.toString());
            }
        } else if (obj != null && (obj instanceof AssetFileDescriptor)) {
            try {
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                objArr[0] = new AssetFileDescriptor(ParcelFileDescriptor.fromFd(assetFileDescriptor.getParcelFileDescriptor().detachFd()), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                assetFileDescriptor.close();
            } catch (Exception e17) {
                TPLogUtil.e(this.mPlayer.getTag(), "setDataSource, fromFd has exception:" + e17.toString());
            }
        }
        return objArr;
    }

    private Object dealThreadSwitch(Method method, Object[] objArr) throws IOException {
        String name = method.getName();
        if (name.equals("setDataSource")) {
            objArr = beforeSetDataSource(objArr);
        }
        if (method.getReturnType().getName().equals("void")) {
            this.mSwitch.dealThreadSwitch(name, objArr);
            return null;
        }
        Object objDealThreadSwitchWithResult = this.mSwitch.dealThreadSwitchWithResult(name, objArr);
        TPLogUtil.i(this.mPlayer.getTag(), "dealThreadSwitch: " + name + ", var count:" + getVarCount(objArr) + ", result:" + objDealThreadSwitchWithResult);
        return objDealThreadSwitchWithResult;
    }

    private int getVarCount(Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    private boolean isNeedSwitchThread(Method method, Object[] objArr) {
        return TPThreadAnnotations.getMethod(this.mPlayer.getClass(), method.getName(), objArr) != null;
    }

    public Object getProxyInstance() {
        return Proxy.newProxyInstance(this.mPlayer.getClass().getClassLoader(), this.mPlayer.getClass().getInterfaces(), this);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return !isNeedSwitchThread(method, objArr) ? method.invoke(this.mPlayer, objArr) : dealThreadSwitch(method, objArr);
    }
}
