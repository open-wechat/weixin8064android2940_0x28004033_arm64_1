package vv2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class t extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f386776d;

    /* renamed from: e */
    public f4 f386777e;

    /* renamed from: f */
    public l f386778f;

    /* renamed from: g */
    public t5 f386779g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t)) {
            return false;
        }
        t tVar = (t) fVar;
        return oy0.f.a(Boolean.valueOf(this.f386776d), Boolean.valueOf(tVar.f386776d)) && oy0.f.a(this.f386777e, tVar.f386777e) && oy0.f.a(this.f386778f, tVar.f386778f) && oy0.f.a(this.f386779g, tVar.f386779g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f386776d);
            f4 f4Var = this.f386777e;
            if (f4Var != null) {
                aVar.i(2, f4Var.computeSize());
                this.f386777e.writeFields(aVar);
            }
            l lVar = this.f386778f;
            if (lVar != null) {
                aVar.i(3, lVar.computeSize());
                this.f386778f.writeFields(aVar);
            }
            t5 t5Var = this.f386779g;
            if (t5Var != null) {
                aVar.i(4, t5Var.computeSize());
                this.f386779g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f386776d) + 0;
            f4 f4Var2 = this.f386777e;
            if (f4Var2 != null) {
                iA += gl5.a.i(2, f4Var2.computeSize());
            }
            l lVar2 = this.f386778f;
            if (lVar2 != null) {
                iA += gl5.a.i(3, lVar2.computeSize());
            }
            t5 t5Var2 = this.f386779g;
            return t5Var2 != null ? iA + gl5.a.i(4, t5Var2.computeSize()) : iA;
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
        t tVar = (t) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tVar.f386776d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                f4 f4Var3 = new f4();
                if (bArr != null && bArr.length > 0) {
                    f4Var3.parseFrom(bArr);
                }
                tVar.f386777e = f4Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                l lVar3 = new l();
                if (bArr2 != null && bArr2.length > 0) {
                    lVar3.parseFrom(bArr2);
                }
                tVar.f386778f = lVar3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            t5 t5Var3 = new t5();
            if (bArr3 != null && bArr3.length > 0) {
                t5Var3.parseFrom(bArr3);
            }
            tVar.f386779g = t5Var3;
        }
        return 0;
    }
}
