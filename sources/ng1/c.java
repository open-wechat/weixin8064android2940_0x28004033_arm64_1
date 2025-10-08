package ng1;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f311054d;

    /* renamed from: e */
    public final /* synthetic */ int f311055e;

    /* renamed from: f */
    public final /* synthetic */ int f311056f;

    /* renamed from: g */
    public final /* synthetic */ byte[] f311057g;

    public c(f fVar, boolean z16, int i16, int i17, byte[] bArr) {
        this.f311054d = z16;
        this.f311055e = i16;
        this.f311056f = i17;
        this.f311057g = bArr;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        hg1.i.M(this.f311054d, this.f311055e, this.f311056f, this.f311057g);
    }
}
