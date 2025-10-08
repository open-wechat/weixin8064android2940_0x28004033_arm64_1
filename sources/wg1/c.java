package wg1;

import kotlin.jvm.internal.q;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xn4.h f391894d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(xn4.h hVar) {
        super(0);
        this.f391894d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        zk0 zk0Var = new zk0();
        xn4.h hVar = this.f391894d;
        zk0Var.h0(hVar.getString(hVar.f329097d + 3));
        int i16 = hVar.f329097d;
        zk0Var.k0(hVar.getInteger(i16 + 2));
        zk0Var.R0(hVar.getString(i16 + 0));
        zk0Var.l0(hVar.p());
        return zk0Var;
    }
}
