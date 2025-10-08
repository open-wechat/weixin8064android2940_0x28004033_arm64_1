package com.tencent.mm.plugin.finder.view;

import java.util.ArrayList;
import java.util.Iterator;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ni extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f124680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f124681e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(ArrayList arrayList, int i16) {
        super(0);
        this.f124680d = arrayList;
        this.f124681e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f124681e;
        ArrayList arrayList = this.f124680d;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fk2.k4 k4Var = fk2.k4.f230413a;
            if (!zHasNext) {
                al2 al2Var = new al2();
                al2Var.set(5, Integer.valueOf(this.f124681e));
                k4Var.b(arrayList2, al2Var, 0);
                return oh5.f0.f319900a;
            }
            sf2.h1 h1Var = (sf2.h1) it.next();
            arrayList2.add(k4Var.a(h1Var.getItemId(), 2004, h1Var.f355383d.getSessionBuffer(), i16));
        }
    }
}
