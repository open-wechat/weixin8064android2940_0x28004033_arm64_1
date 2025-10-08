package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class z3 extends o0 {

    /* renamed from: e, reason: collision with root package name */
    public static final z3 f293366e = new z3();

    @Override // kotlinx.coroutines.o0
    public void t(th5.l lVar, Runnable runnable) {
        d4 d4Var = (d4) lVar.get(d4.f292823e);
        if (d4Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        d4Var.f292824d = true;
    }

    @Override // kotlinx.coroutines.o0
    public String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // kotlinx.coroutines.o0
    public o0 y(int i16) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
