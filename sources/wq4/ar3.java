package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ar3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g86 f395041d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f395042e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public g86 f395043f;

    /* renamed from: g, reason: collision with root package name */
    public String f395044g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ar3)) {
            return false;
        }
        ar3 ar3Var = (ar3) fVar;
        return oy0.f.a(this.f395041d, ar3Var.f395041d) && oy0.f.a(this.f395042e, ar3Var.f395042e) && oy0.f.a(this.f395043f, ar3Var.f395043f) && oy0.f.a(this.f395044g, ar3Var.f395044g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395042e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f395041d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f395041d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            g86 g86Var2 = this.f395043f;
            if (g86Var2 != null) {
                aVar.i(3, g86Var2.computeSize());
                this.f395043f.writeFields(aVar);
            }
            String str = this.f395044g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var3 = this.f395041d;
            int i17 = (g86Var3 != null ? 0 + gl5.a.i(1, g86Var3.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            g86 g86Var4 = this.f395043f;
            if (g86Var4 != null) {
                i17 += gl5.a.i(3, g86Var4.computeSize());
            }
            String str2 = this.f395044g;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        ar3 ar3Var = (ar3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                g86 g86Var5 = new g86();
                if (bArr2 != null && bArr2.length > 0) {
                    g86Var5.parseFrom(bArr2);
                }
                ar3Var.f395041d = g86Var5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                q66 q66Var = new q66();
                if (bArr3 != null && bArr3.length > 0) {
                    q66Var.parseFrom(bArr3);
                }
                ar3Var.f395042e.add(q66Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            ar3Var.f395044g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            g86 g86Var6 = new g86();
            if (bArr4 != null && bArr4.length > 0) {
                g86Var6.parseFrom(bArr4);
            }
            ar3Var.f395043f = g86Var6;
        }
        return 0;
    }
}
