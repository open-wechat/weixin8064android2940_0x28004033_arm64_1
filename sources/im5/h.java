package im5;

import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes15.dex */
public class h extends d {

    /* renamed from: a */
    public final long f271106a;

    /* renamed from: b */
    public long f271107b;

    /* renamed from: c */
    public final /* synthetic */ i f271108c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, long j16, b bVar) {
        super(null);
        this.f271108c = iVar;
        this.f271106a = j16;
    }

    @Override // im5.d
    public int a() {
        long j16 = this.f271106a - this.f271107b;
        vm5.a aVar = this.f271108c.f271116f;
        return (int) Math.min(j16, (aVar.f384685g + (aVar.f384682d.available() * 8)) / 8);
    }

    @Override // im5.d
    public boolean b() {
        return this.f271107b < this.f271106a;
    }

    @Override // im5.d
    public int c(byte[] bArr, int i16, int i17) throws IOException {
        int i18;
        int i19 = 0;
        if (i17 == 0) {
            return 0;
        }
        int iMin = (int) Math.min(this.f271106a - this.f271107b, i17);
        while (i19 < iMin) {
            i iVar = this.f271108c;
            if (iVar.f271116f.f384685g > 0) {
                byte bF = (byte) iVar.f(8);
                iVar.f271118h.a(bF);
                bArr[i16 + i19] = bF;
                i18 = 1;
            } else {
                int i26 = i16 + i19;
                int i27 = iVar.f271117g.read(bArr, i26, iMin - i19);
                if (i27 == -1) {
                    throw new EOFException("Truncated Deflate64 Stream");
                }
                e eVar = iVar.f271118h;
                eVar.getClass();
                for (int i28 = i26; i28 < i26 + i27; i28++) {
                    eVar.a(bArr[i28]);
                }
                i18 = i27;
            }
            this.f271107b += i18;
            i19 += i18;
        }
        return iMin;
    }

    @Override // im5.d
    public j d() {
        return this.f271107b < this.f271106a ? j.STORED : j.INITIAL;
    }
}
