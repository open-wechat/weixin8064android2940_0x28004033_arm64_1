package mv1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import yv1.h1;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final long f307290d;

    /* renamed from: e */
    public final int f307291e;

    /* renamed from: f */
    public final int f307292f;

    /* renamed from: g */
    public final int f307293g;

    /* renamed from: h */
    public final byte[] f307294h;

    public a(int i16, long j16, int i17, int i18, byte[] bArr) {
        this.f307290d = -1L;
        this.f307291e = -1;
        this.f307292f = -1;
        this.f307294h = null;
        this.f307290d = j16;
        this.f307291e = i17;
        this.f307292f = i18;
        this.f307294h = bArr;
        this.f307293g = i16;
    }

    public void a() {
        int i16;
        int i17;
        long j16 = this.f307290d;
        if (j16 == -1 || (i16 = this.f307291e) == -1 || (i17 = this.f307292f) == -1) {
            m2.e("MicroMsg.RequestProcessThread", "invalid arguments, do nothing", null);
            return;
        }
        switch (i17) {
            case 10001:
                h1.c().b(new aw1.e(this.f307293g, j16, i16, i17, this.f307294h));
                break;
            case 10002:
                s sVarA = s.a();
                long j17 = this.f307290d;
                int i18 = this.f307291e;
                int i19 = this.f307292f;
                byte[] bArr = this.f307294h;
                sVarA.getClass();
                sVarA.f307318e.obtainMessage(1, this.f307293g, 0, new g(j17, i18, i19, bArr)).sendToTarget();
                break;
            case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                h1.c().b(new aw1.f(this.f307293g, j16, i16, i17, this.f307294h));
                break;
            default:
                m2.e("MicroMsg.RequestProcessThread", "unknown cmdId = %d, do nothing", Integer.valueOf(i17));
                break;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
    }
}
