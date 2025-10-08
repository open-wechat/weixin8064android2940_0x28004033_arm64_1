package pj0;

/* loaded from: classes7.dex */
public abstract class d {

    /* renamed from: d */
    public c f327730d;

    /* renamed from: e */
    public v f327731e;

    public abstract void a();

    public void b(u status) {
        kotlin.jvm.internal.o.g(status, "status");
        v vVar = this.f327731e;
        if (vVar != null) {
            ah0.v.V(new g(((h) vVar).f327740a, this, status));
        } else {
            kotlin.jvm.internal.o.o("watch");
            throw null;
        }
    }

    public boolean c(d newTask) {
        kotlin.jvm.internal.o.g(newTask, "newTask");
        return true;
    }

    public abstract String d();
}
