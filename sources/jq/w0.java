package jq;

import java.util.HashMap;

/* loaded from: classes10.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f282012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(a1 a1Var) {
        super(0);
        this.f282012d = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        while (true) {
            a1 a1Var = this.f282012d;
            if (a1Var.f281909a.size() <= 0) {
                break;
            }
            HashMap map = a1Var.f281910b;
            if (map.size() >= 3) {
                break;
            }
            u0 u0Var = (u0) a1Var.f281909a.removeFirst();
            String md52 = u0Var.f282010a.getMd5();
            kotlin.jvm.internal.o.f(md52, "getMd5(...)");
            map.put(md52, u0Var);
            up.h.f374649a.c(u0Var.f282010a, a1Var.f281912d);
        }
        return oh5.f0.f319900a;
    }
}
