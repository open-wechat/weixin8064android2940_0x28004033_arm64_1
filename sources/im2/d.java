package im2;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a */
    public final String f270947a;

    /* renamed from: b */
    public final di5.l f270948b;

    /* renamed from: c */
    public final di5.q f270949c;

    /* renamed from: d */
    public final String f270950d;

    /* renamed from: e */
    public long f270951e;

    /* renamed from: f */
    public final int f270952f;

    /* renamed from: g */
    public final c f270953g;

    public d(long j16, String imagePath, di5.l progressCallback, di5.q completeCallback) {
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        kotlin.jvm.internal.o.g(progressCallback, "progressCallback");
        kotlin.jvm.internal.o.g(completeCallback, "completeCallback");
        this.f270947a = imagePath;
        this.f270948b = progressCallback;
        this.f270949c = completeCallback;
        this.f270950d = "Finder.CommentImageUploadTask";
        this.f270951e = -1L;
        this.f270952f = 2;
        this.f270953g = new c(this);
    }
}
