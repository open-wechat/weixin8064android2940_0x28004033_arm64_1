package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ao4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394940d;

    /* renamed from: e, reason: collision with root package name */
    public int f394941e;

    /* renamed from: f, reason: collision with root package name */
    public bo4 f394942f;

    /* renamed from: g, reason: collision with root package name */
    public int f394943g;

    /* renamed from: h, reason: collision with root package name */
    public co4 f394944h;

    /* renamed from: i, reason: collision with root package name */
    public int f394945i;

    /* renamed from: m, reason: collision with root package name */
    public int f394946m;

    /* renamed from: n, reason: collision with root package name */
    public int f394947n;

    /* renamed from: o, reason: collision with root package name */
    public String f394948o;

    /* renamed from: p, reason: collision with root package name */
    public int f394949p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ao4)) {
            return false;
        }
        ao4 ao4Var = (ao4) fVar;
        return oy0.f.a(this.f394940d, ao4Var.f394940d) && oy0.f.a(Integer.valueOf(this.f394941e), Integer.valueOf(ao4Var.f394941e)) && oy0.f.a(this.f394942f, ao4Var.f394942f) && oy0.f.a(Integer.valueOf(this.f394943g), Integer.valueOf(ao4Var.f394943g)) && oy0.f.a(this.f394944h, ao4Var.f394944h) && oy0.f.a(Integer.valueOf(this.f394945i), Integer.valueOf(ao4Var.f394945i)) && oy0.f.a(Integer.valueOf(this.f394946m), Integer.valueOf(ao4Var.f394946m)) && oy0.f.a(Integer.valueOf(this.f394947n), Integer.valueOf(ao4Var.f394947n)) && oy0.f.a(this.f394948o, ao4Var.f394948o) && oy0.f.a(Integer.valueOf(this.f394949p), Integer.valueOf(ao4Var.f394949p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394940d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f394941e);
            bo4 bo4Var = this.f394942f;
            if (bo4Var != null) {
                aVar.i(3, bo4Var.computeSize());
                this.f394942f.writeFields(aVar);
            }
            aVar.e(4, this.f394943g);
            co4 co4Var = this.f394944h;
            if (co4Var != null) {
                aVar.i(5, co4Var.computeSize());
                this.f394944h.writeFields(aVar);
            }
            aVar.e(7, this.f394945i);
            aVar.e(8, this.f394946m);
            aVar.e(9, this.f394947n);
            String str2 = this.f394948o;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            aVar.e(11, this.f394949p);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f394940d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f394941e);
            bo4 bo4Var2 = this.f394942f;
            if (bo4Var2 != null) {
                iJ += gl5.a.i(3, bo4Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(4, this.f394943g);
            co4 co4Var2 = this.f394944h;
            if (co4Var2 != null) {
                iE += gl5.a.i(5, co4Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(7, this.f394945i) + gl5.a.e(8, this.f394946m) + gl5.a.e(9, this.f394947n);
            String str4 = this.f394948o;
            if (str4 != null) {
                iE2 += gl5.a.j(10, str4);
            }
            return iE2 + gl5.a.e(11, this.f394949p);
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
        ao4 ao4Var = (ao4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ao4Var.f394940d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ao4Var.f394941e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    bo4 bo4Var3 = new bo4();
                    if (bArr != null && bArr.length > 0) {
                        bo4Var3.parseFrom(bArr);
                    }
                    ao4Var.f394942f = bo4Var3;
                }
                return 0;
            case 4:
                ao4Var.f394943g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    co4 co4Var3 = new co4();
                    if (bArr2 != null && bArr2.length > 0) {
                        co4Var3.parseFrom(bArr2);
                    }
                    ao4Var.f394944h = co4Var3;
                }
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                ao4Var.f394945i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ao4Var.f394946m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ao4Var.f394947n = aVar3.g(iIntValue);
                return 0;
            case 10:
                ao4Var.f394948o = aVar3.k(iIntValue);
                return 0;
            case 11:
                ao4Var.f394949p = aVar3.g(iIntValue);
                return 0;
        }
    }
}
