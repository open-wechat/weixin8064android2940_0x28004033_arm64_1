package t43;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public e f361431a;

    /* renamed from: b, reason: collision with root package name */
    public final String f361432b;

    /* renamed from: c, reason: collision with root package name */
    public final int f361433c;

    /* renamed from: d, reason: collision with root package name */
    public final float f361434d;

    public f(e state, String msg, int i16, float f16, int i17, kotlin.jvm.internal.i iVar) {
        state = (i17 & 1) != 0 ? e.f361429q : state;
        msg = (i17 & 2) != 0 ? "" : msg;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        f16 = (i17 & 8) != 0 ? 0.0f : f16;
        o.g(state, "state");
        o.g(msg, "msg");
        this.f361431a = state;
        this.f361432b = msg;
        this.f361433c = i16;
        this.f361434d = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f361431a == fVar.f361431a && o.b(this.f361432b, fVar.f361432b) && this.f361433c == fVar.f361433c && Float.compare(this.f361434d, fVar.f361434d) == 0;
    }

    public int hashCode() {
        return (((((this.f361431a.hashCode() * 31) + this.f361432b.hashCode()) * 31) + Integer.hashCode(this.f361433c)) * 31) + Float.hashCode(this.f361434d);
    }

    public String toString() {
        return "LiveStateInfo(state=" + this.f361431a + ", msg=" + this.f361432b + ", ret=" + this.f361433c + ", progress=" + this.f361434d + ')';
    }
}
