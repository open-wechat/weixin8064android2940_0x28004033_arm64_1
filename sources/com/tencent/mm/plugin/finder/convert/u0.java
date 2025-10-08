package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import wq4.e30;

/* loaded from: classes2.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f98958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f98959e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f98960f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f98961g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f98962h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l1 f98963i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98964m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f98965n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f98966o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e30 f98967p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(boolean z16, ViewGroup viewGroup, View view, View view2, View view3, l1 l1Var, c75.s0 s0Var, long j16, long j17, e30 e30Var) {
        super(0);
        this.f98958d = z16;
        this.f98959e = viewGroup;
        this.f98960f = view;
        this.f98961g = view2;
        this.f98962h = view3;
        this.f98963i = l1Var;
        this.f98964m = s0Var;
        this.f98965n = j16;
        this.f98966o = j17;
        this.f98967p = e30Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f98958d;
        ViewGroup viewGroup = this.f98959e;
        if (z16) {
            viewGroup.setVisibility(8);
        } else {
            viewGroup.setVisibility(0);
            View view = this.f98960f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f98961g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f98962h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.setOnClickListener(new t0(this.f98963i, this.f98964m, this.f98965n, this.f98966o, this.f98967p));
        }
        return oh5.f0.f319900a;
    }
}
