package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class l83 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403839d;

    /* renamed from: e, reason: collision with root package name */
    public int f403840e;

    /* renamed from: f, reason: collision with root package name */
    public String f403841f;

    /* renamed from: g, reason: collision with root package name */
    public String f403842g;

    /* renamed from: h, reason: collision with root package name */
    public int f403843h;

    /* renamed from: i, reason: collision with root package name */
    public String f403844i;

    /* renamed from: m, reason: collision with root package name */
    public String f403845m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l83)) {
            return false;
        }
        l83 l83Var = (l83) fVar;
        return oy0.f.a(this.BaseResponse, l83Var.BaseResponse) && oy0.f.a(this.f403839d, l83Var.f403839d) && oy0.f.a(Integer.valueOf(this.f403840e), Integer.valueOf(l83Var.f403840e)) && oy0.f.a(this.f403841f, l83Var.f403841f) && oy0.f.a(this.f403842g, l83Var.f403842g) && oy0.f.a(Integer.valueOf(this.f403843h), Integer.valueOf(l83Var.f403843h)) && oy0.f.a(this.f403844i, l83Var.f403844i) && oy0.f.a(this.f403845m, l83Var.f403845m);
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
            String str = this.f403839d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f403840e);
            String str2 = this.f403841f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f403842g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f403843h);
            String str4 = this.f403844i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f403845m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str6 = this.f403839d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            int iE = i17 + gl5.a.e(3, this.f403840e);
            String str7 = this.f403841f;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f403842g;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            int iE2 = iE + gl5.a.e(6, this.f403843h);
            String str9 = this.f403844i;
            if (str9 != null) {
                iE2 += gl5.a.j(7, str9);
            }
            String str10 = this.f403845m;
            return str10 != null ? iE2 + gl5.a.j(8, str10) : iE2;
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
        l83 l83Var = (l83) objArr[1];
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
                    l83Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                l83Var.f403839d = aVar3.k(iIntValue);
                return 0;
            case 3:
                l83Var.f403840e = aVar3.g(iIntValue);
                return 0;
            case 4:
                l83Var.f403841f = aVar3.k(iIntValue);
                return 0;
            case 5:
                l83Var.f403842g = aVar3.k(iIntValue);
                return 0;
            case 6:
                l83Var.f403843h = aVar3.g(iIntValue);
                return 0;
            case 7:
                l83Var.f403844i = aVar3.k(iIntValue);
                return 0;
            case 8:
                l83Var.f403845m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
