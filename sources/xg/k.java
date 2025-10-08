package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class k implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423289a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423290b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423291c;

    public k(t tVar, c1 c1Var, u uVar) {
        this.f423291c = tVar;
        this.f423289a = c1Var;
        this.f423290b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423290b;
        this.f423291c.b((o2) obj, this.f423289a, uVar);
    }
}
