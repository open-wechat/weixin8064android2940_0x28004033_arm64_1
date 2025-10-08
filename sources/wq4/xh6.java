package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class xh6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414328d;

    /* renamed from: e, reason: collision with root package name */
    public int f414329e;

    /* renamed from: f, reason: collision with root package name */
    public int f414330f;

    /* renamed from: g, reason: collision with root package name */
    public int f414331g;

    /* renamed from: h, reason: collision with root package name */
    public long f414332h;

    /* renamed from: i, reason: collision with root package name */
    public String f414333i;

    /* renamed from: m, reason: collision with root package name */
    public String f414334m;

    /* renamed from: n, reason: collision with root package name */
    public int f414335n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f414336o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f414337p;

    /* renamed from: q, reason: collision with root package name */
    public String f414338q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xh6)) {
            return false;
        }
        xh6 xh6Var = (xh6) fVar;
        return oy0.f.a(this.BaseResponse, xh6Var.BaseResponse) && oy0.f.a(this.f414328d, xh6Var.f414328d) && oy0.f.a(Integer.valueOf(this.f414329e), Integer.valueOf(xh6Var.f414329e)) && oy0.f.a(Integer.valueOf(this.f414330f), Integer.valueOf(xh6Var.f414330f)) && oy0.f.a(Integer.valueOf(this.f414331g), Integer.valueOf(xh6Var.f414331g)) && oy0.f.a(Long.valueOf(this.f414332h), Long.valueOf(xh6Var.f414332h)) && oy0.f.a(this.f414333i, xh6Var.f414333i) && oy0.f.a(this.f414334m, xh6Var.f414334m) && oy0.f.a(Integer.valueOf(this.f414335n), Integer.valueOf(xh6Var.f414335n)) && oy0.f.a(Boolean.valueOf(this.f414336o), Boolean.valueOf(xh6Var.f414336o)) && oy0.f.a(Boolean.valueOf(this.f414337p), Boolean.valueOf(xh6Var.f414337p)) && oy0.f.a(this.f414338q, xh6Var.f414338q);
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
            String str = this.f414328d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414329e);
            aVar.e(4, this.f414330f);
            aVar.e(5, this.f414331g);
            aVar.h(6, this.f414332h);
            String str2 = this.f414333i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f414334m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f414335n);
            aVar.a(10, this.f414336o);
            aVar.a(11, this.f414337p);
            String str4 = this.f414338q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f414328d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f414329e) + gl5.a.e(4, this.f414330f) + gl5.a.e(5, this.f414331g) + gl5.a.h(6, this.f414332h);
            String str6 = this.f414333i;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            String str7 = this.f414334m;
            if (str7 != null) {
                iE += gl5.a.j(8, str7);
            }
            int iE2 = iE + gl5.a.e(9, this.f414335n) + gl5.a.a(10, this.f414336o) + gl5.a.a(11, this.f414337p);
            String str8 = this.f414338q;
            return str8 != null ? iE2 + gl5.a.j(12, str8) : iE2;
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
        xh6 xh6Var = (xh6) objArr[1];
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
                    xh6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                xh6Var.f414328d = aVar3.k(iIntValue);
                return 0;
            case 3:
                xh6Var.f414329e = aVar3.g(iIntValue);
                return 0;
            case 4:
                xh6Var.f414330f = aVar3.g(iIntValue);
                return 0;
            case 5:
                xh6Var.f414331g = aVar3.g(iIntValue);
                return 0;
            case 6:
                xh6Var.f414332h = aVar3.i(iIntValue);
                return 0;
            case 7:
                xh6Var.f414333i = aVar3.k(iIntValue);
                return 0;
            case 8:
                xh6Var.f414334m = aVar3.k(iIntValue);
                return 0;
            case 9:
                xh6Var.f414335n = aVar3.g(iIntValue);
                return 0;
            case 10:
                xh6Var.f414336o = aVar3.c(iIntValue);
                return 0;
            case 11:
                xh6Var.f414337p = aVar3.c(iIntValue);
                return 0;
            case 12:
                xh6Var.f414338q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
