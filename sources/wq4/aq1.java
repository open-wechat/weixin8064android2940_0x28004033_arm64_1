package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class aq1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public tq1 f394995d;

    /* renamed from: e, reason: collision with root package name */
    public int f394996e;

    /* renamed from: f, reason: collision with root package name */
    public int f394997f;

    /* renamed from: g, reason: collision with root package name */
    public iq1 f394998g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aq1)) {
            return false;
        }
        aq1 aq1Var = (aq1) fVar;
        return oy0.f.a(this.BaseResponse, aq1Var.BaseResponse) && oy0.f.a(this.f394995d, aq1Var.f394995d) && oy0.f.a(Integer.valueOf(this.f394996e), Integer.valueOf(aq1Var.f394996e)) && oy0.f.a(Integer.valueOf(this.f394997f), Integer.valueOf(aq1Var.f394997f)) && oy0.f.a(this.f394998g, aq1Var.f394998g);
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
            tq1 tq1Var = this.f394995d;
            if (tq1Var != null) {
                aVar.i(2, tq1Var.computeSize());
                this.f394995d.writeFields(aVar);
            }
            aVar.e(3, this.f394996e);
            aVar.e(4, this.f394997f);
            iq1 iq1Var = this.f394998g;
            if (iq1Var != null) {
                aVar.i(5, iq1Var.computeSize());
                this.f394998g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            tq1 tq1Var2 = this.f394995d;
            if (tq1Var2 != null) {
                i17 += gl5.a.i(2, tq1Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f394996e) + gl5.a.e(4, this.f394997f);
            iq1 iq1Var2 = this.f394998g;
            return iq1Var2 != null ? iE + gl5.a.i(5, iq1Var2.computeSize()) : iE;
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
        aq1 aq1Var = (aq1) objArr[1];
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
                aq1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                tq1 tq1Var3 = new tq1();
                if (bArr2 != null && bArr2.length > 0) {
                    tq1Var3.parseFrom(bArr2);
                }
                aq1Var.f394995d = tq1Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            aq1Var.f394996e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            aq1Var.f394997f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            iq1 iq1Var3 = new iq1();
            if (bArr3 != null && bArr3.length > 0) {
                iq1Var3.parseFrom(bArr3);
            }
            aq1Var.f394998g = iq1Var3;
        }
        return 0;
    }
}
