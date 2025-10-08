package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import wq4.rv1;

/* loaded from: classes.dex */
public final class hq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ iq f111996d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f111997e;

    public hq(iq iqVar, rv1 rv1Var) {
        this.f111996d = iqVar;
        this.f111997e = rv1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostNoticeInfoPanel$show$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        iq iqVar = this.f111996d;
        rv1 rv1Var = iqVar.T;
        if (rv1Var == null) {
            kotlin.jvm.internal.o.o("noticeInfo");
            throw null;
        }
        int integer = rv1Var.getInteger(18);
        o50 o50Var = (o50) ((oh5.n) iqVar.S).getValue();
        rv1 rv1Var2 = iqVar.T;
        if (rv1Var2 == null) {
            kotlin.jvm.internal.o.o("noticeInfo");
            throw null;
        }
        o50Var.Q(rv1Var2, 2, new gq(iqVar, integer, this.f111997e));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostNoticeInfoPanel$show$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
