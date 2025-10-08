package tw4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class z2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f3 f367883d;

    public z2(f3 f3Var) {
        this.f367883d = f3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMHalfBottomEditDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f367883d.z();
        ie0.a.h(this, "com/tencent/mm/ui/base/MMHalfBottomEditDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
