package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class d95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public z75 f397238d;

    /* renamed from: e */
    public String f397239e;

    /* renamed from: f */
    public String f397240f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d95)) {
            return false;
        }
        d95 d95Var = (d95) fVar;
        return oy0.f.a(this.f397238d, d95Var.f397238d) && oy0.f.a(this.f397239e, d95Var.f397239e) && oy0.f.a(this.f397240f, d95Var.f397240f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            z75 z75Var = this.f397238d;
            if (z75Var != null) {
                aVar.i(1, z75Var.computeSize());
                this.f397238d.writeFields(aVar);
            }
            String str = this.f397239e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f397240f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            z75 z75Var2 = this.f397238d;
            int i17 = z75Var2 != null ? 0 + gl5.a.i(1, z75Var2.computeSize()) : 0;
            String str3 = this.f397239e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f397240f;
            return str4 != null ? i17 + gl5.a.j(3, str4) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        d95 d95Var = (d95) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                d95Var.f397239e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            d95Var.f397240f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            z75 z75Var3 = new z75();
            if (bArr != null && bArr.length > 0) {
                z75Var3.parseFrom(bArr);
            }
            d95Var.f397238d = z75Var3;
        }
        return 0;
    }
}
