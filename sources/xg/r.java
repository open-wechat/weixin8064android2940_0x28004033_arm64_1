package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class r implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423311b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423312c;

    public r(t tVar, c1 c1Var, u uVar) {
        this.f423312c = tVar;
        this.f423310a = c1Var;
        this.f423311b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423311b;
        this.f423312c.b((o2) obj, this.f423310a, uVar);
    }
}
