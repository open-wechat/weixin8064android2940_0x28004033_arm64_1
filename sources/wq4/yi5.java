package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class yi5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f415253d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f415254e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f415255f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f415256g;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f415257h;

    /* renamed from: i */
    public zi5 f415258i;

    /* renamed from: m */
    public int f415259m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yi5)) {
            return false;
        }
        yi5 yi5Var = (yi5) fVar;
        return oy0.f.a(Integer.valueOf(this.f415253d), Integer.valueOf(yi5Var.f415253d)) && oy0.f.a(this.f415254e, yi5Var.f415254e) && oy0.f.a(this.f415255f, yi5Var.f415255f) && oy0.f.a(this.f415256g, yi5Var.f415256g) && oy0.f.a(this.f415257h, yi5Var.f415257h) && oy0.f.a(this.f415258i, yi5Var.f415258i) && oy0.f.a(Integer.valueOf(this.f415259m), Integer.valueOf(yi5Var.f415259m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415253d);
            com.tencent.mm.protobuf.g gVar = this.f415254e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f415255f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f415256g;
            if (gVar3 != null) {
                aVar.b(4, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f415257h;
            if (gVar4 != null) {
                aVar.b(5, gVar4);
            }
            zi5 zi5Var = this.f415258i;
            if (zi5Var != null) {
                aVar.i(6, zi5Var.computeSize());
                this.f415258i.writeFields(aVar);
            }
            aVar.e(7, this.f415259m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415253d) + 0;
            com.tencent.mm.protobuf.g gVar5 = this.f415254e;
            if (gVar5 != null) {
                iE += gl5.a.b(2, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f415255f;
            if (gVar6 != null) {
                iE += gl5.a.b(3, gVar6);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f415256g;
            if (gVar7 != null) {
                iE += gl5.a.b(4, gVar7);
            }
            com.tencent.mm.protobuf.g gVar8 = this.f415257h;
            if (gVar8 != null) {
                iE += gl5.a.b(5, gVar8);
            }
            zi5 zi5Var2 = this.f415258i;
            if (zi5Var2 != null) {
                iE += gl5.a.i(6, zi5Var2.computeSize());
            }
            return iE + gl5.a.e(7, this.f415259m);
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
        yi5 yi5Var = (yi5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yi5Var.f415253d = aVar3.g(iIntValue);
                return 0;
            case 2:
                yi5Var.f415254e = aVar3.d(iIntValue);
                return 0;
            case 3:
                yi5Var.f415255f = aVar3.d(iIntValue);
                return 0;
            case 4:
                yi5Var.f415256g = aVar3.d(iIntValue);
                return 0;
            case 5:
                yi5Var.f415257h = aVar3.d(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    zi5 zi5Var3 = new zi5();
                    if (bArr != null && bArr.length > 0) {
                        zi5Var3.parseFrom(bArr);
                    }
                    yi5Var.f415258i = zi5Var3;
                }
                return 0;
            case 7:
                yi5Var.f415259m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
