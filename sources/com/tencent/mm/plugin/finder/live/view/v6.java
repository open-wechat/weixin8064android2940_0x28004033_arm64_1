package com.tencent.mm.plugin.finder.live.view;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v6 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFoldTextView f110328d;

    public v6(FinderLiveFoldTextView finderLiveFoldTextView) {
        this.f110328d = finderLiveFoldTextView;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveFoldTextView$makeCanFoldFullText$2$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        FinderLiveFoldTextView finderLiveFoldTextView = this.f110328d;
        finderLiveFoldTextView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFoldTextView", "fold execute", null);
        if (!finderLiveFoldTextView.f109534p1) {
            finderLiveFoldTextView.setMaxLines(finderLiveFoldTextView.f109532l1);
        }
        finderLiveFoldTextView.b(finderLiveFoldTextView.f109535x0);
        finderLiveFoldTextView.isFolding = true;
        finderLiveFoldTextView.setScrollY(0);
        di5.a aVar = finderLiveFoldTextView.foldListener;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveFoldTextView$makeCanFoldFullText$2$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        super.updateDrawState(ds5);
        ds5.setUnderlineText(false);
        ds5.setColor(this.f110328d.getContext().getResources().getColor(R.color.op));
    }
}
