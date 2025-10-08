package i45;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import d35.j4;
import d35.l2;
import d35.l3;
import d35.w2;
import java.util.ArrayList;
import sz2.h1;

/* loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f266875e;

    public b0(i0 i0Var, x25.l0 l0Var) {
        this.f266874d = i0Var;
        this.f266875e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC$onCreate$1$1$3$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f266874d;
        i0Var.getClass();
        m2.j("MicroMsg.PlusMenuCreateChatRoomUIC", "onImportContactFromChatRoomClick() called", null);
        Intent intent = new Intent();
        intent.putExtra("titile", i0Var.getActivity().getString(R.string.f45892fo));
        intent.putExtra("list_attr", 2097152);
        intent.putExtra("always_select_contact", ph5.n0.e0(this.f266875e.f419610o, ",", null, null, 0, null, null, 62, null));
        intent.putExtra("key_canSelectOpenIM", true);
        intent.putExtra("Intent_key_show_iv_arrow", true);
        d05.j0.a(intent, h1.class);
        d05.j0.a(intent, j35.d0.class);
        d05.j0.a(intent, pz2.j.class);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, j35.c.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, l2.class);
        j15.c cVar = new j15.c();
        cVar.d(intent);
        cVar.f276078a.f276079a = i0Var.getActivity();
        cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
        cVar.g(1);
        ie0.a.h(this, "com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC$onCreate$1$1$3$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
