package sr4;

import java.util.Arrays;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f358396a;

    /* renamed from: b, reason: collision with root package name */
    public final String f358397b;

    /* renamed from: c, reason: collision with root package name */
    public final long f358398c;

    /* renamed from: d, reason: collision with root package name */
    public final String f358399d;

    /* renamed from: e, reason: collision with root package name */
    public final String f358400e;

    /* renamed from: f, reason: collision with root package name */
    public final int f358401f;

    /* renamed from: g, reason: collision with root package name */
    public final long f358402g;

    /* renamed from: h, reason: collision with root package name */
    public final int f358403h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f358404i;

    public a(int i16, String workTagId, long j16, String videoMixPath, String thumbPath, int i17, long j17, int i18, byte[] bArr, int i19, i iVar) {
        i17 = (i19 & 32) != 0 ? -1 : i17;
        j17 = (i19 & 64) != 0 ? 0L : j17;
        i18 = (i19 & 128) != 0 ? 0 : i18;
        bArr = (i19 & 256) != 0 ? null : bArr;
        o.g(workTagId, "workTagId");
        o.g(videoMixPath, "videoMixPath");
        o.g(thumbPath, "thumbPath");
        this.f358396a = i16;
        this.f358397b = workTagId;
        this.f358398c = j16;
        this.f358399d = videoMixPath;
        this.f358400e = thumbPath;
        this.f358401f = i17;
        this.f358402g = j17;
        this.f358403h = i18;
        this.f358404i = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f358396a == aVar.f358396a && o.b(this.f358397b, aVar.f358397b) && this.f358398c == aVar.f358398c && o.b(this.f358399d, aVar.f358399d) && o.b(this.f358400e, aVar.f358400e) && this.f358401f == aVar.f358401f && this.f358402g == aVar.f358402g && this.f358403h == aVar.f358403h && o.b(this.f358404i, aVar.f358404i);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((Integer.hashCode(this.f358396a) * 31) + this.f358397b.hashCode()) * 31) + Long.hashCode(this.f358398c)) * 31) + this.f358399d.hashCode()) * 31) + this.f358400e.hashCode()) * 31) + Integer.hashCode(this.f358401f)) * 31) + Long.hashCode(this.f358402g)) * 31) + Integer.hashCode(this.f358403h)) * 31;
        byte[] bArr = this.f358404i;
        return iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public String toString() {
        return "BackgroundVideoBean(workType=" + this.f358396a + ", workTagId=" + this.f358397b + ", confirmRemuxTime=" + this.f358398c + ", videoMixPath=" + this.f358399d + ", thumbPath=" + this.f358400e + ", muxResult=" + this.f358401f + ", muxFinishTime=" + this.f358402g + ", exportVideoDurationMs=" + this.f358403h + ", extInfo=" + Arrays.toString(this.f358404i) + ')';
    }
}
