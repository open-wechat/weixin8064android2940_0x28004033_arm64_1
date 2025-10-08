package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class do0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397465d;

    /* renamed from: e, reason: collision with root package name */
    public String f397466e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f397467f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f397468g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof do0)) {
            return false;
        }
        do0 do0Var = (do0) fVar;
        return oy0.f.a(this.f397465d, do0Var.f397465d) && oy0.f.a(this.f397466e, do0Var.f397466e) && oy0.f.a(this.f397467f, do0Var.f397467f) && oy0.f.a(Integer.valueOf(this.f397468g), Integer.valueOf(do0Var.f397468g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397467f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397465d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397466e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f397468g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f397465d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f397466e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f397468g);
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
        do0 do0Var = (do0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            do0Var.f397465d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            do0Var.f397466e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            do0Var.f397468g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            eo0 eo0Var = new eo0();
            if (bArr2 != null && bArr2.length > 0) {
                eo0Var.parseFrom(bArr2);
            }
            do0Var.f397467f.add(eo0Var);
        }
        return 0;
    }
}
