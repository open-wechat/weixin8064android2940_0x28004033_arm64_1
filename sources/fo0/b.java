package fo0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public abstract class b implements f {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f232263d;

    /* renamed from: a, reason: collision with root package name */
    public e f232260a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f232261b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f232262c = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f232264e = 0;

    public void a(byte[] bArr, int i16, boolean z16) {
        if (this.f232260a == null) {
            m2.e("MicroMsg.Record.AudioEncoder", "mEncodeListener is null, return", null);
            return;
        }
        int i17 = this.f232262c;
        if (i17 == 0) {
            m2.e("MicroMsg.Record.AudioEncoder", "no frameSize, return", null);
            return;
        }
        if (i16 > i17) {
            m2.s("MicroMsg.Record.AudioEncoder", "buffSize:%d frameSize:%d, buffSize > frameSize ", Integer.valueOf(i16), Integer.valueOf(this.f232262c));
        }
        this.f232260a.b(bArr, i16, z16);
        int i18 = this.f232264e;
        int i19 = i18 + i16;
        if (i19 >= this.f232262c && bArr != null) {
            if (i19 > this.f232263d.length) {
                m2.j("MicroMsg.Record.AudioEncoder", "expand the end codeBuffer:%d", Integer.valueOf(i19));
                byte[] bArr2 = this.f232263d;
                byte[] bArr3 = new byte[i19];
                this.f232263d = bArr3;
                System.arraycopy(bArr2, 0, bArr3, 0, this.f232264e);
            }
            System.arraycopy(bArr, 0, this.f232263d, this.f232264e, i16);
            this.f232260a.a(this.f232263d, i19, false);
            this.f232264e = 0;
        } else if (bArr != null) {
            System.arraycopy(bArr, 0, this.f232263d, i18, i16);
            this.f232264e = i19;
        }
        if (z16) {
            m2.j("MicroMsg.Record.AudioEncoder", "isEnd is true, flush the buffer, bufferedSize:%d", Integer.valueOf(this.f232264e));
            this.f232260a.a(this.f232263d, this.f232264e, z16);
            this.f232264e = 0;
        }
    }
}
