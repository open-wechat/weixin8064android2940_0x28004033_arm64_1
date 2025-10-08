package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class dr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public cr f239388d;

    /* renamed from: e, reason: collision with root package name */
    public cr f239389e;

    /* renamed from: f, reason: collision with root package name */
    public cr f239390f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239391g = new boolean[4];

    static {
        new dr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dr parseFrom(byte[] bArr) {
        return (dr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dr)) {
            return false;
        }
        dr drVar = (dr) fVar;
        return oy0.f.a(this.f239388d, drVar.f239388d) && oy0.f.a(this.f239389e, drVar.f239389e) && oy0.f.a(this.f239390f, drVar.f239390f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239391g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            cr crVar = this.f239388d;
            if (crVar != null && zArr[1]) {
                aVar.i(1, crVar.computeSize());
                this.f239388d.writeFields(aVar);
            }
            cr crVar2 = this.f239389e;
            if (crVar2 != null && zArr[2]) {
                aVar.i(2, crVar2.computeSize());
                this.f239389e.writeFields(aVar);
            }
            cr crVar3 = this.f239390f;
            if (crVar3 != null && zArr[3]) {
                aVar.i(3, crVar3.computeSize());
                this.f239390f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            cr crVar4 = this.f239388d;
            if (crVar4 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, crVar4.computeSize());
            }
            cr crVar5 = this.f239389e;
            if (crVar5 != null && zArr[2]) {
                i17 += gl5.a.i(2, crVar5.computeSize());
            }
            cr crVar6 = this.f239390f;
            return (crVar6 == null || !zArr[3]) ? i17 : i17 + gl5.a.i(3, crVar6.computeSize());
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                cr crVar7 = new cr();
                if (bArr != null && bArr.length > 0) {
                    crVar7.parseFrom(bArr);
                }
                this.f239388d = crVar7;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                cr crVar8 = new cr();
                if (bArr2 != null && bArr2.length > 0) {
                    crVar8.parseFrom(bArr2);
                }
                this.f239389e = crVar8;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            cr crVar9 = new cr();
            if (bArr3 != null && bArr3.length > 0) {
                crVar9.parseFrom(bArr3);
            }
            this.f239390f = crVar9;
        }
        zArr[3] = true;
        return 0;
    }
}
