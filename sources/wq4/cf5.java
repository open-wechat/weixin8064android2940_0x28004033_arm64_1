package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cf5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f396365d;

    /* renamed from: e, reason: collision with root package name */
    public String f396366e;

    /* renamed from: f, reason: collision with root package name */
    public String f396367f;

    /* renamed from: g, reason: collision with root package name */
    public String f396368g;

    /* renamed from: h, reason: collision with root package name */
    public String f396369h;

    /* renamed from: i, reason: collision with root package name */
    public long f396370i;

    /* renamed from: m, reason: collision with root package name */
    public String f396371m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cf5)) {
            return false;
        }
        cf5 cf5Var = (cf5) fVar;
        return oy0.f.a(this.BaseResponse, cf5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f396365d), Integer.valueOf(cf5Var.f396365d)) && oy0.f.a(this.f396366e, cf5Var.f396366e) && oy0.f.a(this.f396367f, cf5Var.f396367f) && oy0.f.a(this.f396368g, cf5Var.f396368g) && oy0.f.a(this.f396369h, cf5Var.f396369h) && oy0.f.a(Long.valueOf(this.f396370i), Long.valueOf(cf5Var.f396370i)) && oy0.f.a(this.f396371m, cf5Var.f396371m);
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
            aVar.e(2, this.f396365d);
            String str = this.f396366e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f396367f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396368g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f396369h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.h(7, this.f396370i);
            String str5 = this.f396371m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f396365d);
            String str6 = this.f396366e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f396367f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f396368g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            String str9 = this.f396369h;
            if (str9 != null) {
                i17 += gl5.a.j(6, str9);
            }
            int iH = i17 + gl5.a.h(7, this.f396370i);
            String str10 = this.f396371m;
            return str10 != null ? iH + gl5.a.j(8, str10) : iH;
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
        cf5 cf5Var = (cf5) objArr[1];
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
                    cf5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                cf5Var.f396365d = aVar3.g(iIntValue);
                return 0;
            case 3:
                cf5Var.f396366e = aVar3.k(iIntValue);
                return 0;
            case 4:
                cf5Var.f396367f = aVar3.k(iIntValue);
                return 0;
            case 5:
                cf5Var.f396368g = aVar3.k(iIntValue);
                return 0;
            case 6:
                cf5Var.f396369h = aVar3.k(iIntValue);
                return 0;
            case 7:
                cf5Var.f396370i = aVar3.i(iIntValue);
                return 0;
            case 8:
                cf5Var.f396371m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
