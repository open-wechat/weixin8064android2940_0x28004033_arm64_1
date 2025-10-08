package hi2;

import java.util.List;

/* loaded from: classes2.dex */
public class b0 extends s {

    /* renamed from: c, reason: collision with root package name */
    public final int f261774c;

    /* renamed from: d, reason: collision with root package name */
    public final long f261775d;

    /* JADX WARN: Illegal instructions before constructor call */
    public b0(List feeds, int i16, long j16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        j16 = (i17 & 4) != 0 ? -1L : j16;
        z16 = (i17 & 8) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(feeds, "feeds");
        super(feeds, z16);
        this.f261774c = i16;
        this.f261775d = j16;
    }
}
