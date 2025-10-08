package vd0;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f380948a;

    /* renamed from: b, reason: collision with root package name */
    public final long f380949b;

    /* renamed from: c, reason: collision with root package name */
    public final long f380950c;

    /* renamed from: d, reason: collision with root package name */
    public final int f380951d;

    /* renamed from: e, reason: collision with root package name */
    public final int f380952e;

    /* renamed from: f, reason: collision with root package name */
    public final int f380953f;

    /* renamed from: g, reason: collision with root package name */
    public final int f380954g;

    /* renamed from: h, reason: collision with root package name */
    public final int f380955h;

    /* renamed from: i, reason: collision with root package name */
    public final String f380956i;

    public b(String str, long j16, long j17, int i16, int i17, int i18, int i19, int i26, String str2) {
        this.f380948a = str;
        this.f380949b = j16;
        this.f380950c = j17;
        this.f380951d = i16;
        this.f380952e = i17;
        this.f380953f = i18;
        this.f380954g = i19;
        this.f380955h = i26;
        this.f380956i = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f380948a, bVar.f380948a) && this.f380949b == bVar.f380949b && this.f380950c == bVar.f380950c && this.f380951d == bVar.f380951d && this.f380952e == bVar.f380952e && this.f380953f == bVar.f380953f && this.f380954g == bVar.f380954g && this.f380955h == bVar.f380955h && o.b(this.f380956i, bVar.f380956i);
    }

    public int hashCode() {
        String str = this.f380948a;
        int iHashCode = (((((((((((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.f380949b)) * 31) + Long.hashCode(this.f380950c)) * 31) + Integer.hashCode(this.f380951d)) * 31) + Integer.hashCode(this.f380952e)) * 31) + Integer.hashCode(this.f380953f)) * 31) + Integer.hashCode(this.f380954g)) * 31) + Integer.hashCode(this.f380955h)) * 31;
        String str2 = this.f380956i;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "MiniGameVideoReportInfo(appId=" + this.f380948a + ", uiArea=" + this.f380949b + ", positionId=" + this.f380950c + ", actionId=" + this.f380951d + ", opType=" + this.f380952e + ", actionStatus=" + this.f380953f + ", miniGameVersion=" + this.f380954g + ", appState=" + this.f380955h + ", extInfo=" + this.f380956i + ')';
    }

    public /* synthetic */ b(String str, long j16, long j17, int i16, int i17, int i18, int i19, int i26, String str2, int i27, i iVar) {
        this((i27 & 1) != 0 ? null : str, (i27 & 2) != 0 ? 601L : j16, (i27 & 4) != 0 ? 0L : j17, (i27 & 8) != 0 ? 0 : i16, (i27 & 16) != 0 ? 0 : i17, (i27 & 32) != 0 ? 0 : i18, (i27 & 64) != 0 ? 0 : i19, (i27 & 128) == 0 ? i26 : 0, (i27 & 256) == 0 ? str2 : null);
    }
}
