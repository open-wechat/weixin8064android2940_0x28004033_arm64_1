package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class c5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f182003d;

    /* renamed from: e */
    public final /* synthetic */ String f182004e;

    /* renamed from: f */
    public final /* synthetic */ long f182005f;

    /* renamed from: g */
    public final /* synthetic */ long f182006g;

    /* renamed from: h */
    public final /* synthetic */ d5 f182007h;

    public c5(d5 d5Var, Context context, String str, long j16, long j17) {
        this.f182007h = d5Var;
        this.f182003d = context;
        this.f182004e = str;
        this.f182005f = j16;
        this.f182006g = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f182003d;
        String str = this.f182004e;
        d5 d5Var = this.f182007h;
        d5Var.getClass();
        long j16 = this.f182006g;
        long j17 = this.f182005f;
        try {
            if (Math.abs(j16 - j17) > 10 || j16 - d5Var.f182028a <= 1 || x8.K0(str) || (!(str.toLowerCase().contains("screenshot") || str.contains("\u622a\u5c4f") || str.contains("\u622a\u56fe")) || str.equals(d5Var.f182029b))) {
                j17 = 0;
                str = null;
            } else {
                d5Var.f182028a = j16;
                d5Var.f182029b = str;
            }
            if (x8.K0(str)) {
                return;
            }
            m2.j("MicroMsg.ScreenShotUtil", "summerscreenshot added path: " + str + ", time: " + j17, null);
            WeakReference weakReference = e5.f182054f;
            i7 i7Var = weakReference != null ? (i7) weakReference.get() : null;
            if (i7Var != null) {
                i7Var.t0(str, j17, false);
                return;
            }
            if (e5.f182053e != null) {
                context.getContentResolver().unregisterContentObserver(e5.f182053e);
                e5.f182053e = null;
            }
            WeakReference weakReference2 = e5.f182054f;
            if (weakReference2 != null) {
                weakReference2.clear();
                e5.f182054f = null;
            }
            m2.j("MicroMsg.ScreenShotUtil", "summerscreenshot unregisterContentObserver callback is null 2", null);
        } catch (Throwable th6) {
            m2.s("MicroMsg.ScreenShotUtil", "summerscreenshot fail e:" + th6.getMessage(), null);
        }
    }
}
