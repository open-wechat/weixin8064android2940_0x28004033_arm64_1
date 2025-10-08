package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f273011d;

    public s5(c6 c6Var) {
        this.f273011d = c6Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1$2");
        oh5.l lVar = (oh5.l) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1$2");
        Boolean bool = (Boolean) lVar.f319907d;
        boolean zBooleanValue = ((Boolean) lVar.f319908e).booleanValue();
        c6 c6Var = this.f273011d;
        String strJ = c6Var.j();
        StringBuilder sb6 = new StringBuilder("icon play observe liked is ");
        sb6.append(bool);
        sb6.append(", isPlaying is ");
        sb6.append(zBooleanValue);
        sb6.append(", mIsDoPAGPlaying is ");
        SnsMethodCalculate.markStartTimeMs("access$getMIsDoPAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        boolean z16 = c6Var.K;
        SnsMethodCalculate.markEndTimeMs("access$getMIsDoPAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        sb6.append(z16);
        sb6.append(", mIsPAGValid is ");
        SnsMethodCalculate.markStartTimeMs("access$getMIsPAGValid$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        boolean z17 = c6Var.M;
        SnsMethodCalculate.markEndTimeMs("access$getMIsPAGValid$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        sb6.append(z17);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        boolean zB = kotlin.jvm.internal.o.b(bool, Boolean.TRUE);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zB) {
            WeImageView weImageViewB = c6.B(c6Var);
            if (weImageViewB != null) {
                weImageViewB.setVisibility(8);
            }
            WeImageView weImageViewA = c6.A(c6Var);
            if (weImageViewA != null) {
                weImageViewA.setVisibility(0);
            }
            SnsMethodCalculate.markStartTimeMs("access$stopPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            c6Var.J();
            SnsMethodCalculate.markEndTimeMs("access$stopPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            SnsMethodCalculate.markStartTimeMs("access$setMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            c6Var.L = false;
            SnsMethodCalculate.markEndTimeMs("access$setMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$getMIsPAGValid$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            boolean z18 = c6Var.M;
            SnsMethodCalculate.markEndTimeMs("access$getMIsPAGValid$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            if (!z18) {
                WeImageView weImageViewB2 = c6.B(c6Var);
                if (weImageViewB2 != null) {
                    weImageViewB2.setVisibility(0);
                }
                WeImageView weImageViewA2 = c6.A(c6Var);
                if (weImageViewA2 != null) {
                    weImageViewA2.setVisibility(8);
                }
                SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1$2");
                SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1$2");
                return f0Var;
            }
            SnsMethodCalculate.markStartTimeMs("access$getMIsPlayingState$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            kotlinx.coroutines.flow.i2 i2Var = c6Var.f272741J;
            SnsMethodCalculate.markEndTimeMs("access$getMIsPlayingState$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            boolean zBooleanValue2 = ((Boolean) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).booleanValue();
            k5 k5Var = c6Var.P;
            if (zBooleanValue2) {
                SnsMethodCalculate.markStartTimeMs("access$getMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                boolean z19 = c6Var.L;
                SnsMethodCalculate.markEndTimeMs("access$getMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                if (z19) {
                    WeImageView weImageViewB3 = c6.B(c6Var);
                    if (weImageViewB3 != null) {
                        weImageViewB3.setVisibility(8);
                    }
                    WeImageView weImageViewA3 = c6.A(c6Var);
                    if (weImageViewA3 != null) {
                        weImageViewA3.setVisibility(8);
                    }
                    SnsMethodCalculate.markStartTimeMs("access$resumePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    SnsMethodCalculate.markStartTimeMs("resumePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    MMPAGView mMPAGViewG = c6Var.G();
                    if (mMPAGViewG != null) {
                        mMPAGViewG.setVisibility(0);
                    }
                    if (c6Var.K) {
                        com.tencent.mm.sdk.platformtools.m2.s(c6Var.j(), "resumePAGPlay return", null);
                        SnsMethodCalculate.markEndTimeMs("resumePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    } else {
                        c6Var.K = true;
                        MMPAGView mMPAGViewG2 = c6Var.G();
                        if (mMPAGViewG2 != null) {
                            mMPAGViewG2.post(new q5(c6Var));
                        }
                        SnsMethodCalculate.markEndTimeMs("resumePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    }
                    SnsMethodCalculate.markEndTimeMs("access$resumePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                } else {
                    WeImageView weImageViewB4 = c6.B(c6Var);
                    if (weImageViewB4 != null) {
                        weImageViewB4.setVisibility(0);
                    }
                    WeImageView weImageViewA4 = c6.A(c6Var);
                    if (weImageViewA4 != null) {
                        weImageViewA4.setVisibility(8);
                    }
                    SnsMethodCalculate.markStartTimeMs("access$startPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    SnsMethodCalculate.markStartTimeMs("startPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    MMPAGView mMPAGViewG3 = c6Var.G();
                    if (mMPAGViewG3 != null) {
                        mMPAGViewG3.setProgress(0.0d);
                    }
                    MMPAGView mMPAGViewG4 = c6Var.G();
                    if (mMPAGViewG4 != null) {
                        mMPAGViewG4.setVisibility(0);
                    }
                    if (c6Var.K) {
                        com.tencent.mm.sdk.platformtools.m2.s(c6Var.j(), "startPAGPlay return", null);
                        SnsMethodCalculate.markEndTimeMs("startPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    } else {
                        c6Var.K = true;
                        MMPAGView mMPAGViewG5 = c6Var.G();
                        if (mMPAGViewG5 != null) {
                            mMPAGViewG5.a(k5Var);
                        }
                        MMPAGView mMPAGViewG6 = c6Var.G();
                        if (mMPAGViewG6 != null) {
                            mMPAGViewG6.post(new a6(c6Var));
                        }
                        SnsMethodCalculate.markEndTimeMs("startPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    }
                    SnsMethodCalculate.markEndTimeMs("access$startPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                }
                SnsMethodCalculate.markStartTimeMs("access$setMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                c6Var.L = true;
                SnsMethodCalculate.markEndTimeMs("access$setMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
            } else {
                SnsMethodCalculate.markStartTimeMs("access$getMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                boolean z26 = c6Var.L;
                SnsMethodCalculate.markEndTimeMs("access$getMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                if (z26) {
                    WeImageView weImageViewB5 = c6.B(c6Var);
                    if (weImageViewB5 != null) {
                        weImageViewB5.setVisibility(8);
                    }
                    WeImageView weImageViewA5 = c6.A(c6Var);
                    if (weImageViewA5 != null) {
                        weImageViewA5.setVisibility(8);
                    }
                    SnsMethodCalculate.markStartTimeMs("access$pausePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    SnsMethodCalculate.markStartTimeMs("pausePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    MMPAGView mMPAGViewG7 = c6Var.G();
                    if (mMPAGViewG7 != null) {
                        mMPAGViewG7.setVisibility(0);
                    }
                    MMPAGView mMPAGViewG8 = c6Var.G();
                    if (mMPAGViewG8 != null) {
                        mMPAGViewG8.i(k5Var);
                    }
                    MMPAGView mMPAGViewG9 = c6Var.G();
                    if (mMPAGViewG9 != null) {
                        mMPAGViewG9.j(c6Var.O);
                    }
                    if (c6Var.K) {
                        c6Var.K = false;
                        MMPAGView mMPAGViewG10 = c6Var.G();
                        if (mMPAGViewG10 != null) {
                            mMPAGViewG10.post(new p5(c6Var));
                        }
                        SnsMethodCalculate.markEndTimeMs("pausePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s(c6Var.j(), "pausePAGPlay return", null);
                        SnsMethodCalculate.markEndTimeMs("pausePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    }
                    SnsMethodCalculate.markEndTimeMs("access$pausePAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                } else {
                    WeImageView weImageViewB6 = c6.B(c6Var);
                    if (weImageViewB6 != null) {
                        weImageViewB6.setVisibility(0);
                    }
                    WeImageView weImageViewA6 = c6.A(c6Var);
                    if (weImageViewA6 != null) {
                        weImageViewA6.setVisibility(8);
                    }
                    SnsMethodCalculate.markStartTimeMs("access$stopPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    c6Var.J();
                    SnsMethodCalculate.markEndTimeMs("access$stopPAGPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    SnsMethodCalculate.markStartTimeMs("access$setMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                    c6Var.L = false;
                    SnsMethodCalculate.markEndTimeMs("access$setMResumePAGPlaying$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1$2");
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$setAttitudeViewUI$1$2");
        return f0Var;
    }
}
