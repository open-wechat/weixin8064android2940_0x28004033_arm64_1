package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class yj0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f415266d;

    /* renamed from: e, reason: collision with root package name */
    public String f415267e;

    /* renamed from: f, reason: collision with root package name */
    public String f415268f;

    /* renamed from: g, reason: collision with root package name */
    public String f415269g;

    /* renamed from: h, reason: collision with root package name */
    public int f415270h;

    /* renamed from: i, reason: collision with root package name */
    public String f415271i;

    /* renamed from: m, reason: collision with root package name */
    public String f415272m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yj0)) {
            return false;
        }
        yj0 yj0Var = (yj0) fVar;
        return oy0.f.a(this.BaseResponse, yj0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415266d), Integer.valueOf(yj0Var.f415266d)) && oy0.f.a(this.f415267e, yj0Var.f415267e) && oy0.f.a(this.f415268f, yj0Var.f415268f) && oy0.f.a(this.f415269g, yj0Var.f415269g) && oy0.f.a(Integer.valueOf(this.f415270h), Integer.valueOf(yj0Var.f415270h)) && oy0.f.a(this.f415271i, yj0Var.f415271i) && oy0.f.a(this.f415272m, yj0Var.f415272m);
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
            aVar.e(2, this.f415266d);
            String str = this.f415267e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f415268f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f415269g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f415270h);
            String str4 = this.f415271i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f415272m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f415266d);
            String str6 = this.f415267e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f415268f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f415269g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            int iE = i17 + gl5.a.e(6, this.f415270h);
            String str9 = this.f415271i;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            String str10 = this.f415272m;
            return str10 != null ? iE + gl5.a.j(8, str10) : iE;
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
        yj0 yj0Var = (yj0) objArr[1];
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
                    yj0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                yj0Var.f415266d = aVar3.g(iIntValue);
                return 0;
            case 3:
                yj0Var.f415267e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yj0Var.f415268f = aVar3.k(iIntValue);
                return 0;
            case 5:
                yj0Var.f415269g = aVar3.k(iIntValue);
                return 0;
            case 6:
                yj0Var.f415270h = aVar3.g(iIntValue);
                return 0;
            case 7:
                yj0Var.f415271i = aVar3.k(iIntValue);
                return 0;
            case 8:
                yj0Var.f415272m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
