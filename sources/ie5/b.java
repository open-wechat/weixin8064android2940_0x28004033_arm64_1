package ie5;

import he5.b0;
import he5.c;
import he5.d;
import he5.d0;
import he5.e0;
import he5.f;
import he5.f0;
import he5.g;
import he5.g0;
import he5.h;
import he5.h0;
import he5.i;
import he5.i0;
import he5.j;
import he5.j0;
import he5.k;
import he5.k0;
import he5.l0;
import he5.m;
import he5.p0;
import he5.z;
import java.io.ByteArrayOutputStream;
import java.io.UTFDataFormatException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class b implements je5.a, je5.b {

    /* renamed from: c */
    public static final short[] f269616c = new short[0];

    /* renamed from: d */
    public static final k[] f269617d = new k[0];

    /* renamed from: e */
    public static final j[] f269618e = new j[0];

    /* renamed from: a */
    public ByteBuffer f269619a;

    /* renamed from: b */
    public int f269620b;

    public b(ByteBuffer byteBuffer) {
        this.f269619a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        this.f269620b = byteBuffer.limit();
    }

    public final void a(int i16) {
        this.f269619a.position();
        this.f269619a.limit();
    }

    public he5.a b() {
        int iPosition = this.f269619a.position();
        byte b16 = readByte();
        int iPosition2 = this.f269619a.position();
        new d0(this, 29).f();
        byte[] bArr = new byte[this.f269619a.position() - iPosition2];
        this.f269619a.position(iPosition2);
        this.f269619a.get(bArr);
        return new he5.a(iPosition, b16, new b0(iPosition2, bArr));
    }

    public he5.b c() {
        int iPosition = this.f269619a.position();
        int iM = m();
        int[] iArr = new int[iM];
        for (int i16 = 0; i16 < iM; i16++) {
            iArr[i16] = m();
        }
        return new he5.b(iPosition, iArr);
    }

    public c d() {
        int iPosition = this.f269619a.position();
        int iM = m();
        int[] iArr = new int[iM];
        for (int i16 = 0; i16 < iM; i16++) {
            iArr[i16] = m();
        }
        return new c(iPosition, iArr);
    }

    @Override // je5.b
    public void e(int i16) {
        a(1);
        this.f269619a.put((byte) i16);
        if (this.f269619a.position() > this.f269620b) {
            this.f269620b = this.f269619a.position();
        }
    }

    public d f() {
        int iPosition = this.f269619a.position();
        int iM = m();
        int iM2 = m();
        int iM3 = m();
        int iM4 = m();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iM2, 2);
        for (int i16 = 0; i16 < iM2; i16++) {
            iArr[i16][0] = m();
            iArr[i16][1] = m();
        }
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iM3, 2);
        for (int i17 = 0; i17 < iM3; i17++) {
            iArr2[i17][0] = m();
            iArr2[i17][1] = m();
        }
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iM4, 2);
        for (int i18 = 0; i18 < iM4; i18++) {
            iArr3[i18][0] = m();
            iArr3[i18][1] = m();
        }
        return new d(iPosition, iM, iArr, iArr2, iArr3);
    }

    public h g() {
        int iPosition = this.f269619a.position();
        int iB = f0.b(this);
        int iB2 = f0.b(this);
        int iB3 = f0.b(this);
        int iB4 = f0.b(this);
        f[] fVarArr = new f[iB];
        int iB5 = 0;
        for (int i16 = 0; i16 < iB; i16++) {
            iB5 += f0.b(this);
            fVarArr[i16] = new f(iB5, f0.b(this));
        }
        f[] fVarArr2 = new f[iB2];
        int iB6 = 0;
        for (int i17 = 0; i17 < iB2; i17++) {
            iB6 += f0.b(this);
            fVarArr2[i17] = new f(iB6, f0.b(this));
        }
        return new h(iPosition, fVarArr, fVarArr2, p(iB3), p(iB4));
    }

    public i h() {
        return new i(this.f269619a.position(), m(), m(), m(), m(), m(), m(), m(), m());
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c7, code lost:
    
        r2[r8] = new he5.k(r9, r10, r14);
        r8 = r8 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public he5.l i() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ie5.b.i():he5.l");
    }

    public m j() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        a aVar;
        int iPosition = this.f269619a.position();
        int iB = f0.b(this);
        int iB2 = f0.b(this);
        int[] iArr = new int[iB2];
        for (int i16 = 0; i16 < iB2; i16++) {
            iArr[i16] = f0.b(this) - 1;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(64);
            try {
                aVar = new a(this, byteArrayOutputStream);
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream = null;
        }
        while (true) {
            byte b16 = readByte();
            byteArrayOutputStream.write(b16);
            if (b16 != 9) {
                switch (b16) {
                    case 0:
                        m mVar = new m(iPosition, iB, iArr, byteArrayOutputStream.toByteArray());
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused) {
                        }
                        return mVar;
                    case 1:
                        f0.d(aVar, f0.b(this));
                        continue;
                    case 2:
                        f0.c(aVar, f0.a(this));
                        continue;
                    case 3:
                    case 4:
                        f0.d(aVar, f0.b(this));
                        f0.d(aVar, (f0.b(this) - 1) + 1);
                        f0.d(aVar, (f0.b(this) - 1) + 1);
                        if (b16 == 4) {
                            f0.d(aVar, (f0.b(this) - 1) + 1);
                            break;
                        } else {
                            continue;
                        }
                    case 5:
                    case 6:
                        f0.d(aVar, f0.b(this));
                        continue;
                    default:
                        continue;
                }
                th = th6;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
            f0.d(aVar, (f0.b(this) - 1) + 1);
        }
    }

    public b0 k() {
        int iPosition = this.f269619a.position();
        new d0(this, 28).f();
        byte[] bArr = new byte[this.f269619a.position() - iPosition];
        this.f269619a.position(iPosition);
        this.f269619a.get(bArr);
        return new b0(iPosition, bArr);
    }

    public e0 l() {
        return new e0(this.f269619a.position(), t(), t(), m());
    }

    public int m() {
        return this.f269619a.getInt();
    }

    public h0 n() {
        int iPosition = this.f269619a.position();
        int iT = t();
        for (g0 g0Var : g0.values()) {
            if (g0Var.f260969d == iT) {
                return new h0(iPosition, g0Var, t(), t(), t());
            }
        }
        throw new IllegalArgumentException(String.valueOf(iT));
    }

    public i0 o() {
        return new i0(this.f269619a.position(), t(), t(), m());
    }

    public final g[] p(int i16) {
        g[] gVarArr = new g[i16];
        int iB = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            iB += f0.b(this);
            gVarArr[i17] = new g(iB, f0.b(this), f0.b(this));
        }
        return gVarArr;
    }

    public k0 q() {
        return new k0(this.f269619a.position(), m(), m(), m());
    }

    public l0 r() {
        int iPosition = this.f269619a.position();
        try {
            int iB = f0.b(this);
            String strA = j0.a(this, new char[iB]);
            if (strA.length() == iB) {
                return new l0(iPosition, strA);
            }
            throw new z("Declared length " + iB + " doesn't match decoded length of " + strA.length());
        } catch (UTFDataFormatException e16) {
            throw new z(e16);
        }
    }

    @Override // je5.a
    public byte readByte() {
        return this.f269619a.get();
    }

    public p0 s() {
        short[] sArr;
        int iPosition = this.f269619a.position();
        int iM = m();
        if (iM == 0) {
            sArr = f269616c;
        } else {
            short[] sArr2 = new short[iM];
            for (int i16 = 0; i16 < iM; i16++) {
                sArr2[i16] = this.f269619a.getShort();
            }
            sArr = sArr2;
        }
        return new p0(iPosition, sArr);
    }

    public int t() {
        return this.f269619a.getShort() & 65535;
    }

    public void u(int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException();
        }
        ByteBuffer byteBuffer = this.f269619a;
        byteBuffer.position(byteBuffer.position() + i16);
    }

    public void v(byte[] bArr) {
        a(bArr.length * 1);
        this.f269619a.put(bArr);
        if (this.f269619a.position() > this.f269620b) {
            this.f269620b = this.f269619a.position();
        }
    }

    public void w(int i16) {
        a(4);
        this.f269619a.putInt(i16);
        if (this.f269619a.position() > this.f269620b) {
            this.f269620b = this.f269619a.position();
        }
    }

    public final void x(g[] gVarArr) {
        int length = gVarArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            g gVar = gVarArr[i16];
            f0.d(this, gVar.f260965d - i17);
            f0.d(this, gVar.f260966e);
            f0.d(this, gVar.f260967f);
            i16++;
            i17 = gVar.f260965d;
        }
    }

    public void y(short s16) {
        a(2);
        this.f269619a.putShort(s16);
        if (this.f269619a.position() > this.f269620b) {
            this.f269620b = this.f269619a.position();
        }
    }

    public void z(int i16) {
        short s16 = (short) i16;
        if (i16 == (65535 & s16)) {
            y(s16);
        } else {
            throw new IllegalArgumentException("Expected an unsigned short: " + i16);
        }
    }
}
