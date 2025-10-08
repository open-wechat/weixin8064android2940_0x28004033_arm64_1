package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public pu5 f413981d;

    /* renamed from: e */
    public oh5 f413982e;

    /* renamed from: f */
    public int f413983f;

    /* renamed from: g */
    public kc5 f413984g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) fVar;
        return oy0.f.a(this.f413981d, x4Var.f413981d) && oy0.f.a(this.f413982e, x4Var.f413982e) && oy0.f.a(Integer.valueOf(this.f413983f), Integer.valueOf(x4Var.f413983f)) && oy0.f.a(this.f413984g, x4Var.f413984g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            pu5 pu5Var = this.f413981d;
            if (pu5Var != null) {
                aVar.i(1, pu5Var.computeSize());
                this.f413981d.writeFields(aVar);
            }
            oh5 oh5Var = this.f413982e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f413982e.writeFields(aVar);
            }
            aVar.e(3, this.f413983f);
            kc5 kc5Var = this.f413984g;
            if (kc5Var != null) {
                aVar.i(4, kc5Var.computeSize());
                this.f413984g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            pu5 pu5Var2 = this.f413981d;
            int i17 = pu5Var2 != null ? 0 + gl5.a.i(1, pu5Var2.computeSize()) : 0;
            oh5 oh5Var2 = this.f413982e;
            if (oh5Var2 != null) {
                i17 += gl5.a.i(2, oh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f413983f);
            kc5 kc5Var2 = this.f413984g;
            return kc5Var2 != null ? iE + gl5.a.i(4, kc5Var2.computeSize()) : iE;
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
        x4 x4Var = (x4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                pu5 pu5Var3 = new pu5();
                if (bArr != null && bArr.length > 0) {
                    pu5Var3.parseFrom(bArr);
                }
                x4Var.f413981d = pu5Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                oh5 oh5Var3 = new oh5();
                if (bArr2 != null && bArr2.length > 0) {
                    oh5Var3.b(bArr2);
                }
                x4Var.f413982e = oh5Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            x4Var.f413983f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            kc5 kc5Var3 = new kc5();
            if (bArr3 != null && bArr3.length > 0) {
                kc5Var3.parseFrom(bArr3);
            }
            x4Var.f413984g = kc5Var3;
        }
        return 0;
    }
}
