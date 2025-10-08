package sy3;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.tools.n3;

/* loaded from: classes3.dex */
public final class y implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f359638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f359639e;

    public y(d0 d0Var, n3 n3Var) {
        this.f359638d = d0Var;
        this.f359639e = n3Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runEnterAni$1$1");
        d0 d0Var = this.f359638d;
        d0.E3(d0Var).getViewTreeObserver().removeOnPreDrawListener(this);
        View viewE3 = d0.E3(d0Var);
        SnsMethodCalculate.markStartTimeMs("access$getGalleyBg", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        SnsMethodCalculate.markStartTimeMs("getGalleyBg", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        Object value = ((oh5.n) d0Var.f359569e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getGalleyBg", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        SnsMethodCalculate.markEndTimeMs("access$getGalleyBg", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        x xVar = new x(d0Var);
        this.f359639e.c(viewE3, (View) value, xVar);
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runEnterAni$1$1");
        return true;
    }
}
