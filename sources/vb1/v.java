package vb1;

import oh5.f0;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f380780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar) {
        super(0);
        this.f380780d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        ub1.g gVar = this.f380780d.f371807a;
        ub1.g gVar2 = ub1.g.DESTROYED;
        if (gVar.compareTo(gVar2) < 0) {
            y.a(this.f380780d, ub1.g.PAUSED);
            y.a(this.f380780d, gVar2);
        }
        return f0.f319900a;
    }
}
