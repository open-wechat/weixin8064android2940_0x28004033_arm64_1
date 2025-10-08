package cm3;

import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final d f25262a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25263b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25264c;

    public c(d soundType, int i16, boolean z16) {
        o.g(soundType, "soundType");
        this.f25262a = soundType;
        this.f25263b = i16;
        this.f25264c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f25262a == cVar.f25262a && this.f25263b == cVar.f25263b && this.f25264c == cVar.f25264c;
    }

    public int hashCode() {
        return (((this.f25262a.hashCode() * 31) + Integer.hashCode(this.f25263b)) * 31) + Boolean.hashCode(this.f25264c);
    }

    public String toString() {
        return "RingtonePlayInfo(soundType=" + this.f25262a + ", streamType=" + this.f25263b + ", isLoop=" + this.f25264c + ')';
    }
}
