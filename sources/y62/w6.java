package y62;

import wq4.kw1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class w6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f432049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kw1 f432050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xa1 f432051f;

    public w6(j7 j7Var, kw1 kw1Var, xa1 xa1Var) {
        this.f432049d = j7Var;
        this.f432050e = kw1Var;
        this.f432051f = xa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.l.f(null, new v6(this.f432049d, this.f432050e, this.f432051f, null), 1, null);
    }
}
