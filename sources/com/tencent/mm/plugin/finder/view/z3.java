package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f125413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f125414e;

    public z3(TextView textView, FinderColumnFrameLayout finderColumnFrameLayout) {
        this.f125413d = textView;
        this.f125414e = finderColumnFrameLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderColumnFrameLayout$bindColumn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f125413d.getText().toString();
        rj2.e eVar = new rj2.e(1, 103, 28);
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = this.f125414e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        w00.e.Hc((w00.e) mVarC, context, eVar, null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderColumnFrameLayout$bindColumn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
