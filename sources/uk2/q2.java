package uk2;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import wq4.al2;

/* loaded from: classes3.dex */
public final class q2 extends s65.m0 {

    /* renamed from: a */
    public final HashSet f373816a = new HashSet();

    /* renamed from: b */
    public final /* synthetic */ vk2.l1 f373817b;

    /* renamed from: c */
    public final /* synthetic */ al2 f373818c;

    /* renamed from: d */
    public final /* synthetic */ tb2.e f373819d;

    public q2(vk2.l1 l1Var, al2 al2Var, tb2.e eVar) {
        this.f373817b = l1Var;
        this.f373818c = al2Var;
        this.f373819d = eVar;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            int adapterPosition = ((androidx.recyclerview.widget.h3) it.next()).getAdapterPosition();
            vk2.l1 l1Var = this.f373817b;
            l1Var.getClass();
            j5 j5VarM = l1Var.M(adapterPosition);
            if (j5VarM instanceof qd2.m0) {
                HashSet hashSet = this.f373816a;
                qd2.m0 m0Var = (qd2.m0) j5VarM;
                if (!hashSet.contains(Long.valueOf(m0Var.f335607w))) {
                    hashSet.add(Long.valueOf(m0Var.f335607w));
                    if (h0Var.f292782d == null) {
                        h0Var.f292782d = new LinkedList();
                    }
                    LinkedList linkedList = (LinkedList) h0Var.f292782d;
                    if (linkedList != null) {
                        linkedList.add(Long.valueOf(m0Var.f335607w));
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "[onChildExposeChanged] exposed=" + h0Var.f292782d, null);
        boolean z16 = false;
        if (((LinkedList) h0Var.f292782d) != null && (!r6.isEmpty())) {
            z16 = true;
        }
        if (z16) {
            ah0.v.N("FinderLiveShoppingListExpose", new p2(h0Var, this, this.f373818c, this.f373819d));
        }
    }
}
