package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class kt6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403444d;

    /* renamed from: e, reason: collision with root package name */
    public String f403445e;

    /* renamed from: f, reason: collision with root package name */
    public zt6 f403446f;

    /* renamed from: g, reason: collision with root package name */
    public int f403447g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kt6)) {
            return false;
        }
        kt6 kt6Var = (kt6) fVar;
        return oy0.f.a(this.f403444d, kt6Var.f403444d) && oy0.f.a(this.f403445e, kt6Var.f403445e) && oy0.f.a(this.f403446f, kt6Var.f403446f) && oy0.f.a(Integer.valueOf(this.f403447g), Integer.valueOf(kt6Var.f403447g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403444d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403445e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            zt6 zt6Var = this.f403446f;
            if (zt6Var != null) {
                aVar.i(3, zt6Var.computeSize());
                this.f403446f.writeFields(aVar);
            }
            aVar.e(4, this.f403447g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f403444d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f403445e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            zt6 zt6Var2 = this.f403446f;
            if (zt6Var2 != null) {
                iJ += gl5.a.i(3, zt6Var2.computeSize());
            }
            return iJ + gl5.a.e(4, this.f403447g);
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
        kt6 kt6Var = (kt6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kt6Var.f403444d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kt6Var.f403445e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            kt6Var.f403447g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            zt6 zt6Var3 = new zt6();
            if (bArr != null && bArr.length > 0) {
                zt6Var3.parseFrom(bArr);
            }
            kt6Var.f403446f = zt6Var3;
        }
        return 0;
    }
}
