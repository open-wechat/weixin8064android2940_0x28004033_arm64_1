package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class dv3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397676d;

    /* renamed from: e, reason: collision with root package name */
    public int f397677e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f397678f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dv3)) {
            return false;
        }
        dv3 dv3Var = (dv3) fVar;
        return oy0.f.a(this.f397676d, dv3Var.f397676d) && oy0.f.a(Integer.valueOf(this.f397677e), Integer.valueOf(dv3Var.f397677e)) && oy0.f.a(this.f397678f, dv3Var.f397678f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397678f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397676d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f397677e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f397676d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f397677e) + gl5.a.g(3, 8, linkedList);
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
        dv3 dv3Var = (dv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dv3Var.f397676d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dv3Var.f397677e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            iz6 iz6Var = new iz6();
            if (bArr2 != null && bArr2.length > 0) {
                iz6Var.parseFrom(bArr2);
            }
            dv3Var.f397678f.add(iz6Var);
        }
        return 0;
    }
}
