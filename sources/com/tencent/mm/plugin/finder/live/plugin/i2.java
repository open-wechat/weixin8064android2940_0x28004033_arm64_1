package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.rv1;

/* loaded from: classes.dex */
public final class i2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f106948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f106949e;

    public i2(l3 l3Var, rv1 rv1Var) {
        this.f106948d = l3Var;
        this.f106949e = rv1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.z3.f97244a.b("", "", "notice_show", "");
        Intent intent = new Intent();
        l3 l3Var = this.f106948d;
        Context context = l3Var.f106919f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", np2.c.e(context));
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", this.f106949e.toByteArray());
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VISITOR", false);
        bv4.m mVarC = bv4.n0.c(dz0.na.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context2 = l3Var.f106919f.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        dz0.na.Dc((dz0.na) mVarC, context2, intent, 0, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
