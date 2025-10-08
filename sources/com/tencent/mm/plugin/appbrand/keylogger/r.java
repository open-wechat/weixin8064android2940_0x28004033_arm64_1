package com.tencent.mm.plugin.appbrand.keylogger;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.report.quality.u1;
import wk5.i0;

/* loaded from: classes8.dex */
public class r implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79302a;

    public r(v vVar, String str) {
        this.f79302a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.keylogger.u
    public void a(y81.e eVar) {
        u1 u1Var = (u1) eVar;
        String str = this.f79302a;
        if (str == null) {
            u1Var.getClass();
            return;
        }
        String[] strArrB = u1Var.c().b();
        if (strArrB == null) {
            strArrB = new String[0];
        }
        int length = strArrB.length;
        for (int i16 = 0; i16 < length; i16++) {
            String str2 = strArrB[i16];
            if (i0.w(str2 == null ? "" : str2, str, false)) {
                u1.f83278a.c().remove(str2);
            }
        }
        u1Var.c().putBoolean(str, true);
        u1Var.c().putLong(str.concat("_PROCESS_START_TICK"), SystemClock.elapsedRealtime());
        u1Var.c().remove(str.concat("_RUNNING_RESOURCE_PREPARING"));
    }
}
