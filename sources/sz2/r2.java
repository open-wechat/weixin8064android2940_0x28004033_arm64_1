package sz2;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import tw4.t4;
import wq4.fj6;
import wq4.he4;

/* loaded from: classes.dex */
public final class r2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2 f359965d;

    public r2(int i16, t2 t2Var) {
        this.f359965d = t2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        oh5.f0 f0Var;
        ArrayList arrayList;
        ft4.f stateCenter;
        if (menuItem.getItemId() == 1) {
            t2 t2Var = this.f359965d;
            t2Var.f359985m = true;
            BaseMvvmActivity baseMvvmActivityC3 = t2Var.C3();
            if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
                stateCenter.v(new x25.b());
            }
            ArrayList arrayList2 = t2Var.f359980e;
            int size = arrayList2.size();
            WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) t2Var.f359979d).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            int size2 = (mvvmListA == null || (arrayList = mvvmListA.f143239o) == null) ? 0 : arrayList.size();
            kz2.q.f294672a.a(1, 2, 1, 23, t2Var.f359981f, t2Var.I3(), 0, size, size2, size2 - size);
            t2Var.f359984i = 0;
            t2Var.f359983h = 0;
            t2Var.f359982g = false;
            String stringExtra = t2Var.getIntent().getStringExtra("label_id");
            LinkedList linkedList = new LinkedList();
            if (arrayList2.size() > 0) {
                arrayList2.size();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    kotlin.jvm.internal.o.e(next, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) next;
                    d3 d3VarN = ((o3) n8.b().r()).n(str, true);
                    if (d3VarN != null) {
                        String strK0 = d3VarN.K0();
                        String strC = kz2.n.c(strK0, stringExtra);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectLabelRemoveContactUIC", "username:%s labels:%s mixLabelIds:%s", str, strK0, strC);
                        if (!wk5.i0.n(strC, strK0, true)) {
                            fj6 fj6Var = new fj6();
                            fj6Var.f399124d = str;
                            fj6Var.f399125e = strC;
                            linkedList.add(fj6Var);
                        }
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SelectLabelRemoveContactUIC", "doUpdateContactList: contact is null", null);
                    }
                }
                if (linkedList.size() > 0) {
                    AppCompatActivity activity = t2Var.getActivity();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    t2Var.f359986n = ((d35.o) d05.z.f207384a.a(activity).a(d35.o.class)).I3();
                    he4 he4Var = new he4();
                    he4Var.f400749e = linkedList;
                    he4Var.f400748d = linkedList.size();
                    he4Var.b().j().K(new o2(t2Var, he4Var));
                }
            }
        }
    }
}
