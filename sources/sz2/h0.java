package sz2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import d35.l3;
import d35.w2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f359871d;

    public h0(o0 o0Var) {
        this.f359871d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/uic/PlusMenuLabelUIC$onCreate$1$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f359871d;
        o0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenuLabelUIC", "onImportContactFromLabelClick() called", null);
        Intent intent = new Intent();
        intent.putExtra("titile", o0Var.getActivity().getString(R.string.mbk));
        intent.putExtra("list_attr", 64);
        intent.putExtra("showLabelWhenSearch", false);
        intent.putExtra("showContactScrollbar", false);
        intent.putExtra("KEY_NEED_SEAR_HEADER", false);
        intent.putExtra("Intent_KEY_SHOW_IV_MORE", true);
        d05.j0.a(intent, j35.d0.class);
        d05.j0.a(intent, pz2.l.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, d35.l2.class);
        d05.j0.a(intent, i35.e.class);
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = o0Var.getContext();
        cVar.d(intent);
        cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
        cVar.h(new m0(o0Var));
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/uic/PlusMenuLabelUIC$onCreate$1$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
