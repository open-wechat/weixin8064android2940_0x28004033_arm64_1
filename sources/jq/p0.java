package jq;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q0 f281983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var) {
        super(0);
        this.f281983d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = this.f281983d.f281992f.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).a(0);
        }
        return oh5.f0.f319900a;
    }
}
