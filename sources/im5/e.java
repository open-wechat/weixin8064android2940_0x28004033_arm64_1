package im5;

/* loaded from: classes15.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f271095a = new byte[65536];

    /* renamed from: b, reason: collision with root package name */
    public int f271096b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f271097c;

    public e(b bVar) {
    }

    public byte a(byte b16) {
        int i16 = this.f271096b;
        this.f271095a[i16] = b16;
        int i17 = (i16 + 1) & 65535;
        if (!this.f271097c && i17 < i16) {
            this.f271097c = true;
        }
        this.f271096b = i17;
        return b16;
    }
}
