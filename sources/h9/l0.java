package h9;

import android.net.Uri;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class l0 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final k f259982a;

    /* renamed from: b, reason: collision with root package name */
    public final i f259983b;

    public l0(k kVar, i iVar) {
        kVar.getClass();
        this.f259982a = kVar;
        iVar.getClass();
        this.f259983b = iVar;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        int iA = this.f259982a.a(bArr, i16, i17);
        if (iA > 0) {
            i9.e eVar = (i9.e) this.f259983b;
            if (eVar.f268404d != null) {
                int i18 = 0;
                while (i18 < iA) {
                    try {
                        long j16 = eVar.f268408h;
                        long j17 = eVar.f268402b;
                        if (j16 == j17) {
                            eVar.a();
                            eVar.b();
                        }
                        int iMin = (int) Math.min(iA - i18, j17 - eVar.f268408h);
                        eVar.f268406f.write(bArr, i16 + i18, iMin);
                        i18 += iMin;
                        long j18 = iMin;
                        eVar.f268408h += j18;
                        eVar.f268409i += j18;
                    } catch (IOException e16) {
                        throw new i9.d(e16);
                    }
                }
            }
        }
        return iA;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    @Override // h9.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long b(h9.n r18) throws i9.d {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            h9.k r2 = r1.f259982a
            long r13 = r2.b(r0)
            long r2 = r0.f259994e
            r15 = -1
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r2 != 0) goto L28
            int r2 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r2 == 0) goto L28
            h9.n r2 = new h9.n
            android.net.Uri r4 = r0.f259990a
            long r5 = r0.f259992c
            long r7 = r0.f259993d
            java.lang.String r11 = r0.f259995f
            int r12 = r0.f259996g
            r3 = r2
            r9 = r13
            r3.<init>(r4, r5, r7, r9, r11, r12)
            r0 = r2
        L28:
            h9.i r2 = r1.f259983b
            i9.e r2 = (i9.e) r2
            r2.getClass()
            long r3 = r0.f259994e
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 != 0) goto L44
            int r3 = r0.f259996g
            r4 = 2
            r3 = r3 & r4
            if (r3 != r4) goto L3d
            r3 = 1
            goto L3e
        L3d:
            r3 = 0
        L3e:
            if (r3 != 0) goto L44
            r0 = 0
            r2.f268404d = r0
            goto L4d
        L44:
            r2.f268404d = r0
            r3 = 0
            r2.f268409i = r3
            r2.b()     // Catch: java.io.IOException -> L4e
        L4d:
            return r13
        L4e:
            r0 = move-exception
            r2 = r0
            i9.d r0 = new i9.d
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h9.l0.b(h9.n):long");
    }

    @Override // h9.k
    public void close() throws i9.d {
        i iVar = this.f259983b;
        try {
            this.f259982a.close();
            i9.e eVar = (i9.e) iVar;
            if (eVar.f268404d == null) {
                return;
            }
            try {
                eVar.a();
            } catch (IOException e16) {
                throw new i9.d(e16);
            }
        } catch (Throwable th6) {
            i9.e eVar2 = (i9.e) iVar;
            if (eVar2.f268404d != null) {
                try {
                    eVar2.a();
                } catch (IOException e17) {
                    throw new i9.d(e17);
                }
            }
            throw th6;
        }
    }

    @Override // h9.k
    public Uri getUri() {
        return this.f259982a.getUri();
    }
}
