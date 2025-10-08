package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p25 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407012d;

    /* renamed from: e, reason: collision with root package name */
    public long f407013e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f407014f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f407015g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p25)) {
            return false;
        }
        p25 p25Var = (p25) fVar;
        return oy0.f.a(Integer.valueOf(this.f407012d), Integer.valueOf(p25Var.f407012d)) && oy0.f.a(Long.valueOf(this.f407013e), Long.valueOf(p25Var.f407013e)) && oy0.f.a(this.f407014f, p25Var.f407014f) && oy0.f.a(Integer.valueOf(this.f407015g), Integer.valueOf(p25Var.f407015g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407014f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407012d);
            aVar.h(2, this.f407013e);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f407015g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f407012d) + 0 + gl5.a.h(2, this.f407013e) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f407015g);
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
        p25 p25Var = (p25) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p25Var.f407012d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            p25Var.f407013e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            p25Var.f407015g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            y25 y25Var = new y25();
            if (bArr2 != null && bArr2.length > 0) {
                y25Var.parseFrom(bArr2);
            }
            p25Var.f407014f.add(y25Var);
        }
        return 0;
    }
}
