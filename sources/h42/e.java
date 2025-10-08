package h42;

/* loaded from: classes2.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final c f258924a;

    public e(c cVar) {
        this.f258924a = cVar;
    }

    public void a(a event) {
        kotlin.jvm.internal.o.g(event, "event");
        c cVar = this.f258924a;
        if (cVar != null) {
            cVar.b(event);
        }
    }
}
