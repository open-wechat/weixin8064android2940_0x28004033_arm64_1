package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class e8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f116724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f116725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ lb f116726f;

    public e8(boolean z16, boolean z17, lb lbVar) {
        this.f116724d = z16;
        this.f116725e = z17;
        this.f116726f = lbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f116724d;
        lb lbVar = this.f116726f;
        if (z16 && this.f116725e && lbVar.W3().D.getVisibility() != 0 && lbVar.X3().getVisibility() != 0 && lbVar.W3().G.getVisibility() != 0 && lbVar.W3().f429201f0.getVisibility() != 0) {
            View view = (View) ((oh5.n) lbVar.V).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleLabelLayoutPadding$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleLabelLayoutPadding$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ViewGroup.LayoutParams layoutParams = ((View) ((oh5.n) lbVar.V).getValue()).getLayoutParams();
        oh5.g gVar = lbVar.V;
        View view2 = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleLabelLayoutPadding$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleLabelLayoutPadding$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (lbVar.X3().getVisibility() == 0) {
            layoutParams.height = is4.a.b(lbVar.getContext(), 12);
        } else {
            layoutParams.height = is4.a.b(lbVar.getContext(), 16);
        }
        ((View) ((oh5.n) gVar).getValue()).setLayoutParams(layoutParams);
    }
}
