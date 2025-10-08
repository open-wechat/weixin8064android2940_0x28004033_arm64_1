package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class au extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public zt f395104d;

    /* renamed from: e, reason: collision with root package name */
    public zt f395105e;

    /* renamed from: f, reason: collision with root package name */
    public zt f395106f;

    /* renamed from: g, reason: collision with root package name */
    public zt f395107g;

    /* renamed from: h, reason: collision with root package name */
    public zt f395108h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof au)) {
            return false;
        }
        au auVar = (au) fVar;
        return oy0.f.a(this.f395104d, auVar.f395104d) && oy0.f.a(this.f395105e, auVar.f395105e) && oy0.f.a(this.f395106f, auVar.f395106f) && oy0.f.a(this.f395107g, auVar.f395107g) && oy0.f.a(this.f395108h, auVar.f395108h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            zt ztVar = this.f395104d;
            if (ztVar != null) {
                aVar.i(1, ztVar.computeSize());
                this.f395104d.writeFields(aVar);
            }
            zt ztVar2 = this.f395105e;
            if (ztVar2 != null) {
                aVar.i(2, ztVar2.computeSize());
                this.f395105e.writeFields(aVar);
            }
            zt ztVar3 = this.f395106f;
            if (ztVar3 != null) {
                aVar.i(3, ztVar3.computeSize());
                this.f395106f.writeFields(aVar);
            }
            zt ztVar4 = this.f395107g;
            if (ztVar4 != null) {
                aVar.i(4, ztVar4.computeSize());
                this.f395107g.writeFields(aVar);
            }
            zt ztVar5 = this.f395108h;
            if (ztVar5 != null) {
                aVar.i(5, ztVar5.computeSize());
                this.f395108h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            zt ztVar6 = this.f395104d;
            int i17 = ztVar6 != null ? 0 + gl5.a.i(1, ztVar6.computeSize()) : 0;
            zt ztVar7 = this.f395105e;
            if (ztVar7 != null) {
                i17 += gl5.a.i(2, ztVar7.computeSize());
            }
            zt ztVar8 = this.f395106f;
            if (ztVar8 != null) {
                i17 += gl5.a.i(3, ztVar8.computeSize());
            }
            zt ztVar9 = this.f395107g;
            if (ztVar9 != null) {
                i17 += gl5.a.i(4, ztVar9.computeSize());
            }
            zt ztVar10 = this.f395108h;
            return ztVar10 != null ? i17 + gl5.a.i(5, ztVar10.computeSize()) : i17;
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
        au auVar = (au) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                zt ztVar11 = new zt();
                if (bArr != null && bArr.length > 0) {
                    ztVar11.parseFrom(bArr);
                }
                auVar.f395104d = ztVar11;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                zt ztVar12 = new zt();
                if (bArr2 != null && bArr2.length > 0) {
                    ztVar12.parseFrom(bArr2);
                }
                auVar.f395105e = ztVar12;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                zt ztVar13 = new zt();
                if (bArr3 != null && bArr3.length > 0) {
                    ztVar13.parseFrom(bArr3);
                }
                auVar.f395106f = ztVar13;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                zt ztVar14 = new zt();
                if (bArr4 != null && bArr4.length > 0) {
                    ztVar14.parseFrom(bArr4);
                }
                auVar.f395107g = ztVar14;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            zt ztVar15 = new zt();
            if (bArr5 != null && bArr5.length > 0) {
                ztVar15.parseFrom(bArr5);
            }
            auVar.f395108h = ztVar15;
        }
        return 0;
    }
}
