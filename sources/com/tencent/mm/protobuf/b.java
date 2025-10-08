package com.tencent.mm.protobuf;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class b extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f181691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f181692e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j jVar, LinkedList linkedList) {
        super(3);
        this.f181691d = jVar;
        this.f181692e = linkedList;
    }

    @Override // di5.q
    public Object invoke(Object k16, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        o.g(k16, "k");
        this.f181691d.getClass();
        e eVar = new e(new j[]{j.c(1, "key", 0, false, k16), j.c(2, "value", 0, false, obj)});
        eVar.set(0, k16);
        eVar.set(1, obj);
        LinkedList linkedList = this.f181692e;
        Iterator it = linkedList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (o.b(((e) it.next()).getOrDefault(0), k16)) {
                break;
            }
            i16++;
        }
        if (i16 != -1) {
            linkedList.remove(i16);
        }
        linkedList.add(eVar);
        return f0.f319900a;
    }
}
