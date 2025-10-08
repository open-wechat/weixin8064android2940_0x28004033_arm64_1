package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vc6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412409d;

    /* renamed from: e, reason: collision with root package name */
    public String f412410e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f412411f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vc6)) {
            return false;
        }
        vc6 vc6Var = (vc6) fVar;
        return oy0.f.a(this.f412409d, vc6Var.f412409d) && oy0.f.a(this.f412410e, vc6Var.f412410e) && oy0.f.a(this.f412411f, vc6Var.f412411f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412411f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412409d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412410e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f412409d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f412410e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 8, linkedList);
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
        vc6 vc6Var = (vc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vc6Var.f412409d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vc6Var.f412410e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            bw2 bw2Var = new bw2();
            if (bArr2 != null && bArr2.length > 0) {
                bw2Var.parseFrom(bArr2);
            }
            vc6Var.f412411f.add(bw2Var);
        }
        return 0;
    }
}
