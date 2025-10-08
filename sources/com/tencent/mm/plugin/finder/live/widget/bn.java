package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.th1;

/* loaded from: classes3.dex */
public final class bn implements da2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cn f111350d;

    public bn(cn cnVar) {
        this.f111350d = cnVar;
    }

    @Override // da2.a
    public void e(int i16, xd2.p micUser) {
        List list;
        ArrayList arrayList;
        List list2;
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(micUser, "micUser");
        if (micUser.f422730l == 7) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            tw4.u7.makeText(context, context.getResources().getString(R.string.dm6), 0).show();
            return;
        }
        Object obj = null;
        if (!((zd2.p2) this.f111350d.f111453d.a(zd2.p2.class)).A3(true, micUser)) {
            StringBuilder sb6 = new StringBuilder("acceptAnchor invalid position: ");
            sb6.append(i16);
            sb6.append(" nick: ");
            th1 th1Var = micUser.f422736r;
            sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
            com.tencent.mm.sdk.platformtools.m2.j("RecyclerViewAdapterEx", sb6.toString(), null);
            return;
        }
        tb2.e eVar = this.f111350d.f111453d;
        if (eVar != null && (list2 = ((zd2.d4) eVar.a(zd2.d4.class)).f443698o) != null) {
            synchronized (list2) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, micUser.f422719a)) {
                        obj = next;
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) obj;
            if (pVar != null) {
                pVar.f422730l = 6;
            }
        }
        tb2.e eVar2 = this.f111350d.f111453d;
        if (eVar2 != null && (list = ((zd2.d4) eVar2.a(zd2.d4.class)).f443698o) != null) {
            synchronized (list) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    xd2.p pVar2 = (xd2.p) obj2;
                    if (!kotlin.jvm.internal.o.b(pVar2.f422719a, micUser.f422719a) && pVar2.f422726h && pVar2.f422730l == 0) {
                        arrayList.add(obj2);
                    }
                }
            }
            synchronized (arrayList) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ((xd2.p) it5.next()).f422730l = 7;
                }
            }
        }
        androidx.recyclerview.widget.c2 adapter = this.f111350d.f111455f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        com.tencent.mm.plugin.finder.live.view.a2 a2Var = this.f111350d.f111463q;
        if (a2Var != null) {
            ((com.tencent.mm.plugin.finder.live.plugin.i7) a2Var).b(micUser);
        }
    }
}
