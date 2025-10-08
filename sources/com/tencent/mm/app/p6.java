package com.tencent.mm.app;

import android.content.SharedPreferences;
import java.lang.Thread;

/* loaded from: classes9.dex */
public class p6 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final /* synthetic */ r6 f50998a;

    public p6(r6 r6Var) {
        this.f50998a = r6Var;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th6) {
        if (af5.c.c(this.f50998a.f51153a)) {
            if ((th6 instanceof NoClassDefFoundError) || (th6 instanceof VerifyError) || (th6 instanceof IncompatibleClassChangeError) || (th6 instanceof InternalError)) {
                r6 r6Var = this.f50998a;
                if (r6Var.f51156d) {
                    try {
                        SharedPreferences sharedPreferences = r6Var.f51153a.getApplication().getSharedPreferences("tinker_ensurance_info", 4);
                        synchronized (this.f50998a) {
                            if (!this.f50998a.f51155c) {
                                int i16 = sharedPreferences.getInt("tinker_crash_count", 0);
                                if (i16 > 3) {
                                    String str = vj0.a.f383343c + "_clean_patch_count";
                                    sharedPreferences.edit().putInt(str, sharedPreferences.getInt(str, 0) + 1).putInt("tinker_crash_count", 0).commit();
                                    af5.c.a(this.f50998a.f51153a);
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TinkerEnsuranceOnFault", "[tomys] clean patch by ensurance logic!!", null);
                                    com.tencent.mm.sdk.platformtools.m2.c();
                                } else {
                                    sharedPreferences.edit().putInt("tinker_crash_count", i16 + 1).commit();
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TinkerEnsuranceOnFault", th7, "[-] Exception occurred.", new Object[0]);
                        com.tencent.mm.sdk.platformtools.m2.c();
                    }
                }
            }
        }
    }
}
