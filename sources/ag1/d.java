package ag1;

/* loaded from: classes14.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f3002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3004f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f3005g;

    public d(g gVar, boolean z16, int i16, int i17, byte[] bArr) {
        this.f3002d = z16;
        this.f3003e = i16;
        this.f3004f = i17;
        this.f3005g = bArr;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        hg1.i.M(this.f3002d, this.f3003e, this.f3004f, this.f3005g);
    }
}
