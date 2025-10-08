package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class pg extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ vg f124800d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f124801e;

    public pg(vg vgVar, FinderJumpInfo finderJumpInfo) {
        this.f124800d = vgVar;
        this.f124801e = finderJumpInfo;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initFirstPage$1$2$clickableSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f124800d.f125179c;
        FinderJumpInfo info = this.f124801e;
        kotlin.jvm.internal.o.f(info, "$info");
        y42.t2.g(t2Var, context, new y42.l0(info), 0, null, 12, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initFirstPage$1$2$clickableSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }
}
