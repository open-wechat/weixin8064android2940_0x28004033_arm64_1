package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f161226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f161227e;

    public z(List list, v0 v0Var) {
        this.f161226d = list;
        this.f161227e = v0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processThreeImageViews$13");
        kotlin.jvm.internal.o.g(it, "it");
        Iterator it5 = this.f161226d.iterator();
        float fFloatValue = 0.0f;
        while (it5.hasNext()) {
            fFloatValue += ((Number) it5.next()).floatValue();
        }
        v0 v0Var = this.f161227e;
        Button buttonA = v0Var.A();
        if (buttonA != null) {
            buttonA.setScaleX(fFloatValue + 1.0f);
        }
        Button buttonA2 = v0Var.A();
        if (buttonA2 != null) {
            buttonA2.setScaleY(fFloatValue + 1.0f);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processThreeImageViews$13");
    }
}
