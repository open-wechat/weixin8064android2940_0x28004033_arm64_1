package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s5 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCommentPostRealNamePanel f110272d;

    public s5(FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel) {
        this.f110272d = finderLiveCommentPostRealNamePanel;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCommentPostRealNamePanel$setLicenseText$firstClickSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://weixin.qq.com/cgi-bin/readtemplate?t=finder_live_privacy");
        FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel = this.f110272d;
        di5.q qVar = finderLiveCommentPostRealNamePanel.f109483d;
        if (qVar != null) {
            Context context = finderLiveCommentPostRealNamePanel.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qVar.invoke(context, intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCommentPostRealNamePanel$setLicenseText$firstClickSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(Color.parseColor("#7D90A9"));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
