package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f386505d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f386506e;

    /* renamed from: f, reason: collision with root package name */
    public String f386507f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) fVar;
        return oy0.f.a(this.f386505d, i4Var.f386505d) && oy0.f.a(this.f386506e, i4Var.f386506e) && oy0.f.a(this.f386507f, i4Var.f386507f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386505d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f386506e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386507f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str3 = this.f386506e;
            if (str3 != null) {
                iG += gl5.a.j(2, str3);
            }
            String str4 = this.f386507f;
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
        i4 i4Var = (i4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                i4Var.f386506e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            i4Var.f386507f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            j4 j4Var = new j4();
            if (bArr2 != null && bArr2.length > 0) {
                j4Var.parseFrom(bArr2);
            }
            i4Var.f386505d.add(j4Var);
        }
        return 0;
    }
}
