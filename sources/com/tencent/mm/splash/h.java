package com.tencent.mm.splash;

import android.os.Handler;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class h implements Runnable {
    @Override // java.lang.Runnable
    public void run() throws NoSuchFieldException, SecurityException {
        j.d("WxSplash.Splash", "verify mH callback hack, result failed!.", new Object[0]);
        j.f183175s.a(675L, 32L, 1L);
        try {
            Object objF = j.f(j.f183159c);
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(objF == q.f183189a);
            j.d("WxSplash.Splash", "spy, activityThread %s", objArr);
            Field declaredField = objF.getClass().getDeclaredField("mH");
            declaredField.setAccessible(true);
            Handler handler = (Handler) declaredField.get(objF);
            Object[] objArr2 = new Object[1];
            objArr2[0] = Boolean.valueOf(handler == q.f183190b);
            j.d("WxSplash.Splash", "spy, ActivityThread_mH %s", objArr2);
            Field declaredField2 = Handler.class.getDeclaredField("mCallback");
            declaredField2.setAccessible(true);
            Handler.Callback callback = (Handler.Callback) declaredField2.get(handler);
            Object[] objArr3 = new Object[2];
            objArr3[0] = Boolean.valueOf(callback == q.f183193e);
            objArr3[1] = callback;
            j.d("WxSplash.Splash", "spy, callback %s %s", objArr3);
        } catch (Exception e16) {
            j.e(e16, "spy failed.");
        }
    }
}
