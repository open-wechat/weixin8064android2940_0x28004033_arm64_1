package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o6 implements rr4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f154800a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f154801b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f154802c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f154803d;

    public o6(z zVar, int i16, int i17, boolean z16) {
        this.f154800a = zVar;
        this.f154801b = i16;
        this.f154802c = i17;
        this.f154803d = z16;
    }

    @Override // rr4.e
    public void a(sr4.a aVar) {
        byte[] bArr;
        sy3.j jVarB;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler$checkFakeVideoIsError$getBackgroundVideoCallback$1");
        z zVar = this.f154800a;
        if (aVar != null) {
            StringBuilder sb6 = new StringBuilder("info workType >> ");
            sb6.append(aVar.f358396a);
            sb6.append(", confirmRemuxTime: ");
            long j16 = aVar.f358398c;
            sb6.append(j16);
            sb6.append(", muxCode: ");
            int i16 = aVar.f358401f;
            sb6.append(i16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", sb6.toString(), null);
            boolean z16 = j16 > 0 && System.currentTimeMillis() - j16 > 180000;
            boolean z17 = j16 > 0 && System.currentTimeMillis() - j16 > 600000;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", "time check: " + z16 + ", timeOut: " + z17, null);
            int i17 = this.f154801b;
            if (i16 == 0 && z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", "checkFakeVideoIsError >> remux success", null);
                ((a8$$a) zVar).a(false);
                ((oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class))).da(aVar.f358397b, aVar.f358398c, aVar.f358402g, aVar.f358401f);
                SnsMethodCalculate.markStartTimeMs("access$checkToCommit", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
                SnsMethodCalculate.markStartTimeMs("checkToCommit", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", "checkToCommit", null);
                String str = aVar.f358399d;
                if (com.tencent.mm.vfs.w6.k(str) && (bArr = aVar.f358404i) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", "go to commit", null);
                    sy3.j jVarD = new sy3.j().d(i17, bArr);
                    if (jVarD != null && (jVarB = jVarD.b(str, aVar.f358400e)) != null) {
                        jVarB.c();
                    }
                }
                SnsMethodCalculate.markEndTimeMs("checkToCommit", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
                SnsMethodCalculate.markEndTimeMs("access$checkToCommit", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
                SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler$checkFakeVideoIsError$getBackgroundVideoCallback$1");
                return;
            }
            if (i16 == 1002 && z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", "checkFakeVideoIsError >> remux error", null);
                ((a8$$a) zVar).a(true);
                ((oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class))).da(aVar.f358397b, aVar.f358398c, aVar.f358402g, aVar.f358401f);
                SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler$checkFakeVideoIsError$getBackgroundVideoCallback$1");
                return;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", "checkFakeVideoIsError >> isTimeOut", null);
                SnsMethodCalculate.markStartTimeMs("updateWorkTimeOut", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
                int i18 = this.f154802c;
                if (this.f154803d) {
                    js0.g8 g8Var = (js0.g8) ((zj0.o0) bv4.n0.c(zj0.o0.class));
                    g8Var.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j(g8Var.f283510d, "updateWorkTimeOut >> snsLocalId: " + i17 + ", createTime: " + i18, null);
                    kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new js0.c8(i17, i18, g8Var, null), 2, null);
                } else {
                    oc4.x xVar = (oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class));
                    xVar.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j(xVar.f317919d, "updateWorkTimeOut >> snsLocalId: " + i17 + ", createTime: " + i18, null);
                    kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new oc4.t(i17, i18, xVar, null), 2, null);
                }
                SnsMethodCalculate.markEndTimeMs("updateWorkTimeOut", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler");
            }
            ((a8$$a) zVar).a(z17);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineFakeViewHandler", "checkFakeVideoIsError >> is null", null);
            ((a8$$a) zVar).a(true);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.model.SnsTimeLineFakeViewHandler$checkFakeVideoIsError$getBackgroundVideoCallback$1");
    }
}
