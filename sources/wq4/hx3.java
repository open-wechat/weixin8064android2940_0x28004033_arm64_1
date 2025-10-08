package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class hx3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f401122d;

    /* renamed from: e, reason: collision with root package name */
    public long f401123e;

    /* renamed from: f, reason: collision with root package name */
    public ox2 f401124f;

    /* renamed from: g, reason: collision with root package name */
    public na4 f401125g;

    /* renamed from: h, reason: collision with root package name */
    public oy3 f401126h;

    /* renamed from: i, reason: collision with root package name */
    public long f401127i;

    /* renamed from: m, reason: collision with root package name */
    public cz3 f401128m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hx3)) {
            return false;
        }
        hx3 hx3Var = (hx3) fVar;
        return oy0.f.a(Long.valueOf(this.f401122d), Long.valueOf(hx3Var.f401122d)) && oy0.f.a(Long.valueOf(this.f401123e), Long.valueOf(hx3Var.f401123e)) && oy0.f.a(this.f401124f, hx3Var.f401124f) && oy0.f.a(this.f401125g, hx3Var.f401125g) && oy0.f.a(this.f401126h, hx3Var.f401126h) && oy0.f.a(Long.valueOf(this.f401127i), Long.valueOf(hx3Var.f401127i)) && oy0.f.a(this.f401128m, hx3Var.f401128m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f401122d);
            aVar.h(2, this.f401123e);
            ox2 ox2Var = this.f401124f;
            if (ox2Var != null) {
                aVar.i(3, ox2Var.computeSize());
                this.f401124f.writeFields(aVar);
            }
            na4 na4Var = this.f401125g;
            if (na4Var != null) {
                aVar.i(4, na4Var.computeSize());
                this.f401125g.writeFields(aVar);
            }
            oy3 oy3Var = this.f401126h;
            if (oy3Var != null) {
                aVar.i(5, oy3Var.computeSize());
                this.f401126h.writeFields(aVar);
            }
            aVar.h(6, this.f401127i);
            cz3 cz3Var = this.f401128m;
            if (cz3Var != null) {
                aVar.i(8, cz3Var.computeSize());
                this.f401128m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f401122d) + 0 + gl5.a.h(2, this.f401123e);
            ox2 ox2Var2 = this.f401124f;
            if (ox2Var2 != null) {
                iH += gl5.a.i(3, ox2Var2.computeSize());
            }
            na4 na4Var2 = this.f401125g;
            if (na4Var2 != null) {
                iH += gl5.a.i(4, na4Var2.computeSize());
            }
            oy3 oy3Var2 = this.f401126h;
            if (oy3Var2 != null) {
                iH += gl5.a.i(5, oy3Var2.computeSize());
            }
            int iH2 = iH + gl5.a.h(6, this.f401127i);
            cz3 cz3Var2 = this.f401128m;
            return cz3Var2 != null ? iH2 + gl5.a.i(8, cz3Var2.computeSize()) : iH2;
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
        hx3 hx3Var = (hx3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hx3Var.f401122d = aVar3.i(iIntValue);
                return 0;
            case 2:
                hx3Var.f401123e = aVar3.i(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ox2 ox2Var3 = new ox2();
                    if (bArr != null && bArr.length > 0) {
                        ox2Var3.parseFrom(bArr);
                    }
                    hx3Var.f401124f = ox2Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    na4 na4Var3 = new na4();
                    if (bArr2 != null && bArr2.length > 0) {
                        na4Var3.parseFrom(bArr2);
                    }
                    hx3Var.f401125g = na4Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    oy3 oy3Var3 = new oy3();
                    if (bArr3 != null && bArr3.length > 0) {
                        oy3Var3.parseFrom(bArr3);
                    }
                    hx3Var.f401126h = oy3Var3;
                }
                return 0;
            case 6:
                hx3Var.f401127i = aVar3.i(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    cz3 cz3Var3 = new cz3();
                    if (bArr4 != null && bArr4.length > 0) {
                        cz3Var3.parseFrom(bArr4);
                    }
                    hx3Var.f401128m = cz3Var3;
                }
                return 0;
        }
    }
}
