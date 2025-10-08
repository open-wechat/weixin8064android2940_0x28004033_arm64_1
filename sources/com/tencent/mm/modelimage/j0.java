package com.tencent.mm.modelimage;

import com.tencent.mm.autogen.mmdata.rpt.ImageIdErrorStruct;
import com.tencent.mm.repairer.config.global.RepairerConfigImageIdErrorReport;
import com.tencent.mm.sdk.platformtools.r4;
import nt0.kc;

/* loaded from: classes7.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f66950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f66951e;

    public j0(o0 o0Var, long j16, long j17) {
        this.f66950d = j16;
        this.f66951e = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        r4 r4Var = n0.f66996b;
        long j16 = r4Var.getLong("last_report_time", 0L);
        long jC = kc.c();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigImageIdErrorReport()) != 1 || jC - j16 <= 86400000) {
            return;
        }
        r4Var.putLong("last_report_time", jC);
        ImageIdErrorStruct imageIdErrorStruct = new ImageIdErrorStruct();
        imageIdErrorStruct.f55635e = this.f66950d;
        imageIdErrorStruct.f55634d = this.f66951e;
        imageIdErrorStruct.f55636f = 1;
        imageIdErrorStruct.k();
        imageIdErrorStruct.o();
    }
}
