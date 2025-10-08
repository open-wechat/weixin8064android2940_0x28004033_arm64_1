package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hg3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400776d;

    /* renamed from: e, reason: collision with root package name */
    public int f400777e;

    /* renamed from: f, reason: collision with root package name */
    public int f400778f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f400779g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hg3)) {
            return false;
        }
        hg3 hg3Var = (hg3) fVar;
        return oy0.f.a(this.BaseResponse, hg3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400776d), Integer.valueOf(hg3Var.f400776d)) && oy0.f.a(Integer.valueOf(this.f400777e), Integer.valueOf(hg3Var.f400777e)) && oy0.f.a(Integer.valueOf(this.f400778f), Integer.valueOf(hg3Var.f400778f)) && oy0.f.a(this.f400779g, hg3Var.f400779g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f400776d);
            aVar.e(3, this.f400777e);
            aVar.e(4, this.f400778f);
            nh5 nh5Var = this.f400779g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f400779g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400776d) + gl5.a.e(3, this.f400777e) + gl5.a.e(4, this.f400778f);
            nh5 nh5Var2 = this.f400779g;
            return nh5Var2 != null ? i17 + gl5.a.i(5, nh5Var2.computeSize()) : i17;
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
        hg3 hg3Var = (hg3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                hg3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            hg3Var.f400776d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hg3Var.f400777e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            hg3Var.f400778f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nh5 nh5Var3 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var3.b(bArr2);
            }
            hg3Var.f400779g = nh5Var3;
        }
        return 0;
    }
}
