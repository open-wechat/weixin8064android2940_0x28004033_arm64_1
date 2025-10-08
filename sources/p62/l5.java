package p62;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class l5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f324914d;

    public l5(l8 l8Var) {
        this.f324914d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f324914d;
        l8Var.f324944w1 = 1;
        l8.g4(l8Var, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
