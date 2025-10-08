package w71;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xd1.a f389493d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f389494e;

    public e(g gVar, xd1.a aVar, byte[] bArr) {
        this.f389493d = aVar;
        this.f389494e = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f389493d.setImageByteArray(this.f389494e);
    }
}
