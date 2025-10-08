package uu3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f375716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f375717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f375718f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f375719g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o0 o0Var, kotlin.jvm.internal.h0 h0Var, FrameLayout frameLayout, SnsInfo snsInfo) {
        super(0);
        this.f375716d = o0Var;
        this.f375717e = h0Var;
        this.f375718f = frameLayout;
        this.f375719g = snsInfo;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup.MarginLayoutParams layoutParams;
        e3 e3VarB;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$1");
        d3 d3VarC = this.f375716d.C();
        if (d3VarC != null) {
            kotlin.jvm.internal.h0 h0Var = this.f375717e;
            o0 o0Var = this.f375716d;
            SnsInfo snsInfo = this.f375719g;
            if (h0Var.f292782d != null && o0Var.G() == 0) {
                z3 z3VarA = z3.f376104e.a();
                String snsId = snsInfo.getSnsId();
                if (snsId == null) {
                    snsId = "";
                }
                q4 q4Var = new q4((h3) h0Var.f292782d, d3VarC, snsInfo.getAdXml().xml);
                SnsMethodCalculate.markStartTimeMs("cacheViewById", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                synchronized (z3VarA.f376106a) {
                    try {
                        if (z3VarA.f376106a.size() >= 5) {
                            com.tencent.mm.sdk.platformtools.m2.s("DynamicView.Preloader", "cacheViewById but size > 5! : ".concat(snsId), null);
                        } else if (z3VarA.f()) {
                            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.Preloader", "context is finishing when cache", null);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Preloader", "cacheViewById: ".concat(snsId), null);
                            z3VarA.f376106a.put(snsId, q4Var);
                        }
                        SnsMethodCalculate.markEndTimeMs("cacheViewById", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                    } finally {
                        SnsMethodCalculate.markEndTimeMs("cacheViewById", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader");
                    }
                }
            }
        }
        String strJ = this.f375716d.j();
        StringBuilder sb6 = new StringBuilder("add a view ");
        h3 h3Var = (h3) this.f375717e.f292782d;
        sb6.append(h3Var != null ? h3Var.c() : null);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        FrameLayout frameLayout = this.f375718f;
        h3 h3Var2 = (h3) this.f375717e.f292782d;
        View viewC = h3Var2 != null ? h3Var2.c() : null;
        h3 h3Var3 = (h3) this.f375717e.f292782d;
        if (h3Var3 == null || (e3VarB = h3Var3.b()) == null) {
            layoutParams = new FrameLayout.LayoutParams(this.f375716d.A(), -2);
        } else {
            layoutParams = e3VarB.k();
            o0 o0Var2 = this.f375716d;
            if (layoutParams.width == -2) {
                layoutParams.width = o0Var2.A();
            }
        }
        frameLayout.addView(viewC, 0, layoutParams);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$1");
        return f0Var;
    }
}
