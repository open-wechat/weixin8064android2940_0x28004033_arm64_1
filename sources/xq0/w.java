package xq0;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f426785a;

    /* renamed from: b, reason: collision with root package name */
    public final String f426786b;

    /* renamed from: c, reason: collision with root package name */
    public final String f426787c;

    public w(String musicId, String musicName, String singerNames) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
        kotlin.jvm.internal.o.g(musicName, "musicName");
        kotlin.jvm.internal.o.g(singerNames, "singerNames");
        this.f426785a = musicId;
        this.f426786b = musicName;
        this.f426787c = singerNames;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.o.b(this.f426785a, wVar.f426785a) && kotlin.jvm.internal.o.b(this.f426786b, wVar.f426786b) && kotlin.jvm.internal.o.b(this.f426787c, wVar.f426787c);
    }

    public int hashCode() {
        return (((this.f426785a.hashCode() * 31) + this.f426786b.hashCode()) * 31) + this.f426787c.hashCode();
    }

    public String toString() {
        return "MusicShowInfo(musicId=" + this.f426785a + ", musicName=" + this.f426786b + ", singerNames=" + this.f426787c + ')';
    }
}
