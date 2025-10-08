package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vs3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f412794d;

    /* renamed from: e */
    public String f412795e;

    /* renamed from: f */
    public String f412796f;

    /* renamed from: g */
    public final LinkedList f412797g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vs3)) {
            return false;
        }
        vs3 vs3Var = (vs3) fVar;
        return oy0.f.a(Integer.valueOf(this.f412794d), Integer.valueOf(vs3Var.f412794d)) && oy0.f.a(this.f412795e, vs3Var.f412795e) && oy0.f.a(this.f412796f, vs3Var.f412796f) && oy0.f.a(this.f412797g, vs3Var.f412797g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412797g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412794d);
            String str = this.f412795e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412796f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412794d) + 0;
            String str3 = this.f412795e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f412796f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        vs3 vs3Var = (vs3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vs3Var.f412794d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vs3Var.f412795e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vs3Var.f412796f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            km3 km3Var = new km3();
            if (bArr2 != null && bArr2.length > 0) {
                km3Var.parseFrom(bArr2);
            }
            vs3Var.f412797g.add(km3Var);
        }
        return 0;
    }
}
