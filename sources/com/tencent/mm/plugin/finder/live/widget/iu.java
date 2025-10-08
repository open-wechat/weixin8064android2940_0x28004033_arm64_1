package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class iu extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ ku f112116d;

    public iu(ku kuVar) {
        this.f112116d = kuVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget$setCopyLink$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        ku kuVar = this.f112116d;
        kuVar.getClass();
        com.tencent.mm.sdk.platformtools.b0.e("https://channels.weixin.qq.com/");
        Context context = kuVar.f111732d;
        tw4.u7.h(context, context.getString(R.string.st));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget$setCopyLink$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f112116d.f111732d.getResources().getColor(R.color.vo));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
