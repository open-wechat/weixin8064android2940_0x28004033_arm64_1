package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ta3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public no4 f410605d;

    /* renamed from: e, reason: collision with root package name */
    public int f410606e;

    /* renamed from: f, reason: collision with root package name */
    public String f410607f;

    /* renamed from: g, reason: collision with root package name */
    public qo4 f410608g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ta3)) {
            return false;
        }
        ta3 ta3Var = (ta3) fVar;
        return oy0.f.a(this.BaseResponse, ta3Var.BaseResponse) && oy0.f.a(this.f410605d, ta3Var.f410605d) && oy0.f.a(Integer.valueOf(this.f410606e), Integer.valueOf(ta3Var.f410606e)) && oy0.f.a(this.f410607f, ta3Var.f410607f) && oy0.f.a(this.f410608g, ta3Var.f410608g);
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
            no4 no4Var = this.f410605d;
            if (no4Var != null) {
                aVar.i(2, no4Var.computeSize());
                this.f410605d.writeFields(aVar);
            }
            aVar.e(3, this.f410606e);
            String str = this.f410607f;
            if (str != null) {
                aVar.j(4, str);
            }
            qo4 qo4Var = this.f410608g;
            if (qo4Var != null) {
                aVar.i(5, qo4Var.computeSize());
                this.f410608g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            no4 no4Var2 = this.f410605d;
            if (no4Var2 != null) {
                i17 += gl5.a.i(2, no4Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f410606e);
            String str2 = this.f410607f;
            if (str2 != null) {
                iE += gl5.a.j(4, str2);
            }
            qo4 qo4Var2 = this.f410608g;
            return qo4Var2 != null ? iE + gl5.a.i(5, qo4Var2.computeSize()) : iE;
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
        ta3 ta3Var = (ta3) objArr[1];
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
                ta3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                no4 no4Var3 = new no4();
                if (bArr2 != null && bArr2.length > 0) {
                    no4Var3.parseFrom(bArr2);
                }
                ta3Var.f410605d = no4Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            ta3Var.f410606e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ta3Var.f410607f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            qo4 qo4Var3 = new qo4();
            if (bArr3 != null && bArr3.length > 0) {
                qo4Var3.parseFrom(bArr3);
            }
            ta3Var.f410608g = qo4Var3;
        }
        return 0;
    }
}
