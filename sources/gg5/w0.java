package gg5;

/* loaded from: classes6.dex */
public class w0 extends z0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f247086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(v0 v0Var) {
        super(null);
        this.f247086e = v0Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        v0 v0Var = this.f247086e;
        v0Var.f247082e.set(true);
        try {
            Object objD = v0Var.d(this.f247098d);
            fe5.c.b(new v0$$a(v0Var, objD));
            return objD;
        } finally {
        }
    }
}
