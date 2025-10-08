package t65;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f361923d;

    public y(f0 f0Var) {
        this.f361923d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/activity/ImageQueryGalleryBottomSheetUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f361923d.B3();
        ie0.a.h(this, "com/tencent/mm/view/activity/ImageQueryGalleryBottomSheetUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
