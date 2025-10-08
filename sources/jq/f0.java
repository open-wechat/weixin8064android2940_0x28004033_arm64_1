package jq;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f281925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(k0 k0Var) {
        super(0);
        this.f281925d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = this.f281925d.f281958k.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).a(0);
        }
        return oh5.f0.f319900a;
    }
}
