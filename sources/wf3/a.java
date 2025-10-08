package wf3;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f391594a;

    /* renamed from: b, reason: collision with root package name */
    public long f391595b;

    /* renamed from: c, reason: collision with root package name */
    public final String f391596c;

    /* renamed from: d, reason: collision with root package name */
    public final long f391597d;

    public a(String userName, long j16, String source, long j17, int i16, kotlin.jvm.internal.i iVar) {
        userName = (i16 & 1) != 0 ? "" : userName;
        j16 = (i16 & 2) != 0 ? 0L : j16;
        source = (i16 & 4) != 0 ? "" : source;
        j17 = (i16 & 8) != 0 ? 0L : j17;
        o.g(userName, "userName");
        o.g(source, "source");
        this.f391594a = userName;
        this.f391595b = j16;
        this.f391596c = source;
        this.f391597d = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f391594a, aVar.f391594a) && this.f391595b == aVar.f391595b && o.b(this.f391596c, aVar.f391596c) && this.f391597d == aVar.f391597d;
    }

    public int hashCode() {
        return (((((this.f391594a.hashCode() * 31) + Long.hashCode(this.f391595b)) * 31) + this.f391596c.hashCode()) * 31) + Long.hashCode(this.f391597d);
    }

    public String toString() {
        return "ConversationData(userName=" + this.f391594a + ", conversationTime=" + this.f391595b + ", source=" + this.f391596c + ", addContactTime=" + this.f391597d + ')';
    }
}
