package p62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f324679d;

    public c8(l8 l8Var) {
        this.f324679d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$setAnchorBottomWithState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f324679d;
        di5.a aVar = l8Var.f324947x1;
        if (aVar != null) {
            if (aVar != null) {
                aVar.invoke();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$setAnchorBottomWithState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            yc2.v2[] v2VarArr = yc2.v2.f434639d;
            l8Var.c4(4);
            l8Var.getActivity().finish();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$setAnchorBottomWithState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
