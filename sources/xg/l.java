package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class l implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423292a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423293b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423294c;

    public l(t tVar, c1 c1Var, u uVar) {
        this.f423294c = tVar;
        this.f423292a = c1Var;
        this.f423293b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423293b;
        this.f423294c.b((o2) obj, this.f423292a, uVar);
    }
}
