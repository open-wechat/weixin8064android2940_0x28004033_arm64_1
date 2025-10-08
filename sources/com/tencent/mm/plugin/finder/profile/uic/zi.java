package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.e54;

/* loaded from: classes2.dex */
public final class zi implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f117572d;

    public zi(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC) {
        this.f117572d = finderProfileTingAudioWithCollectionUIC;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        nj2.c cVar = (nj2.c) holder.f20435i;
        o00.e eVar = (o00.e) bv4.n0.c(o00.e.class);
        eVar.getClass();
        gf5.s7 s7Var = new gf5.s7();
        e54 e54Var = cVar.f311860e;
        s7Var.f244184d = e54Var != null ? nj2.a.a(e54Var) : null;
        boolean[] zArr = s7Var.f244187g;
        zArr[1] = true;
        LinkedList linkedList = new LinkedList();
        FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC = this.f117572d;
        LinkedList<sf2.j5> linkedListQ = finderProfileTingAudioWithCollectionUIC.f116557i.Q();
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListQ, 10));
        for (sf2.j5 j5Var : linkedListQ) {
            kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.profile.ting.FinderTingAudioListItem");
            arrayList.add(nj2.d.a(((nj2.c) j5Var).f311859d));
        }
        linkedList.addAll(arrayList);
        s7Var.f244185e = linkedList;
        zArr[2] = true;
        s7Var.f244186f = i16;
        zArr[3] = true;
        ((mp2.g) eVar).fa(finderProfileTingAudioWithCollectionUIC.getContext(), s7Var.toByteArray(), null, false);
    }
}
