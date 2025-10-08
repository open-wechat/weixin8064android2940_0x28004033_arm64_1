package d35;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f207967d;

    public t(a0 a0Var, x25.l0 l0Var) {
        this.f207967d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/base/MultiSelectHandleUIC$onCreate$1$11$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f207967d;
        a0Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("KSelectUserList", "notify@all");
        a0Var.getActivity().setResult(-1, intent);
        a0Var.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/base/MultiSelectHandleUIC$onCreate$1$11$1$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
