package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f430338d;

    public c0(k0 k0Var) {
        this.f430338d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegSettingDialogController$initView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f430338d.N3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegSettingDialogController$initView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
