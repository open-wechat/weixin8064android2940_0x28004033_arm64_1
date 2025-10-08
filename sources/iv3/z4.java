package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;

/* loaded from: classes4.dex */
public final class z4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f273130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(c6 c6Var, Continuation continuation) {
        super(2, continuation);
        this.f273130d = c6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
        z4 z4Var = new z4(this.f273130d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
        return z4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
        Object objInvokeSuspend = ((z4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strC;
        PAGFile pAGFileC;
        zx3.a aVar;
        zx3.j jVarB;
        String strA;
        zx3.a aVar2;
        zx3.j jVarB2;
        String strC2;
        zx3.a aVar3;
        zx3.k kVarA;
        String strA2;
        zx3.a aVar4;
        zx3.k kVarA2;
        String strC3;
        RfxPagFile rfxPagFileD;
        zx3.a aVar5;
        zx3.j jVarB3;
        String strA3;
        zx3.a aVar6;
        zx3.j jVarB4;
        String strC4;
        zx3.a aVar7;
        zx3.k kVarA3;
        String strA4;
        zx3.a aVar8;
        zx3.k kVarA4;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
        uh5.a aVar9 = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c6 c6Var = this.f273130d;
        MMPAGView mMPAGViewC = c6.C(c6Var);
        boolean z16 = mMPAGViewC != null && mMPAGViewC.getUseRfx();
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str = "";
        if (z16) {
            if (oj.C()) {
                String strJ = c6Var.j();
                zx3.c cVarZ = c6.z(c6Var);
                if (cVarZ == null || (aVar6 = cVarZ.f447927n) == null || (jVarB4 = aVar6.b()) == null || (strC3 = jVarB4.c()) == null) {
                    strC3 = "";
                }
                zx3.c cVarZ2 = c6.z(c6Var);
                if (cVarZ2 != null && (aVar5 = cVarZ2.f447927n) != null && (jVarB3 = aVar5.b()) != null && (strA3 = jVarB3.a()) != null) {
                    str = strA3;
                }
                rfxPagFileD = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.d(strJ, strC3, str);
            } else {
                String strJ2 = c6Var.j();
                zx3.c cVarZ3 = c6.z(c6Var);
                if (cVarZ3 == null || (aVar8 = cVarZ3.f447927n) == null || (kVarA4 = aVar8.a()) == null || (strC4 = kVarA4.c()) == null) {
                    strC4 = "";
                }
                zx3.c cVarZ4 = c6.z(c6Var);
                if (cVarZ4 != null && (aVar7 = cVarZ4.f447927n) != null && (kVarA3 = aVar7.a()) != null && (strA4 = kVarA3.a()) != null) {
                    str = strA4;
                }
                rfxPagFileD = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.d(strJ2, strC4, str);
            }
            if (rfxPagFileD == null) {
                com.tencent.mm.sdk.platformtools.m2.e(c6Var.j(), "initPAGView, PAGFile read error or isNotResumed!", null);
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
                return f0Var;
            }
            MMPAGView mMPAGViewC2 = c6.C(c6Var);
            if (mMPAGViewC2 != null) {
                mMPAGViewC2.setComposition(rfxPagFileD);
            }
            MMPAGView mMPAGViewC3 = c6.C(c6Var);
            if (mMPAGViewC3 != null) {
                mMPAGViewC3.setProgress(0.0d);
            }
            MMPAGView mMPAGViewC4 = c6.C(c6Var);
            if (mMPAGViewC4 != null) {
                mMPAGViewC4.setRepeatCount(0);
            }
            MMPAGView mMPAGViewC5 = c6.C(c6Var);
            if (mMPAGViewC5 != null) {
                mMPAGViewC5.setScaleMode(3);
            }
            SnsMethodCalculate.markStartTimeMs("access$setMIsPAGValid$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            c6Var.M = true;
            SnsMethodCalculate.markEndTimeMs("access$setMIsPAGValid$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        } else {
            if (oj.C()) {
                String strJ3 = c6Var.j();
                zx3.c cVarZ5 = c6.z(c6Var);
                if (cVarZ5 == null || (aVar2 = cVarZ5.f447927n) == null || (jVarB2 = aVar2.b()) == null || (strC = jVarB2.c()) == null) {
                    strC = "";
                }
                zx3.c cVarZ6 = c6.z(c6Var);
                if (cVarZ6 != null && (aVar = cVarZ6.f447927n) != null && (jVarB = aVar.b()) != null && (strA = jVarB.a()) != null) {
                    str = strA;
                }
                pAGFileC = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.c(strJ3, strC, str);
            } else {
                String strJ4 = c6Var.j();
                zx3.c cVarZ7 = c6.z(c6Var);
                if (cVarZ7 == null || (aVar4 = cVarZ7.f447927n) == null || (kVarA2 = aVar4.a()) == null || (strC2 = kVarA2.c()) == null) {
                    strC2 = "";
                }
                zx3.c cVarZ8 = c6.z(c6Var);
                if (cVarZ8 != null && (aVar3 = cVarZ8.f447927n) != null && (kVarA = aVar3.a()) != null && (strA2 = kVarA.a()) != null) {
                    str = strA2;
                }
                pAGFileC = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.c(strJ4, strC2, str);
            }
            if (pAGFileC == null) {
                com.tencent.mm.sdk.platformtools.m2.e(c6Var.j(), "initPAGView, PAGFile read error or isNotResumed!", null);
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
                return f0Var;
            }
            MMPAGView mMPAGViewC6 = c6.C(c6Var);
            if (mMPAGViewC6 != null) {
                mMPAGViewC6.setComposition(pAGFileC);
            }
            MMPAGView mMPAGViewC7 = c6.C(c6Var);
            if (mMPAGViewC7 != null) {
                mMPAGViewC7.setProgress(0.0d);
            }
            MMPAGView mMPAGViewC8 = c6.C(c6Var);
            if (mMPAGViewC8 != null) {
                mMPAGViewC8.setRepeatCount(0);
            }
            MMPAGView mMPAGViewC9 = c6.C(c6Var);
            if (mMPAGViewC9 != null) {
                mMPAGViewC9.setScaleMode(3);
            }
            SnsMethodCalculate.markStartTimeMs("access$setMIsPAGValid$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            c6Var.M = true;
            SnsMethodCalculate.markEndTimeMs("access$setMIsPAGValid$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initPAGView$1");
        return f0Var;
    }
}
