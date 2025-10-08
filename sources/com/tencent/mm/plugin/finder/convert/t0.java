package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;
import wq4.e30;

/* loaded from: classes2.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f98866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f98868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f98869g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e30 f98870h;

    public t0(l1 l1Var, c75.s0 s0Var, long j16, long j17, e30 e30Var) {
        this.f98866d = l1Var;
        this.f98867e = s0Var;
        this.f98868f = j16;
        this.f98869g = j17;
        this.f98870h = e30Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCommentConvert$handleImageLoadStatus$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f98866d.t(this.f98867e, this.f98868f, this.f98869g, this.f98870h, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$handleImageLoadStatus$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
