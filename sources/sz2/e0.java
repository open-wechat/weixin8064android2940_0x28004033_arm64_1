package sz2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d35.j4;
import d35.l3;
import d35.w2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f359848d;

    public e0(o0 o0Var) {
        this.f359848d = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/uic/PlusMenuLabelUIC$onCreate$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f359848d;
        o0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenuLabelUIC", "onImportContactFromChatRoomClick() called", null);
        Intent intent = new Intent();
        intent.putExtra("titile", o0Var.getActivity().getString(R.string.f45892fo));
        intent.putExtra("list_attr", 64);
        HashSet hashSet = new HashSet();
        hashSet.add(nt0.w1.s());
        WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) o0Var.f359942d).getValue()).k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null && (arrayList = mvvmListA.f143239o) != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((s25.j) next).f351544w) {
                    arrayList3.add(next);
                }
            }
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                arrayList4.add(((s25.j) it5.next()).f351530f);
            }
            hashSet.addAll(arrayList4);
        }
        String stringExtra = o0Var.getActivity().getIntent().getStringExtra("block_contact");
        if (stringExtra != null) {
            hashSet.addAll(wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenuLabelUIC", "getBlockUserNameList: size:" + hashSet.size(), null);
        ArrayList arrayList5 = new ArrayList(hashSet);
        if (!x8.L0(arrayList5)) {
            intent.putExtra("block_contact", x8.c1(arrayList5, ","));
        }
        intent.putExtra("showLabelWhenSearch", false);
        intent.putExtra("showContactScrollbar", false);
        intent.putExtra("Intent_KEY_SHOW_IV_MORE", true);
        d05.j0.a(intent, h1.class);
        d05.j0.a(intent, j35.d0.class);
        d05.j0.a(intent, pz2.j.class);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, j35.c.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, d35.l2.class);
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = o0Var.getContext();
        cVar.d(intent);
        cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
        cVar.h(new l0(o0Var));
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/uic/PlusMenuLabelUIC$onCreate$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
