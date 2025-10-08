package com.tencent.mm.plugin.finder.convert;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i7 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ n7 f97991d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f97992e;

    public i7(n7 n7Var, c75.s0 s0Var) {
        this.f97991d = n7Var;
        this.f97992e = s0Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$setNoLbsSameCityPermission$3", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        di5.a aVar = this.f97991d.f98393f;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$setNoLbsSameCityPermission$3", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        boolean z16 = this.f97991d.f98395h;
        c75.s0 s0Var = this.f97992e;
        if (z16) {
            ds5.setColor(s0Var.f20431e.getResources().getColor(R.color.Link_Night_Mode));
        } else {
            ds5.setColor(s0Var.f20431e.getResources().getColor(R.color.Link_100));
        }
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
