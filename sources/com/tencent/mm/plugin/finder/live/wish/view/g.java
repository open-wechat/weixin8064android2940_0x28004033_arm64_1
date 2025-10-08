package com.tencent.mm.plugin.finder.live.wish.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import cc2.ca;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.k0;
import java.util.ArrayList;
import java.util.Collections;
import qb2.nc;

/* loaded from: classes.dex */
public final class g extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f113852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f113853e;

    public g(View view, TextView textView) {
        this.f113852d = view;
        this.f113853e = textView;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$initBubbleView$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        nc ncVar = nc.f334681a;
        k0 k0Var = nc.f334687d;
        Context context = k0Var != null ? k0Var.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ca.f22142j.a(activity, "GiftWall");
        }
        View view = this.f113852d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$initBubbleView$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$initBubbleView$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$initBubbleView$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f113853e.getContext().getResources().getColor(R.color.f35894op));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
