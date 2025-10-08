package j1;

/* loaded from: classes12.dex */
public final class f3 implements e3, u2 {

    /* renamed from: d, reason: collision with root package name */
    public final th5.l f275606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f275607e;

    public f3(u2 state, th5.l coroutineContext) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(coroutineContext, "coroutineContext");
        this.f275606d = coroutineContext;
        this.f275607e = state;
    }

    @Override // kotlinx.coroutines.x0
    public th5.l getCoroutineContext() {
        return this.f275606d;
    }

    @Override // j1.d5
    public Object getValue() {
        return this.f275607e.getValue();
    }

    @Override // j1.u2
    public void setValue(Object obj) {
        this.f275607e.setValue(obj);
    }
}
