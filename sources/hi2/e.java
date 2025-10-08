package hi2;

/* loaded from: classes2.dex */
public class e extends q {

    /* renamed from: a, reason: collision with root package name */
    public final int f261788a;

    /* renamed from: b, reason: collision with root package name */
    public final long f261789b;

    /* renamed from: c, reason: collision with root package name */
    public final long f261790c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i16, long j16, long j17, int i17, kotlin.jvm.internal.i iVar) {
        super(false, 1, null);
        i16 = (i17 & 1) != 0 ? -1 : i16;
        j16 = (i17 & 2) != 0 ? -1L : j16;
        j17 = (i17 & 4) != 0 ? -1L : j17;
        this.f261788a = i16;
        this.f261789b = j16;
        this.f261790c = j17;
    }
}
