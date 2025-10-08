package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class kp extends ClickableSpan {

    /* renamed from: d */
    public final WeakReference f112348d;

    public kp(WeakReference rWidget) {
        kotlin.jvm.internal.o.g(rWidget, "rWidget");
        this.f112348d = rWidget;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        MMActivity mMActivityA3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostLicenseWidget$StandardClickSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        rp rpVar = (rp) this.f112348d.get();
        if (rpVar == null || (mMActivityA3 = rpVar.A3()) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostLicenseWidget$StandardClickSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://weixin.qq.com/cgi-bin/readtemplate?t=finder_live_up_privacy");
        oq4.l.j(mMActivityA3, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostLicenseWidget$StandardClickSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(Color.parseColor("#7D90A9"));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
