package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class re implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe f98749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f98751f;

    public re(xe xeVar, c75.s0 s0Var, sf2.f1 f1Var) {
        this.f98749d = xeVar;
        this.f98750e = s0Var;
        this.f98751f = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$refreshMask$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_FEED_ENTER_CLICK_AREA", 1);
        xe xeVar = this.f98749d;
        c75.s0 s0Var = this.f98750e;
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        xeVar.l0(s0Var, itemView, this.f98751f.getFeedObject().getFinderObject(), null, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$refreshMask$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
