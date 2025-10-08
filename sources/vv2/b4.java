package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f386295d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public t4 f386296e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386297f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b4)) {
            return false;
        }
        b4 b4Var = (b4) fVar;
        return oy0.f.a(this.f386295d, b4Var.f386295d) && oy0.f.a(this.f386296e, b4Var.f386296e) && oy0.f.a(Boolean.valueOf(this.f386297f), Boolean.valueOf(b4Var.f386297f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386295d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            t4 t4Var = this.f386296e;
            if (t4Var != null) {
                aVar.i(2, t4Var.computeSize());
                this.f386296e.writeFields(aVar);
            }
            aVar.a(5, this.f386297f);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            t4 t4Var2 = this.f386296e;
            if (t4Var2 != null) {
                iG += gl5.a.i(2, t4Var2.computeSize());
            }
            return iG + gl5.a.a(5, this.f386297f);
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
        b4 b4Var = (b4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                w4 w4Var = new w4();
                if (bArr2 != null && bArr2.length > 0) {
                    w4Var.parseFrom(bArr2);
                }
                b4Var.f386295d.add(w4Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 5) {
                return -1;
            }
            b4Var.f386297f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            t4 t4Var3 = new t4();
            if (bArr3 != null && bArr3.length > 0) {
                t4Var3.parseFrom(bArr3);
            }
            b4Var.f386296e = t4Var3;
        }
        return 0;
    }
}
