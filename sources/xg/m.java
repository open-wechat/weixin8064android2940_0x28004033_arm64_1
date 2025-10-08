package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class m implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423295a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423296b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423297c;

    public m(t tVar, c1 c1Var, u uVar) {
        this.f423297c = tVar;
        this.f423295a = c1Var;
        this.f423296b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423296b;
        this.f423297c.b((o2) obj, this.f423295a, uVar);
    }
}
