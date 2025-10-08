package com.tencent.mm.plugin.finder.convert;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m7 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f98319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f98320e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f98321f;

    public m7(di5.a aVar, TextView textView, boolean z16) {
        this.f98319d = aVar;
        this.f98320e = textView;
        this.f98321f = z16;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$setToTargetTab$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        di5.a aVar = this.f98319d;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$setToTargetTab$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f98320e.getContext().getResources().getColor(this.f98321f ? R.color.Link_100_Night_Mode : R.color.Link_100));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
