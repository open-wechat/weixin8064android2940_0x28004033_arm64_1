package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ub0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411464d;

    /* renamed from: e, reason: collision with root package name */
    public String f411465e;

    /* renamed from: f, reason: collision with root package name */
    public String f411466f;

    /* renamed from: g, reason: collision with root package name */
    public int f411467g;

    /* renamed from: h, reason: collision with root package name */
    public int f411468h;

    /* renamed from: i, reason: collision with root package name */
    public int f411469i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f411470m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ub0)) {
            return false;
        }
        ub0 ub0Var = (ub0) fVar;
        return oy0.f.a(this.BaseResponse, ub0Var.BaseResponse) && oy0.f.a(this.f411464d, ub0Var.f411464d) && oy0.f.a(this.f411465e, ub0Var.f411465e) && oy0.f.a(this.f411466f, ub0Var.f411466f) && oy0.f.a(Integer.valueOf(this.f411467g), Integer.valueOf(ub0Var.f411467g)) && oy0.f.a(Integer.valueOf(this.f411468h), Integer.valueOf(ub0Var.f411468h)) && oy0.f.a(Integer.valueOf(this.f411469i), Integer.valueOf(ub0Var.f411469i)) && oy0.f.a(this.f411470m, ub0Var.f411470m);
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
            String str = this.f411464d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f411465e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f411466f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f411467g);
            aVar.e(6, this.f411468h);
            aVar.e(7, this.f411469i);
            nh5 nh5Var = this.f411470m;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f411470m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f411464d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f411465e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f411466f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            int iE = i17 + gl5.a.e(5, this.f411467g) + gl5.a.e(6, this.f411468h) + gl5.a.e(7, this.f411469i);
            nh5 nh5Var2 = this.f411470m;
            return nh5Var2 != null ? iE + gl5.a.i(8, nh5Var2.computeSize()) : iE;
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
        ub0 ub0Var = (ub0) objArr[1];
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
                    ub0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ub0Var.f411464d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ub0Var.f411465e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ub0Var.f411466f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ub0Var.f411467g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ub0Var.f411468h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ub0Var.f411469i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    ub0Var.f411470m = nh5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
