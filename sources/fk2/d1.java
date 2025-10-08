package fk2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f230242d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var) {
        super(0);
        this.f230242d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedListA0 = this.f230242d.A0();
        synchronized (f1.I) {
            f1.I.addAll(linkedListA0);
        }
        return oh5.f0.f319900a;
    }
}
