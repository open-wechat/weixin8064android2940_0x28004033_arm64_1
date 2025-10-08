package wd2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391133d;

    public w0(x3 x3Var) {
        this.f391133d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$19$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x3.B3(this.f391133d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$19$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
