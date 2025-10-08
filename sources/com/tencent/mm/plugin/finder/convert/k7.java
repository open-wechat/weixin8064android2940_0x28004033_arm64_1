package com.tencent.mm.plugin.finder.convert;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k7 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f98174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f98175e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f98176f;

    public k7(di5.a aVar, boolean z16, TextView textView) {
        this.f98174d = aVar;
        this.f98175e = z16;
        this.f98176f = textView;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$setToMachineTab$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        di5.a aVar = this.f98174d;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$setToMachineTab$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        boolean z16 = this.f98175e;
        TextView textView = this.f98176f;
        if (z16) {
            ds5.setColor(textView.getContext().getResources().getColor(R.color.f36092uf));
        } else {
            ds5.setColor(textView.getContext().getResources().getColor(R.color.f36089uc));
        }
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
