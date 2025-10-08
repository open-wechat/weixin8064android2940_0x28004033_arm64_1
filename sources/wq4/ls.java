package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ls extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404364d;

    /* renamed from: e, reason: collision with root package name */
    public String f404365e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f404366f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ls)) {
            return false;
        }
        ls lsVar = (ls) fVar;
        return oy0.f.a(this.f404364d, lsVar.f404364d) && oy0.f.a(this.f404365e, lsVar.f404365e) && oy0.f.a(this.f404366f, lsVar.f404366f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404366f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404364d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404365e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f404364d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f404365e;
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
        ls lsVar = (ls) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lsVar.f404364d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lsVar.f404365e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            gm6 gm6Var = new gm6();
            if (bArr2 != null && bArr2.length > 0) {
                gm6Var.parseFrom(bArr2);
            }
            lsVar.f404366f.add(gm6Var);
        }
        return 0;
    }
}
