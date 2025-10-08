package uk2;

import dz0.pa;
import java.util.LinkedList;
import md2.k4;
import wq4.al2;

/* loaded from: classes3.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f373810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f373811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f373812f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(kotlin.jvm.internal.h0 h0Var, q2 q2Var, al2 al2Var, tb2.e eVar) {
        super(0);
        this.f373810d = h0Var;
        this.f373811e = al2Var;
        this.f373812f = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        kotlin.jvm.internal.h0 h0Var = this.f373810d;
        LinkedList linkedList = (LinkedList) h0Var.f292782d;
        int i16 = 0;
        int size = linkedList != null ? linkedList.size() : 0;
        LinkedList linkedList2 = (LinkedList) h0Var.f292782d;
        if (linkedList2 != null) {
            for (Object obj : linkedList2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                long jLongValue = ((Number) obj).longValue();
                if (i16 >= 9) {
                    break;
                }
                sb6.append(jLongValue);
                if (i16 < size - 1) {
                    sb6.append("|");
                }
                i16 = i17;
            }
        }
        pa paVar = (pa) bv4.n0.c(pa.class);
        k4 k4Var = k4.f304092a;
        tb2.e eVar = this.f373812f;
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((dz0.d2) paVar).yc(this.f373811e, 18054, k4.m0(k4Var, eVar, 32, string, 0, 8, null));
        return oh5.f0.f319900a;
    }
}
