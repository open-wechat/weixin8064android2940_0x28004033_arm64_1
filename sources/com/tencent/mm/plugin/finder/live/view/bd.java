package com.tencent.mm.plugin.finder.live.view;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class bd extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ cd f109811d;

    public bd(cd cdVar) {
        this.f109811d = cdVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/ScreenRecordSystemAllowGuideWidget$initContentView$3$clickSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        cd cdVar = this.f109811d;
        di5.a aVar = cdVar.f109839m;
        if (aVar != null) {
            aVar.invoke();
        }
        cdVar.getClass();
        bv4.m mVarC = bv4.n0.c(yb0.q2.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) yb0.q2.Sc((yb0.q2) mVarC, cdVar.f111732d, "https://channels-aladin.wxqcloud.qq.com/aladin/html/f3737be7-ef4a-4bb0-acc2-7aabe7d27597.html?hexBackgroundColor=FFFFFF#/", null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(0.0f, 0.0f, null, false, false, 1, false, false, 0, false, false, 0, false, false, false, "#FFFFFF", false, 0, false, 2, false, 1539791, null), 4, null)).show();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/ScreenRecordSystemAllowGuideWidget$initContentView$3$clickSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f109811d.f111732d.getResources().getColor(R.color.vo));
        ds5.setUnderlineText(false);
    }
}
