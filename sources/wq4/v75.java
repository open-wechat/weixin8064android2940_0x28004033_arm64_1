package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v75 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412324d;

    /* renamed from: e, reason: collision with root package name */
    public dz6 f412325e;

    /* renamed from: f, reason: collision with root package name */
    public cz6 f412326f;

    /* renamed from: g, reason: collision with root package name */
    public cz6 f412327g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v75)) {
            return false;
        }
        v75 v75Var = (v75) fVar;
        return oy0.f.a(Integer.valueOf(this.f412324d), Integer.valueOf(v75Var.f412324d)) && oy0.f.a(this.f412325e, v75Var.f412325e) && oy0.f.a(this.f412326f, v75Var.f412326f) && oy0.f.a(this.f412327g, v75Var.f412327g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412324d);
            dz6 dz6Var = this.f412325e;
            if (dz6Var != null) {
                aVar.i(2, dz6Var.computeSize());
                this.f412325e.writeFields(aVar);
            }
            cz6 cz6Var = this.f412326f;
            if (cz6Var != null) {
                aVar.i(3, cz6Var.computeSize());
                this.f412326f.writeFields(aVar);
            }
            cz6 cz6Var2 = this.f412327g;
            if (cz6Var2 != null) {
                aVar.i(4, cz6Var2.computeSize());
                this.f412327g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412324d) + 0;
            dz6 dz6Var2 = this.f412325e;
            if (dz6Var2 != null) {
                iE += gl5.a.i(2, dz6Var2.computeSize());
            }
            cz6 cz6Var3 = this.f412326f;
            if (cz6Var3 != null) {
                iE += gl5.a.i(3, cz6Var3.computeSize());
            }
            cz6 cz6Var4 = this.f412327g;
            return cz6Var4 != null ? iE + gl5.a.i(4, cz6Var4.computeSize()) : iE;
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
        v75 v75Var = (v75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v75Var.f412324d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                dz6 dz6Var3 = new dz6();
                if (bArr != null && bArr.length > 0) {
                    dz6Var3.parseFrom(bArr);
                }
                v75Var.f412325e = dz6Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                cz6 cz6Var5 = new cz6();
                if (bArr2 != null && bArr2.length > 0) {
                    cz6Var5.parseFrom(bArr2);
                }
                v75Var.f412326f = cz6Var5;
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
            cz6 cz6Var6 = new cz6();
            if (bArr3 != null && bArr3.length > 0) {
                cz6Var6.parseFrom(bArr3);
            }
            v75Var.f412327g = cz6Var6;
        }
        return 0;
    }
}
