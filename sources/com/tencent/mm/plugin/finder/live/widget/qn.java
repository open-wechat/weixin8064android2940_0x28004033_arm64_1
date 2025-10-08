package com.tencent.mm.plugin.finder.live.widget;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class qn extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ un f112946d;

    public qn(un unVar) {
        this.f112946d = unVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMicSearchRecommAnchorPanelWidget$initRandomLinkGuideSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        yc2.m2 m2Var = yc2.m2.R;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 44 ", null);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
        un unVar = this.f112946d;
        ((zd2.d4) unVar.f113324a.a(zd2.d4.class)).Q = 4;
        ((zd2.d4) unVar.f113324a.a(zd2.d4.class)).P.postValue(Boolean.TRUE);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicSearchRecommAnchorPanelWidget$initRandomLinkGuideSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f112946d.f113325b.getContext().getResources().getColor(R.color.Link_100));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
