package uu3;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f375827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q84 f375828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f375829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f375830g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f375831h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f375832i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i16, q84 q84Var, o0 o0Var, int i17, kotlin.jvm.internal.h0 h0Var, FrameLayout frameLayout) {
        super(0);
        this.f375827d = i16;
        this.f375828e = q84Var;
        this.f375829f = o0Var;
        this.f375830g = i17;
        this.f375831h = h0Var;
        this.f375832i = frameLayout;
    }

    @Override // di5.a
    public Object invoke() {
        float f16;
        FrameLayout frameLayoutM;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$3");
        q84 q84Var = this.f375828e;
        o0 o0Var = this.f375829f;
        int i16 = this.f375827d;
        if ((i16 == 5 || i16 == 15) && q84Var != null) {
            o0Var.B().b().setVisibility(0);
            MaskImageView maskImageViewE = o0Var.E();
            if (maskImageViewE != null) {
                maskImageViewE.settouchEnable(false);
            }
            SnsMethodCalculate.markStartTimeMs("setMIsVideoStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            o0Var.f375951v = true;
            SnsMethodCalculate.markEndTimeMs("setMIsVideoStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        } else {
            o0Var.B().b().setVisibility(8);
            MaskImageView maskImageViewE2 = o0Var.E();
            if (maskImageViewE2 != null) {
                maskImageViewE2.settouchEnable(true);
            }
            SnsMethodCalculate.markStartTimeMs("setMIsVideoStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            o0Var.f375951v = false;
            SnsMethodCalculate.markEndTimeMs("setMIsVideoStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        }
        ViewParent parent = o0Var.B().c().getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(o0Var.B().c());
        }
        int i17 = this.f375830g;
        s84 s84Var = q84Var.f408109p;
        float f17 = (i17 * s84Var.f409682e) / s84Var.f409681d;
        d3 d3VarC = o0Var.C();
        if (d3VarC != null) {
            SnsMethodCalculate.markStartTimeMs("getMainElementHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            f16 = d3VarC.B;
            SnsMethodCalculate.markEndTimeMs("getMainElementHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        } else {
            f16 = -1.0f;
        }
        if (f16 > 0.0f) {
            d3 d3VarC2 = o0Var.C();
            if (d3VarC2 != null) {
                SnsMethodCalculate.markStartTimeMs("getMainElementHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                f17 = d3VarC2.B;
                SnsMethodCalculate.markEndTimeMs("getMainElementHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            } else {
                f17 = -1.0f;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(o0Var.j(), "init mainContainer size, w=" + i17 + ", h=" + f17, null);
        d3 d3VarC3 = o0Var.C();
        if (d3VarC3 != null && (frameLayoutM = d3VarC3.m()) != null) {
            frameLayoutM.addView(o0Var.B().c(), i17, (int) f17);
        }
        d3 d3VarC4 = o0Var.C();
        if ((d3VarC4 != null ? d3VarC4.h() : 0) >= 101) {
            ViewGroup.LayoutParams layoutParams = o0Var.B().c().getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = 17;
            }
            o0Var.B().c().requestLayout();
        }
        d3 d3VarC5 = o0Var.C();
        int iH = d3VarC5 != null ? d3VarC5.h() : 0;
        kotlin.jvm.internal.h0 h0Var = this.f375831h;
        if (iH < 101) {
            o0.x(o0Var, (h3) h0Var.f292782d);
            if (o0Var.G() != 0) {
                Object objE = o0Var.B().e();
                FrameLayout frameLayout = this.f375832i;
                frameLayout.setTag(objE);
                com.tencent.mm.plugin.sns.ui.listener.i iVarF = o0Var.B().f();
                frameLayout.setOnClickListener(iVarF != null ? iVarF.S : null);
            }
            MaskImageView maskImageViewE3 = o0Var.E();
            if (maskImageViewE3 != null) {
                maskImageViewE3.setTag(o0Var.B().e());
            }
            MaskImageView maskImageViewE4 = o0Var.E();
            if (maskImageViewE4 != null) {
                maskImageViewE4.setOnClickListener(new f(o0Var));
            }
            o0Var.B().b().setTag(o0Var.B().e());
            o0Var.B().b().setOnClickListener(new g(o0Var));
        } else {
            h hVar = new h(o0Var, h0Var);
            SnsMethodCalculate.markStartTimeMs("runWithSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
            SnsMethodCalculate.markStartTimeMs("beginSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            SnsMethodCalculate.markEndTimeMs("beginSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
            hVar.invoke();
            SnsMethodCalculate.markStartTimeMs("endSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
            SnsMethodCalculate.markEndTimeMs("endSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
            SnsMethodCalculate.markEndTimeMs("runWithSection", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$3");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$3");
        return f0Var;
    }
}
