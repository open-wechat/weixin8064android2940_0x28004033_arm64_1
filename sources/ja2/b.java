package ja2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveAnchorPkConvertFactory;
import com.tencent.mm.plugin.finder.live.mic.pk.widget.FinderLiveAnchorAcceptWidget$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qb2.h4;
import wq4.fv1;
import wq4.o76;
import zd2.d4;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f278818a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f278819b;

    /* renamed from: c, reason: collision with root package name */
    public final RecyclerView f278820c;

    public b(View root, tb2.e liveData, m2 m2Var) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f278818a = liveData;
        ArrayList arrayList = new ArrayList();
        this.f278819b = arrayList;
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.r6_);
        this.f278820c = recyclerView;
        recyclerView.setLayoutManager(new FinderLiveAnchorAcceptWidget$1(root.getContext()));
        recyclerView.setAdapter(new a(new FinderLiveAnchorPkConvertFactory(liveData, null, 2, 0 == true ? 1 : 0), arrayList));
        if (m2Var != null) {
            recyclerView.N(m2Var);
        }
    }

    public final void a() {
        ArrayList arrayList;
        List list;
        List list2;
        Object next;
        Object next2;
        h4 h4Var = ((d4) this.f278818a.a(d4.class)).Y;
        if (h4Var != null && h4Var.f334440g == 2) {
            h4 h4Var2 = ((d4) this.f278818a.a(d4.class)).Y;
            if (h4Var2 != null && h4Var2.f()) {
                this.f278819b.clear();
                h4 h4Var3 = ((d4) this.f278818a.a(d4.class)).Y;
                if (h4Var3 != null && (list2 = h4Var3.f334443j) != null) {
                    this.f278819b.add(new ga2.c(qa2.k.f334070d));
                    fv1 fv1Var = (fv1) ph5.n0.Y(list2, 0);
                    if (fv1Var != null) {
                        LinkedList<o76> list3 = fv1Var.getList(0);
                        kotlin.jvm.internal.o.f(list3, "getMembers(...)");
                        for (o76 o76Var : list3) {
                            xd2.p pVarM3 = ((d4) this.f278818a.a(d4.class)).M3();
                            if (kotlin.jvm.internal.o.b(pVarM3 != null ? pVarM3.f422719a : null, o76Var.getString(1))) {
                                ArrayList arrayList2 = this.f278819b;
                                xd2.p pVarM32 = ((d4) this.f278818a.a(d4.class)).M3();
                                arrayList2.add(new ga2.f(pVarM32 != null ? pVarM32.f422736r : null));
                            } else {
                                List list4 = ((d4) this.f278818a.a(d4.class)).f443706s;
                                if (list4 != null) {
                                    synchronized (list4) {
                                        Iterator it = list4.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next2 = it.next();
                                                if (kotlin.jvm.internal.o.b(((xd2.p) next2).f422719a, o76Var.getString(1))) {
                                                    break;
                                                }
                                            } else {
                                                next2 = null;
                                                break;
                                            }
                                        }
                                    }
                                    xd2.p pVar = (xd2.p) next2;
                                    if (pVar != null) {
                                        this.f278819b.add(new ga2.f(pVar.f422736r));
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    this.f278819b.add(new ga2.c(qa2.k.f334071e));
                    fv1 fv1Var2 = (fv1) ph5.n0.Y(list2, 1);
                    if (fv1Var2 != null) {
                        LinkedList<o76> list5 = fv1Var2.getList(0);
                        kotlin.jvm.internal.o.f(list5, "getMembers(...)");
                        for (o76 o76Var2 : list5) {
                            xd2.p pVarM33 = ((d4) this.f278818a.a(d4.class)).M3();
                            if (kotlin.jvm.internal.o.b(pVarM33 != null ? pVarM33.f422719a : null, o76Var2.getString(1))) {
                                ArrayList arrayList3 = this.f278819b;
                                xd2.p pVarM34 = ((d4) this.f278818a.a(d4.class)).M3();
                                arrayList3.add(new ga2.f(pVarM34 != null ? pVarM34.f422736r : null));
                            } else {
                                List list6 = ((d4) this.f278818a.a(d4.class)).f443706s;
                                if (list6 != null) {
                                    synchronized (list6) {
                                        Iterator it5 = list6.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                next = it5.next();
                                                if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, o76Var2.getString(1))) {
                                                    break;
                                                }
                                            } else {
                                                next = null;
                                                break;
                                            }
                                        }
                                    }
                                    xd2.p pVar2 = (xd2.p) next;
                                    if (pVar2 != null) {
                                        this.f278819b.add(new ga2.f(pVar2.f422736r));
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
                c2 adapter = this.f278820c.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
        }
        this.f278819b.clear();
        tb2.e eVar = this.f278818a;
        if (eVar == null || (list = ((d4) eVar.a(d4.class)).f443706s) == null) {
            arrayList = null;
        } else {
            synchronized (list) {
                arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it6 = list.iterator();
                while (it6.hasNext()) {
                    arrayList.add(new ga2.f(((xd2.p) it6.next()).f422736r));
                }
            }
        }
        ArrayList arrayList4 = arrayList instanceof ArrayList ? arrayList : null;
        if (arrayList4 != null) {
            this.f278819b.addAll(arrayList4);
        }
        c2 adapter2 = this.f278820c.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }
}
