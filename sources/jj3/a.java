package jj3;

import java.util.ArrayList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f280420a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f280421b;

    /* renamed from: c, reason: collision with root package name */
    public final String f280422c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f280423d;

    /* renamed from: e, reason: collision with root package name */
    public final long f280424e;

    /* renamed from: f, reason: collision with root package name */
    public final long f280425f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f280426g;

    public a(int i16, boolean z16, String videoPath, ArrayList imageList, long j16, long j17, boolean z17, int i17, i iVar) {
        z16 = (i17 & 2) != 0 ? false : z16;
        videoPath = (i17 & 4) != 0 ? "" : videoPath;
        imageList = (i17 & 8) != 0 ? new ArrayList() : imageList;
        j16 = (i17 & 16) != 0 ? 0L : j16;
        j17 = (i17 & 32) != 0 ? 0L : j17;
        z17 = (i17 & 64) != 0 ? false : z17;
        o.g(videoPath, "videoPath");
        o.g(imageList, "imageList");
        this.f280420a = i16;
        this.f280421b = z16;
        this.f280422c = videoPath;
        this.f280423d = imageList;
        this.f280424e = j16;
        this.f280425f = j17;
        this.f280426g = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f280420a == aVar.f280420a && this.f280421b == aVar.f280421b && o.b(this.f280422c, aVar.f280422c) && o.b(this.f280423d, aVar.f280423d) && this.f280424e == aVar.f280424e && this.f280425f == aVar.f280425f && this.f280426g == aVar.f280426g;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f280420a) * 31) + Boolean.hashCode(this.f280421b)) * 31) + this.f280422c.hashCode()) * 31) + this.f280423d.hashCode()) * 31) + Long.hashCode(this.f280424e)) * 31) + Long.hashCode(this.f280425f)) * 31) + Boolean.hashCode(this.f280426g);
    }

    public String toString() {
        return "CreateInfoOfGetRecommendTask(sceneValue=" + this.f280420a + ", isSimpleRequest=" + this.f280421b + ", videoPath=" + this.f280422c + ", imageList=" + this.f280423d + ", startTime=" + this.f280424e + ", endTime=" + this.f280425f + ", autoPlayAudio=" + this.f280426g + ')';
    }
}
