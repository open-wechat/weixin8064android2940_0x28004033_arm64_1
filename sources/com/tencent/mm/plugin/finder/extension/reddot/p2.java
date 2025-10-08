package com.tencent.mm.plugin.finder.extension.reddot;

import android.util.SparseArray;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class p2 {

    /* renamed from: a */
    public static final p2 f99977a = new p2();

    public final void a(String tag, pp2.v8 storage, LinkedList mergeList, boolean z16) {
        pp2.v8 v8VarGe;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(storage, "storage");
        kotlin.jvm.internal.o.g(mergeList, "mergeList");
        if (z16) {
            v8VarGe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ge();
        } else {
            dz0.w6 w6Var = (dz0.w6) bv4.n0.c(dz0.w6.class);
            w6Var.getClass();
            rg0.j1.b().c();
            v8VarGe = (dl2.f0) ((oh5.n) w6Var.E).getValue();
        }
        LinkedList<ra> linkedListA = v8VarGe != null ? v8VarGe.a() : null;
        if (v8VarGe != null) {
            v8VarGe.d(linkedListA);
        }
        if (linkedListA == null || linkedListA.isEmpty()) {
            return;
        }
        if (mergeList.isEmpty()) {
            for (ra raVar : linkedListA) {
                raVar.v1(storage, false);
                mergeList.add(raVar);
            }
            return;
        }
        SparseArray sparseArray = new SparseArray();
        mergeList.addAll(linkedListA);
        Iterator it = mergeList.iterator();
        while (it.hasNext()) {
            ra raVar2 = (ra) it.next();
            int i16 = raVar2.field_ctrInfo.f404135e;
            ra raVar3 = (ra) sparseArray.get(i16);
            if (raVar3 == null) {
                sparseArray.put(i16, raVar2);
            } else if (raVar2.field_time > raVar3.field_time && !raVar2.m1()) {
                sparseArray.put(i16, raVar2);
            }
        }
        mergeList.clear();
        int size = sparseArray.size();
        for (int i17 = 0; i17 < size; i17++) {
            ra raVar4 = (ra) sparseArray.get(sparseArray.keyAt(i17));
            if (raVar4 != null) {
                raVar4.v1(storage, false);
                mergeList.add(raVar4);
                com.tencent.mm.sdk.platformtools.m2.j(tag, "mergeRedDotCtrInfoList insert " + raVar4, null);
            }
        }
    }
}
