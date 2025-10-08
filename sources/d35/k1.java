package d35;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class k1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f207904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f207905e;

    public k1(n1 n1Var, x25.l0 l0Var) {
        this.f207904d = n1Var;
        this.f207905e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/base/SelectContactHalfScreenListUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n1 n1Var = this.f207904d;
        ft4.f fVarD3 = n1Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.k());
        }
        LinkedList linkedList = this.f207905e.f419610o;
        n1Var.getClass();
        Intent intentDa = ((c90.v0) ((d90.g1) bv4.n0.c(d90.g1.class))).da(n1Var.getActivity(), "", linkedList);
        intentDa.putExtra("key_confirm_menu_name", n1Var.getActivity().getIntent().getStringExtra("key_confirm_menu_name"));
        intentDa.putExtra("key_confirm_menu_color", n1Var.getActivity().getIntent().getIntExtra("key_confirm_menu_color", 0));
        d05.j0.a(intentDa, h1.class);
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = n1Var.getActivity();
        cVar.d(intentDa);
        cVar.c(true);
        cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
        cVar.g(7);
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/base/SelectContactHalfScreenListUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
