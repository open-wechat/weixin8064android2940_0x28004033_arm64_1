package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t1 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ z1 f125043d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f125044e;

    public t1(z1 z1Var, FinderJumpInfo finderJumpInfo) {
        this.f125043d = z1Var;
        this.f125044e = finderJumpInfo;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initFirstPage$1$2$clickableSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f125043d.f125400c;
        FinderJumpInfo info = this.f125044e;
        kotlin.jvm.internal.o.f(info, "$info");
        y42.t2.g(t2Var, context, new y42.l0(info), 0, null, 12, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initFirstPage$1$2$clickableSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }
}
