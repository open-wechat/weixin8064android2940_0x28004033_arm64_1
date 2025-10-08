package com.tencent.mm.plugin.finder.feed;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.sw0;

/* loaded from: classes9.dex */
public final class tq extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ vq f103250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq(vq vqVar) {
        super(1);
        this.f103250d = vqVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        LinkedList linkedList = (LinkedList) obj;
        vq vqVar = this.f103250d;
        com.tencent.mm.protobuf.g gVar = vqVar.f105064f;
        if (gVar != null) {
            return gVar;
        }
        if (linkedList != null) {
            ArrayList arrayList = vqVar.f105065g;
            if (arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new sf2.v((sw0) it.next()));
                }
                arrayList.addAll(arrayList2);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        return f0Var;
    }
}
