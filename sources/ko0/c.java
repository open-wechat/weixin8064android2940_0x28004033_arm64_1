package ko0;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f291757a;

    /* renamed from: b, reason: collision with root package name */
    public final String f291758b;

    /* renamed from: c, reason: collision with root package name */
    public final r f291759c;

    public c(String groupID, String taskID, r data) {
        kotlin.jvm.internal.o.g(groupID, "groupID");
        kotlin.jvm.internal.o.g(taskID, "taskID");
        kotlin.jvm.internal.o.g(data, "data");
        this.f291757a = groupID;
        this.f291758b = taskID;
        this.f291759c = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f291757a, cVar.f291757a) && kotlin.jvm.internal.o.b(this.f291758b, cVar.f291758b) && kotlin.jvm.internal.o.b(this.f291759c, cVar.f291759c);
    }

    public int hashCode() {
        return (((this.f291757a.hashCode() * 31) + this.f291758b.hashCode()) * 31) + this.f291759c.hashCode();
    }

    public String toString() {
        return "AudioTask(groupID=" + this.f291757a + ", taskID=" + this.f291758b + ", data=" + this.f291759c + ')';
    }
}
