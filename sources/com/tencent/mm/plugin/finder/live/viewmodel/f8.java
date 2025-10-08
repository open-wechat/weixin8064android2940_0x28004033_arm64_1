package com.tencent.mm.plugin.finder.live.viewmodel;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f8 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ l8 f110648d;

    public f8(l8 l8Var) {
        this.f110648d = l8Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorHonorRankSwitchUIC$initDescSpan$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        l8 l8Var = this.f110648d;
        if (l8Var.f110782p == null) {
            l8Var.f110782p = new n3(l8Var.getContext(), null, 2, null);
        }
        n3 n3Var = l8Var.f110782p;
        if (n3Var != null) {
            n3Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorHonorRankSwitchUIC$initDescSpan$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f110648d.getContext().getResources().getColor(R.color.vo));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
