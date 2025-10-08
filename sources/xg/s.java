package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class s implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423314b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423315c;

    public s(t tVar, c1 c1Var, u uVar) {
        this.f423315c = tVar;
        this.f423313a = c1Var;
        this.f423314b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423314b;
        this.f423315c.b((o2) obj, this.f423313a, uVar);
    }
}
