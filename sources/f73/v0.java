package f73;

import sf2.j5;

/* loaded from: classes12.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final j5 f226567a;

    /* renamed from: b, reason: collision with root package name */
    public final String f226568b;

    /* renamed from: c, reason: collision with root package name */
    public final dj2.m f226569c;

    public v0(j5 data, String mediaId, dj2.m taskInfo) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        this.f226567a = data;
        this.f226568b = mediaId;
        this.f226569c = taskInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return kotlin.jvm.internal.o.b(this.f226567a, v0Var.f226567a) && kotlin.jvm.internal.o.b(this.f226568b, v0Var.f226568b) && kotlin.jvm.internal.o.b(this.f226569c, v0Var.f226569c);
    }

    public int hashCode() {
        return (((this.f226567a.hashCode() * 31) + this.f226568b.hashCode()) * 31) + this.f226569c.hashCode();
    }

    public String toString() {
        return "PreloadFeed(data=" + this.f226567a + ", mediaId=" + this.f226568b + ", taskInfo=" + this.f226569c + ')';
    }
}
