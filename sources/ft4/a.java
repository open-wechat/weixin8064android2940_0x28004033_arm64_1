package ft4;

/* loaded from: classes9.dex */
public abstract class a implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public d f233567d;

    public final d a(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        d dVar = this.f233567d;
        if (dVar == null || !dVar.getClass().isAssignableFrom(clazz)) {
            return null;
        }
        return dVar;
    }

    public final void b(Class clazz, l handler) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        kotlin.jvm.internal.o.g(handler, "handler");
        d dVar = this.f233567d;
        if (dVar == null || !dVar.getClass().isAssignableFrom(clazz)) {
            return;
        }
        handler.a(dVar);
    }

    public final a c() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type com.tencent.mm.sdk.statecenter.BaseState");
        return (a) objClone;
    }

    public Object clone() {
        return super.clone();
    }
}
