package dm2;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f214991a;

    /* renamed from: b, reason: collision with root package name */
    public final String f214992b;

    /* renamed from: c, reason: collision with root package name */
    public long f214993c;

    /* renamed from: d, reason: collision with root package name */
    public final long f214994d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f214995e;

    public a(String username, String nickname, long j16, long j17) {
        o.g(username, "username");
        o.g(nickname, "nickname");
        this.f214991a = username;
        this.f214992b = nickname;
        this.f214993c = j16;
        this.f214994d = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f214991a, aVar.f214991a) && o.b(this.f214992b, aVar.f214992b) && this.f214993c == aVar.f214993c && this.f214994d == aVar.f214994d;
    }

    public int hashCode() {
        return (((((this.f214991a.hashCode() * 31) + this.f214992b.hashCode()) * 31) + Long.hashCode(this.f214993c)) * 31) + Long.hashCode(this.f214994d);
    }

    public String toString() {
        return "MentionContact(username='" + this.f214991a + "', nickname='" + this.f214992b + "', start=" + this.f214993c + ", length=" + this.f214994d + ')';
    }
}
