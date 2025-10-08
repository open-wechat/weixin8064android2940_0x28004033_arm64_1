package ub;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public class a extends j {

    /* renamed from: h, reason: collision with root package name */
    public final q f371695h;

    /* renamed from: i, reason: collision with root package name */
    public final int f371696i;

    /* renamed from: m, reason: collision with root package name */
    public final long f371697m;

    public a(long j16, o oVar, q qVar, int i16, long j17) {
        super(j16, oVar);
        this.f371695h = qVar;
        this.f371696i = i16;
        this.f371697m = j17;
    }

    @Override // ub.j
    public e i() {
        String str;
        q qVar = q.OBJECT;
        q qVar2 = this.f371695h;
        if (qVar2 == qVar) {
            return super.i();
        }
        m mVar = this.f371729f.f371721i;
        switch (qVar2.ordinal()) {
            case 1:
                str = "boolean[]";
                break;
            case 2:
                str = "char[]";
                break;
            case 3:
                str = "float[]";
                break;
            case 4:
                str = "double[]";
                break;
            case 5:
                str = "byte[]";
                break;
            case 6:
                str = "short[]";
                break;
            case 7:
                str = "int[]";
                break;
            case 8:
                str = "long[]";
                break;
            default:
                throw new IllegalArgumentException("OBJECT type is not a primitive type");
        }
        return mVar.c(str);
    }

    @Override // ub.j
    public final int j() {
        return this.f371696i * this.f371729f.f371721i.f371754e[this.f371695h.f371768d];
    }

    public final byte[] m(int i16, int i17) {
        ((vb.b) h()).f380739d = this.f371697m;
        q qVar = this.f371695h;
        int i18 = qVar.f371769e * i17;
        byte[] bArr = new byte[i18];
        vb.a aVarH = h();
        int i19 = i17 * qVar.f371769e;
        vb.b bVar = (vb.b) aVarH;
        bVar.f380739d += i16 * r0;
        int iA = bVar.a();
        ByteBuffer[] byteBufferArr = bVar.f380737b;
        byteBufferArr[iA].position(bVar.b());
        if (i18 <= byteBufferArr[iA].remaining()) {
            byteBufferArr[iA].get(bArr, 0, i18);
        } else {
            int iPosition = 1073741824 - byteBufferArr[iA].position();
            byteBufferArr[iA].get(bArr, 0, iPosition);
            int iMin = Math.min(i19 - iPosition, i18 - iPosition);
            int i26 = ((iMin + 1073741824) - 1) / 1073741824;
            for (int i27 = 0; i27 < i26; i27++) {
                int iMin2 = Math.min(iMin, 1073741824);
                int i28 = iA + 1 + i27;
                byteBufferArr[i28].position(0);
                byteBufferArr[i28].get(bArr, iPosition, iMin2);
                iPosition += iMin2;
                iMin -= iMin2;
            }
        }
        bVar.f380739d += Math.min(i18, i19);
        return bArr;
    }

    public Object[] n() {
        int i16 = this.f371696i;
        Object[] objArr = new Object[i16];
        ((vb.b) h()).f380739d = this.f371697m;
        for (int i17 = 0; i17 < i16; i17++) {
            objArr[i17] = l(this.f371695h);
        }
        return objArr;
    }

    public final String toString() {
        String strSubstring = i().f371702h;
        if (strSubstring.endsWith("[]")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
        }
        Integer numValueOf = Integer.valueOf(this.f371696i);
        long j16 = this.f371729f.f371721i.f371755f;
        long j17 = this.f371727d;
        return String.format("%s[%d]@%d (0x%x)", strSubstring, numValueOf, Long.valueOf(j16 & j17), Long.valueOf(this.f371729f.f371721i.f371755f & j17));
    }
}
