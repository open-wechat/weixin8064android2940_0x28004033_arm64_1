package jb2;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f279033a;

    /* renamed from: b, reason: collision with root package name */
    public final String f279034b;

    /* renamed from: c, reason: collision with root package name */
    public final String f279035c;

    /* renamed from: d, reason: collision with root package name */
    public final String f279036d;

    public e(int i16, String sdkUserId, String userName, String sessionId) {
        o.g(sdkUserId, "sdkUserId");
        o.g(userName, "userName");
        o.g(sessionId, "sessionId");
        this.f279033a = i16;
        this.f279034b = sdkUserId;
        this.f279035c = userName;
        this.f279036d = sessionId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f279033a == eVar.f279033a && o.b(this.f279034b, eVar.f279034b) && o.b(this.f279035c, eVar.f279035c) && o.b(this.f279036d, eVar.f279036d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f279033a) * 31) + this.f279034b.hashCode()) * 31) + this.f279035c.hashCode()) * 31) + this.f279036d.hashCode();
    }

    public String toString() {
        return "CloseMicIntercomData(scene=" + this.f279033a + ", sdkUserId=" + this.f279034b + ", userName=" + this.f279035c + ", sessionId=" + this.f279036d + ')';
    }
}
