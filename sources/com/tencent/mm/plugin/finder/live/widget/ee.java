package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.oj1;

/* loaded from: classes.dex */
public final class ee extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ fe f111680d;

    public ee(fe feVar) {
        this.f111680d = feVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View p06) {
        String string;
        oj1 oj1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(p06);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansBuildWidget$setSubTitleContent$1$rightSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(p06, "p0");
        Intent intent = new Intent();
        zd2.f2 f2Var = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
        if (f2Var == null || (oj1Var = f2Var.f443767g) == null || (string = oj1Var.getString(3)) == null) {
            string = "";
        }
        intent.putExtra("rawUrl", string);
        intent.putExtra("convertActivityFromTranslucent", true);
        fe feVar = this.f111680d;
        View view = feVar.K;
        oq4.l.j(view != null ? view.getContext() : null, "webview", ".ui.tools.WebViewUI", intent, null);
        feVar.Q();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansBuildWidget$setSubTitleContent$1$rightSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f111680d.f111497e.getResources().getColor(R.color.Link_100));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
