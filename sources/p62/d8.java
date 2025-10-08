package p62;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f324699d;

    public d8(l8 l8Var) {
        this.f324699d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$setAnchorBottomWithState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f324699d;
        di5.a aVar = l8Var.f324947x1;
        if (aVar != null) {
            if (aVar != null) {
                aVar.invoke();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$setAnchorBottomWithState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            l8Var.f324944w1 = 2;
            l8.g4(l8Var, false, 1, null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$setAnchorBottomWithState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
