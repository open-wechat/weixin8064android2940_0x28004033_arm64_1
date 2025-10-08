package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class h35 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f400498d;

    /* renamed from: e, reason: collision with root package name */
    public long f400499e;

    /* renamed from: f, reason: collision with root package name */
    public gy4 f400500f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f400501g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h35)) {
            return false;
        }
        h35 h35Var = (h35) fVar;
        return oy0.f.a(Long.valueOf(this.f400498d), Long.valueOf(h35Var.f400498d)) && oy0.f.a(Long.valueOf(this.f400499e), Long.valueOf(h35Var.f400499e)) && oy0.f.a(this.f400500f, h35Var.f400500f) && oy0.f.a(this.f400501g, h35Var.f400501g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400501g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f400498d);
            aVar.h(2, this.f400499e);
            gy4 gy4Var = this.f400500f;
            if (gy4Var != null) {
                aVar.i(3, gy4Var.computeSize());
                this.f400500f.writeFields(aVar);
            }
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f400498d) + 0 + gl5.a.h(2, this.f400499e);
            gy4 gy4Var2 = this.f400500f;
            if (gy4Var2 != null) {
                iH += gl5.a.i(3, gy4Var2.computeSize());
            }
            return iH + gl5.a.g(4, 1, linkedList);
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
        h35 h35Var = (h35) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h35Var.f400498d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h35Var.f400499e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            h35Var.f400501g.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            gy4 gy4Var3 = new gy4();
            if (bArr2 != null && bArr2.length > 0) {
                gy4Var3.parseFrom(bArr2);
            }
            h35Var.f400500f = gy4Var3;
        }
        return 0;
    }
}
