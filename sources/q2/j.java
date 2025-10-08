package q2;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final b2 f332405a;

    public j(boolean z16) {
        oh5.h.b(oh5.i.f319905f, i.f332398d);
        this.f332405a = new b2(new h());
    }

    public final void a(w node) {
        kotlin.jvm.internal.o.g(node, "node");
        if (!node.x()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f332405a.add(node);
    }

    public final boolean b(w node) {
        kotlin.jvm.internal.o.g(node, "node");
        if (node.x()) {
            return this.f332405a.remove(node);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public String toString() {
        String string = this.f332405a.toString();
        kotlin.jvm.internal.o.f(string, "set.toString()");
        return string;
    }
}
