package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z4 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ a5 f113769d;

    public z4(a5 a5Var) {
        this.f113769d = a5Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorLiveReplaySettingWidget$setCopyLink$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        a5 a5Var = this.f113769d;
        a5Var.getClass();
        com.tencent.mm.sdk.platformtools.b0.e("https://channels.weixin.qq.com/");
        Context context = a5Var.f111732d;
        tw4.u7.h(context, context.getString(R.string.st));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorLiveReplaySettingWidget$setCopyLink$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f113769d.f111732d.getResources().getColor(R.color.vo));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
