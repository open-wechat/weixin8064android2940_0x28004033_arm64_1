package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class bq3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f395825d;

    /* renamed from: e */
    public fy4 f395826e;

    /* renamed from: f */
    public fy4 f395827f;

    /* renamed from: g */
    public int f395828g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bq3)) {
            return false;
        }
        bq3 bq3Var = (bq3) fVar;
        return oy0.f.a(this.f395825d, bq3Var.f395825d) && oy0.f.a(this.f395826e, bq3Var.f395826e) && oy0.f.a(this.f395827f, bq3Var.f395827f) && oy0.f.a(Integer.valueOf(this.f395828g), Integer.valueOf(bq3Var.f395828g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395825d;
            if (str != null) {
                aVar.j(1, str);
            }
            fy4 fy4Var = this.f395826e;
            if (fy4Var != null) {
                aVar.i(2, fy4Var.computeSize());
                this.f395826e.writeFields(aVar);
            }
            fy4 fy4Var2 = this.f395827f;
            if (fy4Var2 != null) {
                aVar.i(3, fy4Var2.computeSize());
                this.f395827f.writeFields(aVar);
            }
            aVar.e(4, this.f395828g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f395825d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            fy4 fy4Var3 = this.f395826e;
            if (fy4Var3 != null) {
                iJ += gl5.a.i(2, fy4Var3.computeSize());
            }
            fy4 fy4Var4 = this.f395827f;
            if (fy4Var4 != null) {
                iJ += gl5.a.i(3, fy4Var4.computeSize());
            }
            return iJ + gl5.a.e(4, this.f395828g);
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
        bq3 bq3Var = (bq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bq3Var.f395825d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                fy4 fy4Var5 = new fy4();
                if (bArr != null && bArr.length > 0) {
                    fy4Var5.parseFrom(bArr);
                }
                bq3Var.f395826e = fy4Var5;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            bq3Var.f395828g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            fy4 fy4Var6 = new fy4();
            if (bArr2 != null && bArr2.length > 0) {
                fy4Var6.parseFrom(bArr2);
            }
            bq3Var.f395827f = fy4Var6;
        }
        return 0;
    }
}
