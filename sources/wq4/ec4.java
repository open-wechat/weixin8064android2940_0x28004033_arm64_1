package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ec4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f398100d;

    /* renamed from: e */
    public String f398101e;

    /* renamed from: f */
    public final LinkedList f398102f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ec4)) {
            return false;
        }
        ec4 ec4Var = (ec4) fVar;
        return oy0.f.a(Boolean.valueOf(this.f398100d), Boolean.valueOf(ec4Var.f398100d)) && oy0.f.a(this.f398101e, ec4Var.f398101e) && oy0.f.a(this.f398102f, ec4Var.f398102f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398102f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f398100d);
            String str = this.f398101e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f398100d) + 0;
            String str2 = this.f398101e;
            if (str2 != null) {
                iA += gl5.a.j(2, str2);
            }
            return iA + gl5.a.g(3, 2, linkedList);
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
        ec4 ec4Var = (ec4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ec4Var.f398100d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ec4Var.f398101e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ec4Var.f398102f.add(Integer.valueOf(aVar3.g(iIntValue)));
        return 0;
    }
}
