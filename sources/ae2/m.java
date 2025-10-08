package ae2;

import wq4.th1;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f2660a;

    /* renamed from: b, reason: collision with root package name */
    public final th1 f2661b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2662c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2663d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2664e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2665f;

    public m(String userId, th1 th1Var, String uniQueId, String songId, String songName, int i16) {
        kotlin.jvm.internal.o.g(userId, "userId");
        kotlin.jvm.internal.o.g(uniQueId, "uniQueId");
        kotlin.jvm.internal.o.g(songId, "songId");
        kotlin.jvm.internal.o.g(songName, "songName");
        this.f2660a = userId;
        this.f2661b = th1Var;
        this.f2662c = uniQueId;
        this.f2663d = songId;
        this.f2664e = songName;
        this.f2665f = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f2660a, mVar.f2660a) && kotlin.jvm.internal.o.b(this.f2661b, mVar.f2661b) && kotlin.jvm.internal.o.b(this.f2662c, mVar.f2662c) && kotlin.jvm.internal.o.b(this.f2663d, mVar.f2663d) && kotlin.jvm.internal.o.b(this.f2664e, mVar.f2664e) && this.f2665f == mVar.f2665f;
    }

    public int hashCode() {
        int iHashCode = this.f2660a.hashCode() * 31;
        th1 th1Var = this.f2661b;
        return ((((((((iHashCode + (th1Var == null ? 0 : th1Var.hashCode())) * 31) + this.f2662c.hashCode()) * 31) + this.f2663d.hashCode()) * 31) + this.f2664e.hashCode()) * 31) + Integer.hashCode(this.f2665f);
    }

    public String toString() {
        return "LiveSimpleSongInfo(userId=" + this.f2660a + ", singerContact=" + this.f2661b + ", uniQueId=" + this.f2662c + ", songId=" + this.f2663d + ", songName=" + this.f2664e + ", scoreSdkFlag=" + this.f2665f + ')';
    }
}
