package u8;

import com.google.android.exoplayer2.Format;
import h9.k;
import h9.n;
import j9.d0;
import java.util.Arrays;

/* loaded from: classes15.dex */
public abstract class b extends a {

    /* renamed from: i, reason: collision with root package name */
    public byte[] f371294i;

    /* renamed from: j, reason: collision with root package name */
    public int f371295j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f371296k;

    public b(k kVar, n nVar, int i16, Format format, int i17, Object obj, byte[] bArr) {
        super(kVar, nVar, i16, format, i17, obj, -9223372036854775807L, -9223372036854775807L);
        this.f371294i = bArr;
    }

    @Override // h9.e0
    public final void a() {
        try {
            this.f371293h.b(this.f371286a);
            int iA = 0;
            this.f371295j = 0;
            while (iA != -1 && !this.f371296k) {
                byte[] bArr = this.f371294i;
                if (bArr == null) {
                    this.f371294i = new byte[16384];
                } else if (bArr.length < this.f371295j + 16384) {
                    this.f371294i = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                iA = this.f371293h.a(this.f371294i, this.f371295j, 16384);
                if (iA != -1) {
                    this.f371295j += iA;
                }
            }
            if (!this.f371296k) {
                ((w8.c) this).f389621m = Arrays.copyOf(this.f371294i, this.f371295j);
            }
        } finally {
            d0.d(this.f371293h);
        }
    }

    @Override // h9.e0
    public final boolean b() {
        return this.f371296k;
    }

    @Override // h9.e0
    public final void c() {
        this.f371296k = true;
    }

    @Override // u8.a
    public long d() {
        return this.f371295j;
    }
}
