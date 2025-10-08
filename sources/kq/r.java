package kq;

import oh5.f0;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v f293535d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar) {
        super(1);
        this.f293535d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        v vVar = this.f293535d;
        if (zBooleanValue) {
            vVar.a(0, null);
        } else {
            vVar.getClass();
            new q(vVar.f293521a, vVar.f293522b, new u(vVar));
        }
        return f0.f319900a;
    }
}
