package h00;

import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f257188a;

    public a(String dataId) {
        o.g(dataId, "dataId");
        this.f257188a = dataId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f257188a, ((a) obj).f257188a);
    }

    public int hashCode() {
        return this.f257188a.hashCode();
    }

    public String toString() {
        return "ExtInfo(dataId=" + this.f257188a + ')';
    }
}
