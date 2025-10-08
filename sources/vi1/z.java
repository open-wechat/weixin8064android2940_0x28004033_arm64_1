package vi1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f382173d;

    public z(d0 d0Var) {
        this.f382173d = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/biz/scheme/LaunchMpBottomSheet$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f382173d.b();
        ie0.a.h(this, "com/tencent/mm/plugin/biz/scheme/LaunchMpBottomSheet$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
