package d35;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class r4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f207958d;

    public r4(v4 v4Var) {
        this.f207958d = v4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/base/SelectCustomContactUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v4 v4Var = this.f207958d;
        if (v4Var.I3().i().isChecked()) {
            v4Var.I3().i().setChecked(false);
            LinkedList linkedList = new LinkedList();
            ft4.f fVarD3 = v4Var.D3();
            if (fVarD3 != null) {
                fVarD3.v(new x25.p(linkedList, 0));
            }
        } else {
            v4Var.I3().i().setChecked(true);
            List list = (List) ((oh5.n) v4Var.f207991g).getValue();
            ft4.f fVarD32 = v4Var.D3();
            if (fVarD32 != null) {
                kotlin.jvm.internal.o.d(list);
                fVarD32.v(new x25.p(list, 0));
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/base/SelectCustomContactUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
