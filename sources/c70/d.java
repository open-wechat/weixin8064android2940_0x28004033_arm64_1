package c70;

/* loaded from: classes10.dex */
public abstract class d {
    private e continuation;
    private final String name;

    public d(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.name = name;
    }

    public final void attach(e continuation) {
        kotlin.jvm.internal.o.g(continuation, "continuation");
        this.continuation = continuation;
    }

    public final e getContinuation() {
        e eVar = this.continuation;
        kotlin.jvm.internal.o.d(eVar);
        return eVar;
    }

    public final String getName() {
        return this.name;
    }

    public abstract void onResume();

    public abstract void onSuspend();
}
