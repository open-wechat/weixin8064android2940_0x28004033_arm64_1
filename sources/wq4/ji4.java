package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ji4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public sn3 f402402d;

    /* renamed from: e */
    public gi4 f402403e;

    /* renamed from: f */
    public pm f402404f;

    /* renamed from: g */
    public int f402405g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ji4)) {
            return false;
        }
        ji4 ji4Var = (ji4) fVar;
        return oy0.f.a(this.f402402d, ji4Var.f402402d) && oy0.f.a(this.f402403e, ji4Var.f402403e) && oy0.f.a(this.f402404f, ji4Var.f402404f) && oy0.f.a(Integer.valueOf(this.f402405g), Integer.valueOf(ji4Var.f402405g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sn3 sn3Var = this.f402402d;
            if (sn3Var != null) {
                aVar.i(1, sn3Var.computeSize());
                this.f402402d.writeFields(aVar);
            }
            gi4 gi4Var = this.f402403e;
            if (gi4Var != null) {
                aVar.i(2, gi4Var.computeSize());
                this.f402403e.writeFields(aVar);
            }
            pm pmVar = this.f402404f;
            if (pmVar != null) {
                aVar.i(3, pmVar.computeSize());
                this.f402404f.writeFields(aVar);
            }
            aVar.e(4, this.f402405g);
            return 0;
        }
        if (i16 == 1) {
            sn3 sn3Var2 = this.f402402d;
            int i17 = sn3Var2 != null ? 0 + gl5.a.i(1, sn3Var2.computeSize()) : 0;
            gi4 gi4Var2 = this.f402403e;
            if (gi4Var2 != null) {
                i17 += gl5.a.i(2, gi4Var2.computeSize());
            }
            pm pmVar2 = this.f402404f;
            if (pmVar2 != null) {
                i17 += gl5.a.i(3, pmVar2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f402405g);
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
        ji4 ji4Var = (ji4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                sn3 sn3Var3 = new sn3();
                if (bArr != null && bArr.length > 0) {
                    sn3Var3.parseFrom(bArr);
                }
                ji4Var.f402402d = sn3Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                gi4 gi4Var3 = new gi4();
                if (bArr2 != null && bArr2.length > 0) {
                    gi4Var3.parseFrom(bArr2);
                }
                ji4Var.f402403e = gi4Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            ji4Var.f402405g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            pm pmVar3 = new pm();
            if (bArr3 != null && bArr3.length > 0) {
                pmVar3.parseFrom(bArr3);
            }
            ji4Var.f402404f = pmVar3;
        }
        return 0;
    }
}
