package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes3.dex */
public final class e implements com.tencent.mm.plugin.sns.ui.widget.f {

    /* renamed from: a */
    public final /* synthetic */ v0 f161137a;

    /* renamed from: b */
    public final /* synthetic */ SnsInfo f161138b;

    public e(v0 v0Var, SnsInfo snsInfo) {
        this.f161137a = v0Var;
        this.f161138b = snsInfo;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.f
    public void a(boolean z16, Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$bindComponentModel$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$bindComponentModel$1");
        boolean zB = kotlin.jvm.internal.o.b(snsInfo != null ? snsInfo.getSnsId() : null, snsInfo2 != null ? snsInfo2.getSnsId() : null);
        v0 v0Var = this.f161137a;
        if (zB) {
            if (v0Var.C() != null && v0Var.B() != null && v0Var.L() != null) {
                SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                float fQ = is4.a.q(v0Var.f161199p);
                if (v0Var.G() <= 0) {
                    TextView textViewB = v0Var.B();
                    int measuredHeight = textViewB != null ? textViewB.getMeasuredHeight() : -2;
                    SnsMethodCalculate.markStartTimeMs("setMeasureDescHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                    v0Var.f161201r = measuredHeight;
                    SnsMethodCalculate.markEndTimeMs("setMeasureDescHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                }
                if (v0Var.H() <= 0) {
                    TextView textViewC = v0Var.C();
                    int measuredHeight2 = textViewC != null ? textViewC.getMeasuredHeight() : -2;
                    SnsMethodCalculate.markStartTimeMs("setMeasureTitleHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                    v0Var.f161200q = measuredHeight2;
                    SnsMethodCalculate.markEndTimeMs("setMeasureTitleHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                }
                if (v0Var.G() <= 0) {
                    m2.e(v0Var.j(), "get a error config!", null);
                    TextView textViewL = v0Var.L();
                    int measuredHeight3 = textViewL != null ? textViewL.getMeasuredHeight() : -2;
                    SnsMethodCalculate.markStartTimeMs("setMeasureDescHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                    v0Var.f161201r = measuredHeight3;
                    SnsMethodCalculate.markEndTimeMs("setMeasureDescHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                }
                m2.j(v0Var.j(), "measureDescHeight = " + v0Var.G() + "  measureTitleHeight = " + v0Var.H(), null);
                if (v0Var.G() <= 0) {
                    m2.s(v0Var.j(), "a error measureDescHeight!", null);
                    SnsMethodCalculate.markStartTimeMs("setMeasureDescHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                    v0Var.f161201r = -2;
                    SnsMethodCalculate.markEndTimeMs("setMeasureDescHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                }
                if (v0Var.H() <= 0) {
                    m2.s(v0Var.j(), "a error measureTitleHeight!", null);
                    SnsMethodCalculate.markStartTimeMs("setMeasureTitleHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                    v0Var.f161200q = -2;
                    SnsMethodCalculate.markEndTimeMs("setMeasureTitleHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
                }
                TextView textViewC2 = v0Var.C();
                ViewGroup.LayoutParams layoutParams = textViewC2 != null ? textViewC2.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = v0Var.H();
                }
                TextView textViewB2 = v0Var.B();
                ViewGroup.LayoutParams layoutParams2 = textViewB2 != null ? textViewB2.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    layoutParams2.height = v0Var.G();
                }
                TextView textViewL2 = v0Var.L();
                ViewGroup.LayoutParams layoutParams3 = textViewL2 != null ? textViewL2.getLayoutParams() : null;
                if (layoutParams3 != null) {
                    layoutParams3.height = v0Var.G();
                }
                TextView textViewC3 = v0Var.C();
                kotlin.jvm.internal.o.d(textViewC3);
                androidx.core.widget.a0.b(textViewC3, 1, (int) (v0Var.D(14) * fQ), 1, 0);
                TextView textViewB3 = v0Var.B();
                kotlin.jvm.internal.o.d(textViewB3);
                androidx.core.widget.a0.b(textViewB3, 1, (int) (v0Var.D(13) * fQ), 1, 0);
                TextView textViewL3 = v0Var.L();
                kotlin.jvm.internal.o.d(textViewL3);
                androidx.core.widget.a0.b(textViewL3, 1, (int) (fQ * v0Var.D(13)), 1, 0);
            }
            EdgeAlphaFrameLayout edgeAlphaFrameLayoutF = v0Var.F();
            if (edgeAlphaFrameLayoutF != null) {
                edgeAlphaFrameLayoutF.a(0.0f, 0.0f, v0Var.D(0), v0Var.D(6), v0Var.D(0), v0Var.D(8), v0Var.D(0), v0Var.D(6));
            }
            String strJ = v0Var.j();
            StringBuilder sb6 = new StringBuilder("try processAnim! ");
            sb6.append(v0Var.J());
            sb6.append(' ');
            SnsInfo snsInfo3 = this.f161138b;
            sb6.append(snsInfo3 != null ? snsInfo3.getSnsId() : null);
            m2.j(strJ, sb6.toString(), null);
            int iJ = v0Var.J();
            if (iJ == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, 0);
                v0.x(v0Var);
            } else if (iJ == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, 1);
                v0.z(v0Var);
            } else if (iJ == 3) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, 2);
                v0.y(v0Var);
            }
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$bindComponentModel$1");
        } else {
            m2.e(v0Var.j(), "multiView on predraw snsId is not equals!", null);
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$bindComponentModel$1");
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$bindComponentModel$1");
    }
}
