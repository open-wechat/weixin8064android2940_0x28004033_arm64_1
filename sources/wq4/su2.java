package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class su2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410175d;

    /* renamed from: e, reason: collision with root package name */
    public String f410176e;

    /* renamed from: f, reason: collision with root package name */
    public String f410177f;

    /* renamed from: g, reason: collision with root package name */
    public int f410178g;

    /* renamed from: h, reason: collision with root package name */
    public String f410179h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof su2)) {
            return false;
        }
        su2 su2Var = (su2) fVar;
        return oy0.f.a(this.BaseResponse, su2Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410175d), Integer.valueOf(su2Var.f410175d)) && oy0.f.a(this.f410176e, su2Var.f410176e) && oy0.f.a(this.f410177f, su2Var.f410177f) && oy0.f.a(Integer.valueOf(this.f410178g), Integer.valueOf(su2Var.f410178g)) && oy0.f.a(this.f410179h, su2Var.f410179h);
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
            aVar.e(2, this.f410175d);
            String str = this.f410176e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f410177f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f410178g);
            String str3 = this.f410179h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410175d);
            String str4 = this.f410176e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f410177f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            int iE = i17 + gl5.a.e(5, this.f410178g);
            String str6 = this.f410179h;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        su2 su2Var = (su2) objArr[1];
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
                    su2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                su2Var.f410175d = aVar3.g(iIntValue);
                return 0;
            case 3:
                su2Var.f410176e = aVar3.k(iIntValue);
                return 0;
            case 4:
                su2Var.f410177f = aVar3.k(iIntValue);
                return 0;
            case 5:
                su2Var.f410178g = aVar3.g(iIntValue);
                return 0;
            case 6:
                su2Var.f410179h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
