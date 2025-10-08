package ko0;

import java.util.List;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f291760a;

    /* renamed from: b, reason: collision with root package name */
    public final List f291761b;

    public d(String groupID, List tasks) {
        kotlin.jvm.internal.o.g(groupID, "groupID");
        kotlin.jvm.internal.o.g(tasks, "tasks");
        this.f291760a = groupID;
        this.f291761b = tasks;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f291760a, dVar.f291760a) && kotlin.jvm.internal.o.b(this.f291761b, dVar.f291761b);
    }

    public int hashCode() {
        return (this.f291760a.hashCode() * 31) + this.f291761b.hashCode();
    }

    public String toString() {
        return "AudioTaskGroup(groupID=" + this.f291760a + ", tasks=" + this.f291761b + ')';
    }
}
