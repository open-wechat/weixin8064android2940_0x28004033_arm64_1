package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f430592d;

    public f0(k0 k0Var) {
        this.f430592d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegSettingDialogController$initView$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f430592d.N3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/AnchorSkinSegSettingDialogController$initView$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
