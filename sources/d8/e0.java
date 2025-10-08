package d8;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes15.dex */
public final class e0 implements f {

    /* renamed from: d, reason: collision with root package name */
    public d0 f208741d;

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f208744g;

    /* renamed from: h, reason: collision with root package name */
    public ShortBuffer f208745h;

    /* renamed from: i, reason: collision with root package name */
    public ByteBuffer f208746i;

    /* renamed from: j, reason: collision with root package name */
    public long f208747j;

    /* renamed from: k, reason: collision with root package name */
    public long f208748k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f208749l;

    /* renamed from: e, reason: collision with root package name */
    public float f208742e = 1.0f;

    /* renamed from: f, reason: collision with root package name */
    public float f208743f = 1.0f;

    /* renamed from: b, reason: collision with root package name */
    public int f208739b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f208740c = -1;

    public e0() {
        ByteBuffer byteBuffer = f.f208750a;
        this.f208744g = byteBuffer;
        this.f208745h = byteBuffer.asShortBuffer();
        this.f208746i = byteBuffer;
    }

    @Override // d8.f
    public boolean a() {
        return Math.abs(this.f208742e - 1.0f) >= 0.01f || Math.abs(this.f208743f - 1.0f) >= 0.01f;
    }

    @Override // d8.f
    public void b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f208747j += iRemaining;
            d0 d0Var = this.f208741d;
            d0Var.getClass();
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i16 = d0Var.f208716b;
            int i17 = iRemaining2 / i16;
            int i18 = i17 * i16 * 2;
            int i19 = d0Var.f208731q + i17;
            int i26 = d0Var.f208721g;
            if (i19 > i26) {
                int i27 = i26 + (i26 / 2) + i17;
                d0Var.f208721g = i27;
                d0Var.f208722h = Arrays.copyOf(d0Var.f208722h, i27 * i16);
            }
            shortBufferAsShortBuffer.get(d0Var.f208722h, d0Var.f208731q * i16, i18 / 2);
            d0Var.f208731q += i17;
            d0Var.e();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
        int i28 = this.f208741d.f208732r * this.f208739b * 2;
        if (i28 > 0) {
            if (this.f208744g.capacity() < i28) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i28).order(ByteOrder.nativeOrder());
                this.f208744g = byteBufferOrder;
                this.f208745h = byteBufferOrder.asShortBuffer();
            } else {
                this.f208744g.clear();
                this.f208745h.clear();
            }
            d0 d0Var2 = this.f208741d;
            ShortBuffer shortBuffer = this.f208745h;
            d0Var2.getClass();
            int iRemaining3 = shortBuffer.remaining();
            int i29 = d0Var2.f208716b;
            int iMin = Math.min(iRemaining3 / i29, d0Var2.f208732r);
            int i36 = iMin * i29;
            shortBuffer.put(d0Var2.f208724j, 0, i36);
            int i37 = d0Var2.f208732r - iMin;
            d0Var2.f208732r = i37;
            short[] sArr = d0Var2.f208724j;
            System.arraycopy(sArr, i36, sArr, 0, i37 * i29);
            this.f208748k += i28;
            this.f208744g.limit(i28);
            this.f208746i = this.f208744g;
        }
    }

    @Override // d8.f
    public int c() {
        return this.f208739b;
    }

    @Override // d8.f
    public int d() {
        return 2;
    }

    @Override // d8.f
    public void e() {
        d0 d0Var = this.f208741d;
        int i16 = d0Var.f208731q;
        float f16 = d0Var.f208729o;
        float f17 = d0Var.f208730p;
        int i17 = d0Var.f208732r + ((int) ((((i16 / (f16 / f17)) + d0Var.f208733s) / f17) + 0.5f));
        int i18 = d0Var.f208719e * 2;
        int i19 = i18 + i16;
        int i26 = i16 + i19;
        int i27 = d0Var.f208721g;
        int i28 = d0Var.f208716b;
        if (i26 > i27) {
            int i29 = i27 + (i27 / 2) + i19;
            d0Var.f208721g = i29;
            d0Var.f208722h = Arrays.copyOf(d0Var.f208722h, i29 * i28);
        }
        for (int i36 = 0; i36 < i18 * i28; i36++) {
            d0Var.f208722h[(i28 * i16) + i36] = 0;
        }
        d0Var.f208731q += i18;
        d0Var.e();
        if (d0Var.f208732r > i17) {
            d0Var.f208732r = i17;
        }
        d0Var.f208731q = 0;
        d0Var.f208734t = 0;
        d0Var.f208733s = 0;
        this.f208749l = true;
    }

    @Override // d8.f
    public ByteBuffer f() {
        ByteBuffer byteBuffer = this.f208746i;
        this.f208746i = f.f208750a;
        return byteBuffer;
    }

    @Override // d8.f
    public void flush() {
        d0 d0Var = new d0(this.f208740c, this.f208739b);
        this.f208741d = d0Var;
        d0Var.f208729o = this.f208742e;
        d0Var.f208730p = this.f208743f;
        this.f208746i = f.f208750a;
        this.f208747j = 0L;
        this.f208748k = 0L;
        this.f208749l = false;
    }

    @Override // d8.f
    public boolean g(int i16, int i17, int i18) throws e {
        if (i18 != 2) {
            throw new e(i16, i17, i18);
        }
        if (this.f208740c == i16 && this.f208739b == i17) {
            return false;
        }
        this.f208740c = i16;
        this.f208739b = i17;
        return true;
    }

    @Override // d8.f
    public boolean h() {
        d0 d0Var;
        return this.f208749l && ((d0Var = this.f208741d) == null || d0Var.f208732r == 0);
    }

    @Override // d8.f
    public void reset() {
        this.f208741d = null;
        ByteBuffer byteBuffer = f.f208750a;
        this.f208744g = byteBuffer;
        this.f208745h = byteBuffer.asShortBuffer();
        this.f208746i = byteBuffer;
        this.f208739b = -1;
        this.f208740c = -1;
        this.f208747j = 0L;
        this.f208748k = 0L;
        this.f208749l = false;
    }
}
