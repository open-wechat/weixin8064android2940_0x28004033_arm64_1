package vj3;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f383480a;

    /* renamed from: b, reason: collision with root package name */
    public final String f383481b;

    /* renamed from: c, reason: collision with root package name */
    public final long f383482c;

    public a(long j16, String str, long j17) {
        this.f383480a = j16;
        this.f383481b = str;
        this.f383482c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f383480a == aVar.f383480a && o.b(this.f383481b, aVar.f383481b) && this.f383482c == aVar.f383482c;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f383480a) * 31;
        String str = this.f383481b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.f383482c);
    }

    public String toString() {
        return "MusicData(musicId=" + this.f383480a + ", musicUrl=" + this.f383481b + ", duration=" + this.f383482c + ')';
    }

    public /* synthetic */ a(long j16, String str, long j17, int i16, i iVar) {
        this(j16, str, (i16 & 4) != 0 ? 0L : j17);
    }
}
