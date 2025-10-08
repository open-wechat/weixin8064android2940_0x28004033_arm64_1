package jm2;

/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f281180a;

    /* renamed from: b, reason: collision with root package name */
    public final x f281181b;

    /* renamed from: c, reason: collision with root package name */
    public final x f281182c;

    /* renamed from: d, reason: collision with root package name */
    public final x f281183d;

    public s(String username, x followRecorder, x noSeeAuthorRecorder, x noSeeFriendRecorder) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(followRecorder, "followRecorder");
        kotlin.jvm.internal.o.g(noSeeAuthorRecorder, "noSeeAuthorRecorder");
        kotlin.jvm.internal.o.g(noSeeFriendRecorder, "noSeeFriendRecorder");
        this.f281180a = username;
        this.f281181b = followRecorder;
        this.f281182c = noSeeAuthorRecorder;
        this.f281183d = noSeeFriendRecorder;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.o.b(this.f281180a, sVar.f281180a) && kotlin.jvm.internal.o.b(this.f281181b, sVar.f281181b) && kotlin.jvm.internal.o.b(this.f281182c, sVar.f281182c) && kotlin.jvm.internal.o.b(this.f281183d, sVar.f281183d);
    }

    public int hashCode() {
        return (((((this.f281180a.hashCode() * 31) + this.f281181b.hashCode()) * 31) + this.f281182c.hashCode()) * 31) + this.f281183d.hashCode();
    }

    public String toString() {
        return "RecorderStore(username=" + this.f281180a + ", followRecorder=" + this.f281181b + ", noSeeAuthorRecorder=" + this.f281182c + ", noSeeFriendRecorder=" + this.f281183d + ')';
    }
}
