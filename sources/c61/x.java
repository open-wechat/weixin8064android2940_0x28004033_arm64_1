package c61;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ArrayList arrayList) {
        super(1);
        this.f19804d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        e61.d dVar = e61.d.f218966n;
        boolean zB = kotlin.jvm.internal.o.b(it, dVar.f218973d);
        ArrayList arrayList = this.f19804d;
        if (zB) {
            arrayList.add(dVar);
        } else {
            e61.d dVar2 = e61.d.f218967o;
            if (kotlin.jvm.internal.o.b(it, dVar2.f218973d)) {
                arrayList.add(dVar2);
            } else {
                e61.d dVar3 = e61.d.f218969q;
                if (kotlin.jvm.internal.o.b(it, dVar3.f218973d)) {
                    arrayList.add(dVar3);
                } else {
                    e61.d dVar4 = e61.d.f218970r;
                    if (kotlin.jvm.internal.o.b(it, dVar4.f218973d)) {
                        arrayList.add(dVar4);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
