package hg3;

import java.util.List;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final List f261473a;

    public g(List list) {
        this.f261473a = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && kotlin.jvm.internal.o.b(this.f261473a, ((g) obj).f261473a);
    }

    public int hashCode() {
        List list = this.f261473a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "DraftMpData(draftMessageList=" + this.f261473a + ')';
    }
}
