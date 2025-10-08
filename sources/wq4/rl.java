package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409145d;

    /* renamed from: e, reason: collision with root package name */
    public String f409146e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f409147f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rl)) {
            return false;
        }
        rl rlVar = (rl) fVar;
        return oy0.f.a(Integer.valueOf(this.f409145d), Integer.valueOf(rlVar.f409145d)) && oy0.f.a(this.f409146e, rlVar.f409146e) && oy0.f.a(this.f409147f, rlVar.f409147f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409147f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409145d);
            String str = this.f409146e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409145d) + 0;
            String str2 = this.f409146e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.g(3, 8, linkedList);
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
        rl rlVar = (rl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rlVar.f409145d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rlVar.f409146e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            y36 y36Var = new y36();
            if (bArr2 != null && bArr2.length > 0) {
                y36Var.parseFrom(bArr2);
            }
            rlVar.f409147f.add(y36Var);
        }
        return 0;
    }
}
