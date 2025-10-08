package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qq3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408438d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f408439e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qq3)) {
            return false;
        }
        qq3 qq3Var = (qq3) fVar;
        return oy0.f.a(this.f408438d, qq3Var.f408438d) && oy0.f.a(this.f408439e, qq3Var.f408439e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408438d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.f408439e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f408438d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, this.f408439e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408439e.clear();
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
        qq3 qq3Var = (qq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qq3Var.f408438d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            do4 do4Var = new do4();
            if (bArr2 != null && bArr2.length > 0) {
                do4Var.parseFrom(bArr2);
            }
            qq3Var.f408439e.add(do4Var);
        }
        return 0;
    }
}
