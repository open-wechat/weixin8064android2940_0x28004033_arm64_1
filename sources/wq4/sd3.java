package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sd3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409814d;

    /* renamed from: e, reason: collision with root package name */
    public String f409815e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f409816f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f409817g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sd3)) {
            return false;
        }
        sd3 sd3Var = (sd3) fVar;
        return oy0.f.a(this.f409814d, sd3Var.f409814d) && oy0.f.a(this.f409815e, sd3Var.f409815e) && oy0.f.a(this.f409816f, sd3Var.f409816f) && oy0.f.a(this.f409817g, sd3Var.f409817g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409814d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409815e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, this.f409816f);
            aVar.g(4, 8, this.f409817g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f409814d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f409815e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 8, this.f409816f) + gl5.a.g(4, 8, this.f409817g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409816f.clear();
            this.f409817g.clear();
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
        sd3 sd3Var = (sd3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sd3Var.f409814d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sd3Var.f409815e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                z14 z14Var = new z14();
                if (bArr2 != null && bArr2.length > 0) {
                    z14Var.parseFrom(bArr2);
                }
                sd3Var.f409816f.add(z14Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            ht4 ht4Var = new ht4();
            if (bArr3 != null && bArr3.length > 0) {
                ht4Var.parseFrom(bArr3);
            }
            sd3Var.f409817g.add(ht4Var);
        }
        return 0;
    }
}
