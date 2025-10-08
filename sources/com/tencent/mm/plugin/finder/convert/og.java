package com.tencent.mm.plugin.finder.convert;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class og extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f98505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qg f98506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(LinkedList linkedList, qg qgVar) {
        super(0);
        this.f98505d = linkedList;
        this.f98506e = qgVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = this.f98505d;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fk2.k4 k4Var = fk2.k4.f230413a;
            int integer = 0;
            qg qgVar = this.f98506e;
            if (!zHasNext) {
                k4Var.b(arrayList, qgVar.f98646f, 0);
                return oh5.f0.f319900a;
            }
            sf2.h1 h1Var = (sf2.h1) it.next();
            long itemId = h1Var.getItemId();
            String sessionBuffer = h1Var.f355383d.getSessionBuffer();
            al2 al2Var = qgVar.f98646f;
            if (al2Var != null) {
                integer = al2Var.getInteger(5);
            }
            arrayList.add(k4Var.a(itemId, 2004, sessionBuffer, integer));
        }
    }
}
