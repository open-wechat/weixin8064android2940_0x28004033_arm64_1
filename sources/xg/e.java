package xg;

import dh.t0;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public class e implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f423262a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f423263b;

    public e(v vVar, c1 c1Var) {
        this.f423263b = vVar;
        this.f423262a = c1Var;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        this.f423262a.q(new d(this, (o2) obj));
    }
}
