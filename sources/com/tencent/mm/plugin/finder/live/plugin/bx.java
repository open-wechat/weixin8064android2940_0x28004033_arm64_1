package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class bx implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.x f106171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f106172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fx f106173f;

    public bx(qd2.x xVar, com.tencent.mm.ui.widget.dialog.v1 v1Var, fx fxVar) {
        this.f106171d = xVar;
        this.f106172e = v1Var;
        this.f106173f = fxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble$refreshView$1$2$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = this.f106171d.f335645v.getString(3);
        if (string != null) {
            fx.a(this.f106173f, string);
        }
        this.f106172e.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble$refreshView$1$2$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
