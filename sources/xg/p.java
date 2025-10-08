package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class p implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423304a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423305b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423306c;

    public p(t tVar, c1 c1Var, u uVar) {
        this.f423306c = tVar;
        this.f423304a = c1Var;
        this.f423305b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423305b;
        this.f423306c.b((o2) obj, this.f423304a, uVar);
    }
}
