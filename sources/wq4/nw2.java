package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class nw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public lt6 f406084d;

    /* renamed from: e */
    public it6 f406085e;

    /* renamed from: f */
    public kt6 f406086f;

    /* renamed from: g */
    public boolean f406087g;

    /* renamed from: h */
    public boolean f406088h;

    /* renamed from: i */
    public String f406089i;

    /* renamed from: m */
    public String f406090m;

    /* renamed from: n */
    public int f406091n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nw2)) {
            return false;
        }
        nw2 nw2Var = (nw2) fVar;
        return oy0.f.a(this.f406084d, nw2Var.f406084d) && oy0.f.a(this.f406085e, nw2Var.f406085e) && oy0.f.a(this.f406086f, nw2Var.f406086f) && oy0.f.a(Boolean.valueOf(this.f406087g), Boolean.valueOf(nw2Var.f406087g)) && oy0.f.a(Boolean.valueOf(this.f406088h), Boolean.valueOf(nw2Var.f406088h)) && oy0.f.a(this.f406089i, nw2Var.f406089i) && oy0.f.a(this.f406090m, nw2Var.f406090m) && oy0.f.a(Integer.valueOf(this.f406091n), Integer.valueOf(nw2Var.f406091n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            lt6 lt6Var = this.f406084d;
            if (lt6Var != null) {
                aVar.i(1, lt6Var.computeSize());
                this.f406084d.writeFields(aVar);
            }
            it6 it6Var = this.f406085e;
            if (it6Var != null) {
                aVar.i(2, it6Var.computeSize());
                this.f406085e.writeFields(aVar);
            }
            kt6 kt6Var = this.f406086f;
            if (kt6Var != null) {
                aVar.i(3, kt6Var.computeSize());
                this.f406086f.writeFields(aVar);
            }
            aVar.a(4, this.f406087g);
            aVar.a(5, this.f406088h);
            String str = this.f406089i;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f406090m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(99, this.f406091n);
            return 0;
        }
        if (i16 == 1) {
            lt6 lt6Var2 = this.f406084d;
            int i17 = lt6Var2 != null ? 0 + gl5.a.i(1, lt6Var2.computeSize()) : 0;
            it6 it6Var2 = this.f406085e;
            if (it6Var2 != null) {
                i17 += gl5.a.i(2, it6Var2.computeSize());
            }
            kt6 kt6Var2 = this.f406086f;
            if (kt6Var2 != null) {
                i17 += gl5.a.i(3, kt6Var2.computeSize());
            }
            int iA = i17 + gl5.a.a(4, this.f406087g) + gl5.a.a(5, this.f406088h);
            String str3 = this.f406089i;
            if (str3 != null) {
                iA += gl5.a.j(6, str3);
            }
            String str4 = this.f406090m;
            if (str4 != null) {
                iA += gl5.a.j(7, str4);
            }
            return iA + gl5.a.e(99, this.f406091n);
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
        nw2 nw2Var = (nw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 99) {
            nw2Var.f406091n = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    lt6 lt6Var3 = new lt6();
                    if (bArr != null && bArr.length > 0) {
                        lt6Var3.parseFrom(bArr);
                    }
                    nw2Var.f406084d = lt6Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    it6 it6Var3 = new it6();
                    if (bArr2 != null && bArr2.length > 0) {
                        it6Var3.parseFrom(bArr2);
                    }
                    nw2Var.f406085e = it6Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    kt6 kt6Var3 = new kt6();
                    if (bArr3 != null && bArr3.length > 0) {
                        kt6Var3.parseFrom(bArr3);
                    }
                    nw2Var.f406086f = kt6Var3;
                }
                return 0;
            case 4:
                nw2Var.f406087g = aVar3.c(iIntValue);
                return 0;
            case 5:
                nw2Var.f406088h = aVar3.c(iIntValue);
                return 0;
            case 6:
                nw2Var.f406089i = aVar3.k(iIntValue);
                return 0;
            case 7:
                nw2Var.f406090m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
