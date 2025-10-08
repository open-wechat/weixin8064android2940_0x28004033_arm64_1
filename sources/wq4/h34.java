package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f400495d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public om6 f400496e;

    /* renamed from: f, reason: collision with root package name */
    public long f400497f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h34)) {
            return false;
        }
        h34 h34Var = (h34) fVar;
        return oy0.f.a(this.f400495d, h34Var.f400495d) && oy0.f.a(this.f400496e, h34Var.f400496e) && oy0.f.a(Long.valueOf(this.f400497f), Long.valueOf(h34Var.f400497f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400495d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            om6 om6Var = this.f400496e;
            if (om6Var != null) {
                aVar.i(2, om6Var.computeSize());
                this.f400496e.writeFields(aVar);
            }
            aVar.h(3, this.f400497f);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            om6 om6Var2 = this.f400496e;
            if (om6Var2 != null) {
                iG += gl5.a.i(2, om6Var2.computeSize());
            }
            return iG + gl5.a.h(3, this.f400497f);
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
        h34 h34Var = (h34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                i34 i34Var = new i34();
                if (bArr2 != null && bArr2.length > 0) {
                    i34Var.parseFrom(bArr2);
                }
                h34Var.f400495d.add(i34Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            h34Var.f400497f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            om6 om6Var3 = new om6();
            if (bArr3 != null && bArr3.length > 0) {
                om6Var3.parseFrom(bArr3);
            }
            h34Var.f400496e = om6Var3;
        }
        return 0;
    }
}
