package d53;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f208198a;

    /* renamed from: b, reason: collision with root package name */
    public final String f208199b;

    /* renamed from: c, reason: collision with root package name */
    public final String f208200c;

    /* renamed from: d, reason: collision with root package name */
    public final long f208201d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f208202e;

    public c(String id6, String thumbPath, String filePath, String originFileName, long j16, boolean z16, int i16, i iVar) {
        thumbPath = (i16 & 2) != 0 ? "" : thumbPath;
        filePath = (i16 & 4) != 0 ? "" : filePath;
        originFileName = (i16 & 8) != 0 ? "" : originFileName;
        j16 = (i16 & 16) != 0 ? 0L : j16;
        z16 = (i16 & 32) != 0 ? false : z16;
        o.g(id6, "id");
        o.g(thumbPath, "thumbPath");
        o.g(filePath, "filePath");
        o.g(originFileName, "originFileName");
        this.f208198a = id6;
        this.f208199b = thumbPath;
        this.f208200c = filePath;
        this.f208201d = j16;
        this.f208202e = z16;
    }
}
