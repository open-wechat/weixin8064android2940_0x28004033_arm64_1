package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class q implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423307a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423308b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423309c;

    public q(t tVar, c1 c1Var, u uVar) {
        this.f423309c = tVar;
        this.f423307a = c1Var;
        this.f423308b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423308b;
        this.f423309c.b((o2) obj, this.f423307a, uVar);
    }
}
