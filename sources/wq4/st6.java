package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class st6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f410161d;

    /* renamed from: e */
    public hq f410162e;

    /* renamed from: f */
    public boolean f410163f;

    /* renamed from: g */
    public String f410164g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof st6)) {
            return false;
        }
        st6 st6Var = (st6) fVar;
        return oy0.f.a(this.f410161d, st6Var.f410161d) && oy0.f.a(this.f410162e, st6Var.f410162e) && oy0.f.a(Boolean.valueOf(this.f410163f), Boolean.valueOf(st6Var.f410163f)) && oy0.f.a(this.f410164g, st6Var.f410164g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410161d;
            if (str != null) {
                aVar.j(1, str);
            }
            hq hqVar = this.f410162e;
            if (hqVar != null) {
                aVar.i(2, hqVar.computeSize());
                this.f410162e.writeFields(aVar);
            }
            aVar.a(3, this.f410163f);
            String str2 = this.f410164g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f410161d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            hq hqVar2 = this.f410162e;
            if (hqVar2 != null) {
                iJ += gl5.a.i(2, hqVar2.computeSize());
            }
            int iA = iJ + gl5.a.a(3, this.f410163f);
            String str4 = this.f410164g;
            return str4 != null ? iA + gl5.a.j(4, str4) : iA;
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
        st6 st6Var = (st6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            st6Var.f410161d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                st6Var.f410163f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            st6Var.f410164g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            hq hqVar3 = new hq();
            if (bArr != null && bArr.length > 0) {
                hqVar3.parseFrom(bArr);
            }
            st6Var.f410162e = hqVar3;
        }
        return 0;
    }
}
