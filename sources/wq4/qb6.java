package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class qb6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408174d;

    /* renamed from: e, reason: collision with root package name */
    public String f408175e;

    /* renamed from: f, reason: collision with root package name */
    public k75 f408176f;

    /* renamed from: g, reason: collision with root package name */
    public mc5 f408177g;

    /* renamed from: h, reason: collision with root package name */
    public int f408178h;

    /* renamed from: i, reason: collision with root package name */
    public String f408179i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qb6)) {
            return false;
        }
        qb6 qb6Var = (qb6) fVar;
        return oy0.f.a(this.BaseResponse, qb6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408174d), Integer.valueOf(qb6Var.f408174d)) && oy0.f.a(this.f408175e, qb6Var.f408175e) && oy0.f.a(this.f408176f, qb6Var.f408176f) && oy0.f.a(this.f408177g, qb6Var.f408177g) && oy0.f.a(Integer.valueOf(this.f408178h), Integer.valueOf(qb6Var.f408178h)) && oy0.f.a(this.f408179i, qb6Var.f408179i);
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
            aVar.e(2, this.f408174d);
            String str = this.f408175e;
            if (str != null) {
                aVar.j(3, str);
            }
            k75 k75Var = this.f408176f;
            if (k75Var != null) {
                aVar.i(4, k75Var.computeSize());
                this.f408176f.writeFields(aVar);
            }
            mc5 mc5Var = this.f408177g;
            if (mc5Var != null) {
                aVar.i(5, mc5Var.computeSize());
                this.f408177g.writeFields(aVar);
            }
            aVar.e(6, this.f408178h);
            String str2 = this.f408179i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408174d);
            String str3 = this.f408175e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            k75 k75Var2 = this.f408176f;
            if (k75Var2 != null) {
                i17 += gl5.a.i(4, k75Var2.computeSize());
            }
            mc5 mc5Var2 = this.f408177g;
            if (mc5Var2 != null) {
                i17 += gl5.a.i(5, mc5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f408178h);
            String str4 = this.f408179i;
            return str4 != null ? iE + gl5.a.j(7, str4) : iE;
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
        qb6 qb6Var = (qb6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    qb6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                qb6Var.f408174d = aVar3.g(iIntValue);
                return 0;
            case 3:
                qb6Var.f408175e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    k75 k75Var3 = new k75();
                    if (bArr2 != null && bArr2.length > 0) {
                        k75Var3.parseFrom(bArr2);
                    }
                    qb6Var.f408176f = k75Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    mc5 mc5Var3 = new mc5();
                    if (bArr3 != null && bArr3.length > 0) {
                        mc5Var3.parseFrom(bArr3);
                    }
                    qb6Var.f408177g = mc5Var3;
                }
                return 0;
            case 6:
                qb6Var.f408178h = aVar3.g(iIntValue);
                return 0;
            case 7:
                qb6Var.f408179i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
