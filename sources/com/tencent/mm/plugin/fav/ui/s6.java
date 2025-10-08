package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f95752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f95753e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f95754f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f95755g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(q7 q7Var, String str, int i16, boolean z16) {
        super(0);
        this.f95752d = q7Var;
        this.f95753e = str;
        this.f95754f = i16;
        this.f95755g = z16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        q7 q7Var = this.f95752d;
        q7Var.f95680g.v(new a12.e0(this.f95753e, this.f95754f, this.f95755g));
        if (q7Var.f95681h.getVisibility() != 8) {
            View view = q7Var.f95681h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter$clickPanel$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavTopFilter$clickPanel$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = q7Var.f95675b;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter$clickPanel$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavTopFilter$clickPanel$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (q7Var.f95684k.getVisibility() == 0) {
            MaxHeightFrameLayout maxHeightFrameLayout = q7Var.f95686m;
            if (maxHeightFrameLayout == null) {
                kotlin.jvm.internal.o.o("mFlRvContains");
                throw null;
            }
            maxHeightFrameLayout.startAnimation(q7.b(q7Var));
        }
        return oh5.f0.f319900a;
    }
}
