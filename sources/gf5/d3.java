package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class d3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f239182d;

    /* renamed from: e, reason: collision with root package name */
    public xd f239183e;

    /* renamed from: f, reason: collision with root package name */
    public xd f239184f;

    /* renamed from: g, reason: collision with root package name */
    public xd f239185g;

    /* renamed from: h, reason: collision with root package name */
    public xd f239186h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239187i = new boolean[6];

    static {
        new d3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d3 parseFrom(byte[] bArr) {
        return (d3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) fVar;
        return oy0.f.a(Long.valueOf(this.f239182d), Long.valueOf(d3Var.f239182d)) && oy0.f.a(this.f239183e, d3Var.f239183e) && oy0.f.a(this.f239184f, d3Var.f239184f) && oy0.f.a(this.f239185g, d3Var.f239185g) && oy0.f.a(this.f239186h, d3Var.f239186h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239187i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f239182d);
            }
            xd xdVar = this.f239183e;
            if (xdVar != null && zArr[2]) {
                aVar.i(2, xdVar.computeSize());
                this.f239183e.writeFields(aVar);
            }
            xd xdVar2 = this.f239184f;
            if (xdVar2 != null && zArr[3]) {
                aVar.i(3, xdVar2.computeSize());
                this.f239184f.writeFields(aVar);
            }
            xd xdVar3 = this.f239185g;
            if (xdVar3 != null && zArr[4]) {
                aVar.i(4, xdVar3.computeSize());
                this.f239185g.writeFields(aVar);
            }
            xd xdVar4 = this.f239186h;
            if (xdVar4 != null && zArr[5]) {
                aVar.i(5, xdVar4.computeSize());
                this.f239186h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f239182d) : 0;
            xd xdVar5 = this.f239183e;
            if (xdVar5 != null && zArr[2]) {
                iH += gl5.a.i(2, xdVar5.computeSize());
            }
            xd xdVar6 = this.f239184f;
            if (xdVar6 != null && zArr[3]) {
                iH += gl5.a.i(3, xdVar6.computeSize());
            }
            xd xdVar7 = this.f239185g;
            if (xdVar7 != null && zArr[4]) {
                iH += gl5.a.i(4, xdVar7.computeSize());
            }
            xd xdVar8 = this.f239186h;
            return (xdVar8 == null || !zArr[5]) ? iH : iH + gl5.a.i(5, xdVar8.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f239182d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                xd xdVar9 = new xd();
                if (bArr != null && bArr.length > 0) {
                    xdVar9.parseFrom(bArr);
                }
                this.f239183e = xdVar9;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                xd xdVar10 = new xd();
                if (bArr2 != null && bArr2.length > 0) {
                    xdVar10.parseFrom(bArr2);
                }
                this.f239184f = xdVar10;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                xd xdVar11 = new xd();
                if (bArr3 != null && bArr3.length > 0) {
                    xdVar11.parseFrom(bArr3);
                }
                this.f239185g = xdVar11;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
            xd xdVar12 = new xd();
            if (bArr4 != null && bArr4.length > 0) {
                xdVar12.parseFrom(bArr4);
            }
            this.f239186h = xdVar12;
        }
        zArr[5] = true;
        return 0;
    }
}
