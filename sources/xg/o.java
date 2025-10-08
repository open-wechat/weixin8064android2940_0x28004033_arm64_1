package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class o implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423301a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423302b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423303c;

    public o(t tVar, c1 c1Var, u uVar) {
        this.f423303c = tVar;
        this.f423301a = c1Var;
        this.f423302b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423302b;
        this.f423303c.b((o2) obj, this.f423301a, uVar);
    }
}
