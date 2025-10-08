package pe5;

import he5.f0;
import he5.l0;
import he5.n0;
import he5.o0;
import he5.u;
import he5.y;
import java.io.UTFDataFormatException;

/* loaded from: classes15.dex */
public class p extends j {

    /* renamed from: d */
    public final n0 f326814d;

    /* renamed from: e */
    public final n0 f326815e;

    /* renamed from: f */
    public final u f326816f;

    /* renamed from: g */
    public final u f326817g;

    public p(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326814d = null;
        this.f326815e = null;
        this.f326816f = null;
        this.f326817g = null;
        if (yVar2 != null) {
            o0 o0Var = yVar2.f261055a;
            n0 n0Var = o0Var.f261032p;
            this.f326814d = n0Var;
            n0 n0Var2 = o0Var.f261018b;
            this.f326815e = n0Var2;
            this.f326816f = yVar2.d(n0Var);
            this.f326817g = yVar2.d(n0Var2);
        }
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261032p;
    }

    @Override // pe5.j
    public void d(re5.i iVar, int i16, int i17) {
        if (i16 < 0) {
            iVar.getClass();
        } else {
            iVar.f344697q.b(i16, true);
        }
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.r();
    }

    @Override // pe5.j
    public void h(re5.i iVar, int i16, int i17, int i18, int i19) {
        if (i16 != i18) {
            iVar.f344681a.g(i16, i18);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        int i16;
        l0 l0Var = (l0) comparable;
        u uVar = this.f326816f;
        uVar.A(uVar.f261050f.f261055a.f261032p, true);
        int iPosition = uVar.f269619a.position();
        try {
            f0.d(uVar, l0Var.f261006e.length());
            String str = l0Var.f261006e;
            int length = str.length();
            long j16 = 0;
            for (int i17 = 0; i17 < length; i17++) {
                char cCharAt = str.charAt(i17);
                j16 += (cCharAt == 0 || cCharAt > '\u007f') ? cCharAt <= '\u07ff' ? 2L : 3L : 1L;
            }
            byte[] bArr = new byte[(int) j16];
            int length2 = str.length();
            int i18 = 0;
            for (int i19 = 0; i19 < length2; i19++) {
                char cCharAt2 = str.charAt(i19);
                if (cCharAt2 != 0 && cCharAt2 <= '\u007f') {
                    i16 = i18 + 1;
                    bArr[i18] = (byte) cCharAt2;
                } else if (cCharAt2 <= '\u07ff') {
                    int i26 = i18 + 1;
                    bArr[i18] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                    i18 = i26 + 1;
                    bArr[i26] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    int i27 = i18 + 1;
                    bArr[i18] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                    int i28 = i27 + 1;
                    bArr[i27] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    i16 = i28 + 1;
                    bArr[i28] = (byte) ((cCharAt2 & '?') | 128);
                }
                i18 = i16;
            }
            uVar.v(bArr);
            uVar.e(0);
            this.f326817g.w(iPosition);
            this.f326814d.f261013f++;
            this.f326815e.f261013f++;
            return iPosition;
        } catch (UTFDataFormatException e16) {
            throw new AssertionError(e16);
        }
    }
}
