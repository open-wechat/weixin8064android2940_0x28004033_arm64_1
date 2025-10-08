package qg1;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class f0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f336754d;

    /* renamed from: e */
    public int f336755e;

    /* renamed from: f */
    public t f336756f;

    /* renamed from: g */
    public s f336757g;

    /* renamed from: h */
    public u f336758h;

    /* renamed from: i */
    public v f336759i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) fVar;
        return oy0.f.a(Integer.valueOf(this.f336754d), Integer.valueOf(f0Var.f336754d)) && oy0.f.a(Integer.valueOf(this.f336755e), Integer.valueOf(f0Var.f336755e)) && oy0.f.a(this.f336756f, f0Var.f336756f) && oy0.f.a(this.f336757g, f0Var.f336757g) && oy0.f.a(this.f336758h, f0Var.f336758h) && oy0.f.a(this.f336759i, f0Var.f336759i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f336754d);
            aVar.e(2, this.f336755e);
            t tVar = this.f336756f;
            if (tVar != null) {
                aVar.i(3, tVar.computeSize());
                this.f336756f.writeFields(aVar);
            }
            s sVar = this.f336757g;
            if (sVar != null) {
                aVar.i(4, sVar.computeSize());
                this.f336757g.writeFields(aVar);
            }
            u uVar = this.f336758h;
            if (uVar != null) {
                aVar.i(5, uVar.computeSize());
                this.f336758h.writeFields(aVar);
            }
            v vVar = this.f336759i;
            if (vVar != null) {
                aVar.i(6, vVar.computeSize());
                this.f336759i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f336754d) + 0 + gl5.a.e(2, this.f336755e);
            t tVar2 = this.f336756f;
            if (tVar2 != null) {
                iE += gl5.a.i(3, tVar2.computeSize());
            }
            s sVar2 = this.f336757g;
            if (sVar2 != null) {
                iE += gl5.a.i(4, sVar2.computeSize());
            }
            u uVar2 = this.f336758h;
            if (uVar2 != null) {
                iE += gl5.a.i(5, uVar2.computeSize());
            }
            v vVar2 = this.f336759i;
            return vVar2 != null ? iE + gl5.a.i(6, vVar2.computeSize()) : iE;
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
        f0 f0Var = (f0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f0Var.f336754d = aVar3.g(iIntValue);
                return 0;
            case 2:
                f0Var.f336755e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    t tVar3 = new t();
                    if (bArr != null && bArr.length > 0) {
                        tVar3.parseFrom(bArr);
                    }
                    f0Var.f336756f = tVar3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    s sVar3 = new s();
                    if (bArr2 != null && bArr2.length > 0) {
                        sVar3.parseFrom(bArr2);
                    }
                    f0Var.f336757g = sVar3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    u uVar3 = new u();
                    if (bArr3 != null && bArr3.length > 0) {
                        uVar3.parseFrom(bArr3);
                    }
                    f0Var.f336758h = uVar3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    v vVar3 = new v();
                    if (bArr4 != null && bArr4.length > 0) {
                        vVar3.parseFrom(bArr4);
                    }
                    f0Var.f336759i = vVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
