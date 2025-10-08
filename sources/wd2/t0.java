package wd2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391084d;

    public t0(x3 x3Var) {
        this.f391084d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x3 x3Var = this.f391084d;
        x3Var.g4(0);
        x3.B3(x3Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
