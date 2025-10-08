package wr0;

import java.util.Objects;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* loaded from: classes6.dex */
public final class k extends th5.a implements q0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f416743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p0 p0Var, n nVar) {
        super(p0Var);
        this.f416743d = nVar;
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        Objects.toString(th6);
        vr0.b bVar = vr0.b.f385589a;
        n nVar = this.f416743d;
        bVar.b(nVar.f416756i);
        nVar.f(th6);
    }
}
