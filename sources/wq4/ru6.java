package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ru6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f409310d = new LinkedList();

    /* renamed from: e */
    public String f409311e;

    /* renamed from: f */
    public String f409312f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ru6)) {
            return false;
        }
        ru6 ru6Var = (ru6) fVar;
        return oy0.f.a(this.f409310d, ru6Var.f409310d) && oy0.f.a(this.f409311e, ru6Var.f409311e) && oy0.f.a(this.f409312f, ru6Var.f409312f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409310d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f409311e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409312f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str3 = this.f409311e;
            if (str3 != null) {
                iG += gl5.a.j(2, str3);
            }
            String str4 = this.f409312f;
            return str4 != null ? iG + gl5.a.j(3, str4) : iG;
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
        ru6 ru6Var = (ru6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                ru6Var.f409311e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            ru6Var.f409312f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            zn0 zn0Var = new zn0();
            if (bArr2 != null && bArr2.length > 0) {
                zn0Var.parseFrom(bArr2);
            }
            ru6Var.f409310d.add(zn0Var);
        }
        return 0;
    }
}
