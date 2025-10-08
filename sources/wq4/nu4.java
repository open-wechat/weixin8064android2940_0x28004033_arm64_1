package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nu4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f406024d;

    /* renamed from: e, reason: collision with root package name */
    public String f406025e;

    /* renamed from: f, reason: collision with root package name */
    public String f406026f;

    /* renamed from: g, reason: collision with root package name */
    public int f406027g;

    /* renamed from: h, reason: collision with root package name */
    public String f406028h;

    /* renamed from: i, reason: collision with root package name */
    public String f406029i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nu4)) {
            return false;
        }
        nu4 nu4Var = (nu4) fVar;
        return oy0.f.a(this.BaseResponse, nu4Var.BaseResponse) && oy0.f.a(this.f406024d, nu4Var.f406024d) && oy0.f.a(this.f406025e, nu4Var.f406025e) && oy0.f.a(this.f406026f, nu4Var.f406026f) && oy0.f.a(Integer.valueOf(this.f406027g), Integer.valueOf(nu4Var.f406027g)) && oy0.f.a(this.f406028h, nu4Var.f406028h) && oy0.f.a(this.f406029i, nu4Var.f406029i);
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
            String str = this.f406024d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f406025e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f406026f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f406027g);
            String str4 = this.f406028h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f406029i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str6 = this.f406024d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f406025e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f406026f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            int iE = i17 + gl5.a.e(5, this.f406027g);
            String str9 = this.f406028h;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f406029i;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        nu4 nu4Var = (nu4) objArr[1];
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
                    nu4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                nu4Var.f406024d = aVar3.k(iIntValue);
                return 0;
            case 3:
                nu4Var.f406025e = aVar3.k(iIntValue);
                return 0;
            case 4:
                nu4Var.f406026f = aVar3.k(iIntValue);
                return 0;
            case 5:
                nu4Var.f406027g = aVar3.g(iIntValue);
                return 0;
            case 6:
                nu4Var.f406028h = aVar3.k(iIntValue);
                return 0;
            case 7:
                nu4Var.f406029i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
