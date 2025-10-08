package ko1;

/* loaded from: classes10.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f292221a;

    /* renamed from: b, reason: collision with root package name */
    public final long f292222b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f292223c;

    /* renamed from: d, reason: collision with root package name */
    public long f292224d;

    public m0(int i16, long j16, boolean z16) {
        this.f292221a = i16;
        this.f292222b = j16;
        this.f292223c = z16;
        this.f292224d = z16 ? j16 : 0L;
    }

    public /* synthetic */ m0(int i16, long j16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, (i17 & 2) != 0 ? 0L : j16, (i17 & 4) != 0 ? true : z16);
    }
}
