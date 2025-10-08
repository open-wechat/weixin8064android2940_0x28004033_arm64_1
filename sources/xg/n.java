package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class n implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423298a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f423299b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f423300c;

    public n(t tVar, c1 c1Var, u uVar) {
        this.f423300c = tVar;
        this.f423298a = c1Var;
        this.f423299b = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        u uVar = this.f423299b;
        this.f423300c.b((o2) obj, this.f423298a, uVar);
    }
}
