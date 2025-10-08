package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tv4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f411094d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f411095e;

    /* renamed from: f, reason: collision with root package name */
    public g86 f411096f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f411097g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f411098h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tv4)) {
            return false;
        }
        tv4 tv4Var = (tv4) fVar;
        return oy0.f.a(Boolean.valueOf(this.f411094d), Boolean.valueOf(tv4Var.f411094d)) && oy0.f.a(Boolean.valueOf(this.f411095e), Boolean.valueOf(tv4Var.f411095e)) && oy0.f.a(this.f411096f, tv4Var.f411096f) && oy0.f.a(this.f411097g, tv4Var.f411097g) && oy0.f.a(this.f411098h, tv4Var.f411098h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411098h;
        LinkedList linkedList2 = this.f411097g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f411094d);
            aVar.a(2, this.f411095e);
            g86 g86Var = this.f411096f;
            if (g86Var != null) {
                aVar.i(3, g86Var.computeSize());
                this.f411096f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f411094d) + 0 + gl5.a.a(2, this.f411095e);
            g86 g86Var2 = this.f411096f;
            if (g86Var2 != null) {
                iA += gl5.a.i(3, g86Var2.computeSize());
            }
            return iA + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        tv4 tv4Var = (tv4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tv4Var.f411094d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            tv4Var.f411095e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                g86 g86Var3 = new g86();
                if (bArr2 != null && bArr2.length > 0) {
                    g86Var3.parseFrom(bArr2);
                }
                tv4Var.f411096f = g86Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                tr trVar = new tr();
                if (bArr3 != null && bArr3.length > 0) {
                    trVar.parseFrom(bArr3);
                }
                tv4Var.f411097g.add(trVar);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            ni4 ni4Var = new ni4();
            if (bArr4 != null && bArr4.length > 0) {
                ni4Var.parseFrom(bArr4);
            }
            tv4Var.f411098h.add(ni4Var);
        }
        return 0;
    }
}
