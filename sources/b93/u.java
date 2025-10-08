package b93;

import oh5.f0;

/* loaded from: classes9.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13430d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(0);
        this.f13430d = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f13430d;
        s83.c cVar = vVar.f13431d;
        if (cVar != null) {
            cVar.k(false, vVar);
        }
        return f0.f319900a;
    }
}
