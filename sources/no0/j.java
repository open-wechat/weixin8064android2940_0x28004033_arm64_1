package no0;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final e f312954a;

    /* renamed from: b, reason: collision with root package name */
    public final e f312955b;

    /* renamed from: c, reason: collision with root package name */
    public final e f312956c;

    public j(e eVar, e inFirstPanel, e inEditPanel) {
        o.g(eVar, "default");
        o.g(inFirstPanel, "inFirstPanel");
        o.g(inEditPanel, "inEditPanel");
        this.f312954a = eVar;
        this.f312955b = inFirstPanel;
        this.f312956c = inEditPanel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return o.b(this.f312954a, jVar.f312954a) && o.b(this.f312955b, jVar.f312955b) && o.b(this.f312956c, jVar.f312956c);
    }

    public int hashCode() {
        return (((this.f312954a.hashCode() * 31) + this.f312955b.hashCode()) * 31) + this.f312956c.hashCode();
    }

    public String toString() {
        return "SegmentHandleBoxShowOptions(default=" + this.f312954a + ", inFirstPanel=" + this.f312955b + ", inEditPanel=" + this.f312956c + ')';
    }
}
