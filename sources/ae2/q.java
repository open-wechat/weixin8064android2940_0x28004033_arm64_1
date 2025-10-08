package ae2;

import wq4.sq1;

/* loaded from: classes9.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final sq1 f2677a;

    /* renamed from: b, reason: collision with root package name */
    public final n f2678b;

    /* renamed from: c, reason: collision with root package name */
    public final o f2679c;

    public q(sq1 songInfo, n baseInfo, o musicResourceInfo) {
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        kotlin.jvm.internal.o.g(musicResourceInfo, "musicResourceInfo");
        this.f2677a = songInfo;
        this.f2678b = baseInfo;
        this.f2679c = musicResourceInfo;
    }

    public final String a() {
        String unique_id = this.f2677a.f410093e;
        kotlin.jvm.internal.o.f(unique_id, "unique_id");
        return unique_id;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f2677a, qVar.f2677a) && kotlin.jvm.internal.o.b(this.f2678b, qVar.f2678b) && kotlin.jvm.internal.o.b(this.f2679c, qVar.f2679c);
    }

    public int hashCode() {
        return (((this.f2677a.hashCode() * 31) + this.f2678b.hashCode()) * 31) + this.f2679c.hashCode();
    }

    public String toString() {
        return "LiveSongPlayResourceInfo(songInfo=" + this.f2677a + ", baseInfo=" + this.f2678b + ", musicResourceInfo=" + this.f2679c + ')';
    }
}
