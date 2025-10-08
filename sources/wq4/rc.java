package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class rc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408948d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f408949e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public eu5 f408950f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rc)) {
            return false;
        }
        rc rcVar = (rc) fVar;
        return oy0.f.a(this.f408948d, rcVar.f408948d) && oy0.f.a(this.f408949e, rcVar.f408949e) && oy0.f.a(this.f408950f, rcVar.f408950f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408949e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408948d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            eu5 eu5Var = this.f408950f;
            if (eu5Var != null) {
                aVar.i(3, eu5Var.computeSize());
                this.f408950f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f408948d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList);
            eu5 eu5Var2 = this.f408950f;
            return eu5Var2 != null ? iJ + gl5.a.i(3, eu5Var2.computeSize()) : iJ;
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
        rc rcVar = (rc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rcVar.f408948d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                za5 za5Var = new za5();
                if (bArr2 != null && bArr2.length > 0) {
                    za5Var.parseFrom(bArr2);
                }
                rcVar.f408949e.add(za5Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            eu5 eu5Var3 = new eu5();
            if (bArr3 != null && bArr3.length > 0) {
                eu5Var3.parseFrom(bArr3);
            }
            rcVar.f408950f = eu5Var3;
        }
        return 0;
    }
}
