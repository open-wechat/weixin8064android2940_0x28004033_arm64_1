package qp2;

import wq4.al2;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f338747d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f338747d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f338747d;
        sp2.i iVar = new sp2.i(jVar);
        al2 al2Var = jVar.f338750n;
        iVar.f357904i = al2Var != null ? al2Var.getInteger(7) : 0;
        return iVar;
    }
}
