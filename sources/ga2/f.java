package ga2;

import wq4.th1;

/* loaded from: classes3.dex */
public class f implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final th1 f236964d;

    public f(th1 th1Var) {
        this.f236964d = th1Var;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f236964d != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
