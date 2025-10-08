package j52;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import wq4.f51;
import wq4.q00;

/* loaded from: classes.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f277020d;

    public h0(v1 v1Var) {
        this.f277020d = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        oh5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        md2.k4.f304092a.S2(4);
        v1 v1Var = this.f277020d;
        qc2.f0 f0Var = (qc2.f0) ((oh5.n) v1Var.f277265w).getValue();
        int i16 = v1Var.L;
        long j16 = v1Var.H;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList(v1Var.D);
        ph5.g0.t(linkedList2, new g0(v1Var));
        Iterator it = linkedList2.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            q00 q00Var = (q00) it.next();
            if (q00Var.getInteger(1) > 0) {
                z16 = true;
            }
            linkedList.add(new qc2.f(z16, q00Var));
        }
        qc2.g gVar = new qc2.g(i16, j16, linkedList);
        f0Var.getClass();
        di5.a aVar = f0Var.f335463j;
        if (aVar != null && (lVar = (oh5.l) aVar.invoke()) != null) {
            f51 f51Var = (f51) lVar.f319907d;
            f0Var.f335465l = f51Var.getLong(5);
            f0Var.f335466m = f51Var.getLong(6);
            f0Var.f335467n = (LinkedHashMap) lVar.f319908e;
            LinkedList list = f51Var.getList(4);
            kotlin.jvm.internal.o.f(list, "getLevel_config_list(...)");
            f0Var.f335468o = list;
            if (list.size() > 1) {
                ph5.g0.t(list, new qc2.e0());
            }
            f0Var.f335469p = f51Var.getLong(3);
        }
        com.tencent.mm.sdk.platformtools.m2.j(f0Var.f335455b, "[showPanel] data = " + gVar, null);
        f0Var.f335464k = gVar;
        f0Var.f335470q = gVar.f335477a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : gVar.f335479c) {
            qc2.f fVar = (qc2.f) obj;
            if (fVar.f335452a && fVar.f335453b.getInteger(1) > 0) {
                arrayList2.add(obj);
            }
        }
        f0Var.f335476w = arrayList2.size();
        ((qc2.p) ((oh5.n) f0Var.f335461h).getValue()).notifyDataSetChanged();
        f0Var.b();
        ((View) ((oh5.n) f0Var.f335457d).getValue()).post(new qc2.d0(f0Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
