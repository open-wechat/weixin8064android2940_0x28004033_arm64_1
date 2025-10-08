package qs3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import wq4.k2;

/* loaded from: classes4.dex */
public final class z extends ot3.s {

    /* renamed from: e */
    public final /* synthetic */ di5.a f339597e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f339598f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(di5.a aVar, di5.a aVar2) {
        super(4679);
        this.f339597e = aVar;
        this.f339598f = aVar2;
    }

    @Override // ot3.s
    public void b(int i16, n1 n1Var) {
        com.tencent.mm.protobuf.f fVarA;
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghAntiCheatingUtil$doAntiCheating$1$1");
        if (i16 == 0 && (n1Var instanceof vx3.a)) {
            try {
                fVarA = ot3.t.a(n1Var);
            } catch (Throwable unused) {
            }
            if (!(fVarA instanceof k2)) {
                fVarA = null;
            }
            k2 k2Var = (k2) fVarA;
            if (k2Var != null) {
                int i17 = k2Var.f402823d;
                int i18 = k2Var.f402825f;
                m2.j("SnsAd.VangoghAntiAbuseUtil", "the canvasAuthFailed is " + i17 + ", cleanLocalCache is " + i18, null);
                if (i17 != 0 || i18 == 2) {
                    di5.a aVar = this.f339597e;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 113);
                }
                if (i18 != 0) {
                    di5.a aVar2 = this.f339598f;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 112);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("SnsAd.VangoghAntiAbuseUtil", "the response is null, it consider that ad doesn't abuse", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghAntiCheatingUtil$doAntiCheating$1$1");
    }
}
