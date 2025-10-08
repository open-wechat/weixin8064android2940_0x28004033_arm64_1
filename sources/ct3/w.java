package ct3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ag6;

/* loaded from: classes4.dex */
public final class w extends ot3.s {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DynamicCanvasPageUI f205938e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(DynamicCanvasPageUI dynamicCanvasPageUI) {
        super(2883);
        this.f205938e = dynamicCanvasPageUI;
    }

    @Override // ot3.s
    public void b(int i16, n1 n1Var) {
        com.tencent.mm.protobuf.f fVarA;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI$updateUxInfo$1");
        m2.j("NetSceneEnd", "complete update ux info , the error code is " + i16, null);
        if (i16 == 0 && (n1Var instanceof vx3.n)) {
            try {
                fVarA = ot3.t.a(n1Var);
            } catch (Throwable unused) {
            }
            if (!(fVarA instanceof ag6)) {
                fVarA = null;
            }
            ag6 ag6Var = (ag6) fVarA;
            String str = ag6Var != null ? ag6Var.f394766d : null;
            if (str == null) {
                str = "";
            }
            qs3.l lVarV4 = this.f205938e.v4();
            lVarV4.getClass();
            SnsMethodCalculate.markStartTimeMs("setUpdatedUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            lVarV4.f315176e = str;
            SnsMethodCalculate.markEndTimeMs("setUpdatedUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            m2.j("NetSceneEnd", "the update ux info is ".concat(str), null);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI$updateUxInfo$1");
    }
}
