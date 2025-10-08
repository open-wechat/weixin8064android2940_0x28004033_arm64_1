package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class wa6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f413244d;

    /* renamed from: e */
    public int f413245e;

    /* renamed from: f */
    public long f413246f;

    /* renamed from: g */
    public long f413247g;

    /* renamed from: h */
    public long f413248h;

    /* renamed from: i */
    public long f413249i;

    /* renamed from: m */
    public long f413250m;

    /* renamed from: n */
    public int f413251n;

    /* renamed from: o */
    public int f413252o;

    /* renamed from: p */
    public float f413253p;

    /* renamed from: q */
    public float f413254q;

    /* renamed from: r */
    public y60 f413255r;

    /* renamed from: s */
    public int f413256s;

    /* renamed from: t */
    public lc6 f413257t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wa6)) {
            return false;
        }
        wa6 wa6Var = (wa6) fVar;
        return oy0.f.a(this.f413244d, wa6Var.f413244d) && oy0.f.a(Integer.valueOf(this.f413245e), Integer.valueOf(wa6Var.f413245e)) && oy0.f.a(Long.valueOf(this.f413246f), Long.valueOf(wa6Var.f413246f)) && oy0.f.a(Long.valueOf(this.f413247g), Long.valueOf(wa6Var.f413247g)) && oy0.f.a(Long.valueOf(this.f413248h), Long.valueOf(wa6Var.f413248h)) && oy0.f.a(Long.valueOf(this.f413249i), Long.valueOf(wa6Var.f413249i)) && oy0.f.a(Long.valueOf(this.f413250m), Long.valueOf(wa6Var.f413250m)) && oy0.f.a(Integer.valueOf(this.f413251n), Integer.valueOf(wa6Var.f413251n)) && oy0.f.a(Integer.valueOf(this.f413252o), Integer.valueOf(wa6Var.f413252o)) && oy0.f.a(Float.valueOf(this.f413253p), Float.valueOf(wa6Var.f413253p)) && oy0.f.a(Float.valueOf(this.f413254q), Float.valueOf(wa6Var.f413254q)) && oy0.f.a(this.f413255r, wa6Var.f413255r) && oy0.f.a(Integer.valueOf(this.f413256s), Integer.valueOf(wa6Var.f413256s)) && oy0.f.a(this.f413257t, wa6Var.f413257t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413244d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413245e);
            aVar.h(3, this.f413246f);
            aVar.h(4, this.f413247g);
            aVar.h(5, this.f413248h);
            aVar.h(6, this.f413249i);
            aVar.h(7, this.f413250m);
            aVar.e(8, this.f413251n);
            aVar.e(9, this.f413252o);
            aVar.d(10, this.f413253p);
            aVar.d(11, this.f413254q);
            y60 y60Var = this.f413255r;
            if (y60Var != null) {
                aVar.i(12, y60Var.computeSize());
                this.f413255r.writeFields(aVar);
            }
            aVar.e(13, this.f413256s);
            lc6 lc6Var = this.f413257t;
            if (lc6Var != null) {
                aVar.i(14, lc6Var.computeSize());
                this.f413257t.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f413244d;
            int iJ = (str2 != null ? gl5.a.j(1, str2) + 0 : 0) + gl5.a.e(2, this.f413245e) + gl5.a.h(3, this.f413246f) + gl5.a.h(4, this.f413247g) + gl5.a.h(5, this.f413248h) + gl5.a.h(6, this.f413249i) + gl5.a.h(7, this.f413250m) + gl5.a.e(8, this.f413251n) + gl5.a.e(9, this.f413252o) + gl5.a.d(10, this.f413253p) + gl5.a.d(11, this.f413254q);
            y60 y60Var2 = this.f413255r;
            if (y60Var2 != null) {
                iJ += gl5.a.i(12, y60Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(13, this.f413256s);
            lc6 lc6Var2 = this.f413257t;
            return lc6Var2 != null ? iE + gl5.a.i(14, lc6Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        wa6 wa6Var = (wa6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wa6Var.f413244d = aVar3.k(iIntValue);
                return 0;
            case 2:
                wa6Var.f413245e = aVar3.g(iIntValue);
                return 0;
            case 3:
                wa6Var.f413246f = aVar3.i(iIntValue);
                return 0;
            case 4:
                wa6Var.f413247g = aVar3.i(iIntValue);
                return 0;
            case 5:
                wa6Var.f413248h = aVar3.i(iIntValue);
                return 0;
            case 6:
                wa6Var.f413249i = aVar3.i(iIntValue);
                return 0;
            case 7:
                wa6Var.f413250m = aVar3.i(iIntValue);
                return 0;
            case 8:
                wa6Var.f413251n = aVar3.g(iIntValue);
                return 0;
            case 9:
                wa6Var.f413252o = aVar3.g(iIntValue);
                return 0;
            case 10:
                wa6Var.f413253p = aVar3.f(iIntValue);
                return 0;
            case 11:
                wa6Var.f413254q = aVar3.f(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    y60 y60Var3 = new y60();
                    if (bArr != null && bArr.length > 0) {
                        y60Var3.parseFrom(bArr);
                    }
                    wa6Var.f413255r = y60Var3;
                }
                return 0;
            case 13:
                wa6Var.f413256s = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    lc6 lc6Var3 = new lc6();
                    if (bArr2 != null && bArr2.length > 0) {
                        lc6Var3.parseFrom(bArr2);
                    }
                    wa6Var.f413257t = lc6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
