package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403730d;

    /* renamed from: e, reason: collision with root package name */
    public k4 f403731e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403732f;

    /* renamed from: g, reason: collision with root package name */
    public String f403733g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l4)) {
            return false;
        }
        l4 l4Var = (l4) fVar;
        return oy0.f.a(this.f403730d, l4Var.f403730d) && oy0.f.a(this.f403731e, l4Var.f403731e) && oy0.f.a(this.f403732f, l4Var.f403732f) && oy0.f.a(this.f403733g, l4Var.f403733g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403730d;
            if (str != null) {
                aVar.j(1, str);
            }
            k4 k4Var = this.f403731e;
            if (k4Var != null) {
                aVar.i(2, k4Var.computeSize());
                this.f403731e.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f403732f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str2 = this.f403733g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f403730d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            k4 k4Var2 = this.f403731e;
            if (k4Var2 != null) {
                iJ += gl5.a.i(2, k4Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f403732f;
            if (gVar2 != null) {
                iJ += gl5.a.b(3, gVar2);
            }
            String str4 = this.f403733g;
            return str4 != null ? iJ + gl5.a.j(4, str4) : iJ;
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
        l4 l4Var = (l4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l4Var.f403730d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                l4Var.f403732f = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            l4Var.f403733g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            k4 k4Var3 = new k4();
            if (bArr != null && bArr.length > 0) {
                k4Var3.parseFrom(bArr);
            }
            l4Var.f403731e = k4Var3;
        }
        return 0;
    }
}
