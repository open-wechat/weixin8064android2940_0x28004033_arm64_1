package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jj3 extends df5 {

    /* renamed from: d */
    public int f402433d;

    /* renamed from: e */
    public int f402434e;

    /* renamed from: f */
    public int f402435f;

    /* renamed from: g */
    public int f402436g;

    /* renamed from: h */
    public int f402437h;

    /* renamed from: i */
    public String f402438i;

    /* renamed from: m */
    public j24 f402439m;

    /* renamed from: n */
    public ii4 f402440n;

    /* renamed from: o */
    public String f402441o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jj3)) {
            return false;
        }
        jj3 jj3Var = (jj3) fVar;
        return oy0.f.a(this.BaseRequest, jj3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f402433d), Integer.valueOf(jj3Var.f402433d)) && oy0.f.a(Integer.valueOf(this.f402434e), Integer.valueOf(jj3Var.f402434e)) && oy0.f.a(Integer.valueOf(this.f402435f), Integer.valueOf(jj3Var.f402435f)) && oy0.f.a(Integer.valueOf(this.f402436g), Integer.valueOf(jj3Var.f402436g)) && oy0.f.a(Integer.valueOf(this.f402437h), Integer.valueOf(jj3Var.f402437h)) && oy0.f.a(this.f402438i, jj3Var.f402438i) && oy0.f.a(this.f402439m, jj3Var.f402439m) && oy0.f.a(this.f402440n, jj3Var.f402440n) && oy0.f.a(this.f402441o, jj3Var.f402441o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f402433d);
            aVar.e(3, this.f402434e);
            aVar.e(4, this.f402435f);
            aVar.e(5, this.f402436g);
            aVar.e(6, this.f402437h);
            String str = this.f402438i;
            if (str != null) {
                aVar.j(10, str);
            }
            j24 j24Var = this.f402439m;
            if (j24Var != null) {
                aVar.i(11, j24Var.computeSize());
                this.f402439m.writeFields(aVar);
            }
            ii4 ii4Var = this.f402440n;
            if (ii4Var != null) {
                aVar.i(12, ii4Var.computeSize());
                this.f402440n.writeFields(aVar);
            }
            String str2 = this.f402441o;
            if (str2 != null) {
                aVar.j(13, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402433d) + gl5.a.e(3, this.f402434e) + gl5.a.e(4, this.f402435f) + gl5.a.e(5, this.f402436g) + gl5.a.e(6, this.f402437h);
            String str3 = this.f402438i;
            if (str3 != null) {
                i17 += gl5.a.j(10, str3);
            }
            j24 j24Var2 = this.f402439m;
            if (j24Var2 != null) {
                i17 += gl5.a.i(11, j24Var2.computeSize());
            }
            ii4 ii4Var2 = this.f402440n;
            if (ii4Var2 != null) {
                i17 += gl5.a.i(12, ii4Var2.computeSize());
            }
            String str4 = this.f402441o;
            return str4 != null ? i17 + gl5.a.j(13, str4) : i17;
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
        jj3 jj3Var = (jj3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    jj3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                jj3Var.f402433d = aVar3.g(iIntValue);
                return 0;
            case 3:
                jj3Var.f402434e = aVar3.g(iIntValue);
                return 0;
            case 4:
                jj3Var.f402435f = aVar3.g(iIntValue);
                return 0;
            case 5:
                jj3Var.f402436g = aVar3.g(iIntValue);
                return 0;
            case 6:
                jj3Var.f402437h = aVar3.g(iIntValue);
                return 0;
            case 7:
            case 8:
            case 9:
            default:
                return -1;
            case 10:
                jj3Var.f402438i = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    j24 j24Var3 = new j24();
                    if (bArr2 != null && bArr2.length > 0) {
                        j24Var3.parseFrom(bArr2);
                    }
                    jj3Var.f402439m = j24Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ii4 ii4Var3 = new ii4();
                    if (bArr3 != null && bArr3.length > 0) {
                        ii4Var3.parseFrom(bArr3);
                    }
                    jj3Var.f402440n = ii4Var3;
                }
                return 0;
            case 13:
                jj3Var.f402441o = aVar3.k(iIntValue);
                return 0;
        }
    }
}
