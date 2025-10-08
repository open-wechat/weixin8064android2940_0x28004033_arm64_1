package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sv2 extends yf5 {

    /* renamed from: f, reason: collision with root package name */
    public String f410212f;

    /* renamed from: g, reason: collision with root package name */
    public String f410213g;

    /* renamed from: h, reason: collision with root package name */
    public int f410214h;

    /* renamed from: i, reason: collision with root package name */
    public int f410215i;

    /* renamed from: m, reason: collision with root package name */
    public int f410216m;

    /* renamed from: n, reason: collision with root package name */
    public String f410217n;

    /* renamed from: o, reason: collision with root package name */
    public int f410218o;

    /* renamed from: p, reason: collision with root package name */
    public String f410219p;

    /* renamed from: q, reason: collision with root package name */
    public String f410220q;

    /* renamed from: d, reason: collision with root package name */
    public int f410210d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f410211e = "ok";

    /* renamed from: r, reason: collision with root package name */
    public boolean f410221r = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sv2)) {
            return false;
        }
        sv2 sv2Var = (sv2) fVar;
        return oy0.f.a(this.BaseResponse, sv2Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410210d), Integer.valueOf(sv2Var.f410210d)) && oy0.f.a(this.f410211e, sv2Var.f410211e) && oy0.f.a(this.f410212f, sv2Var.f410212f) && oy0.f.a(this.f410213g, sv2Var.f410213g) && oy0.f.a(Integer.valueOf(this.f410214h), Integer.valueOf(sv2Var.f410214h)) && oy0.f.a(Integer.valueOf(this.f410215i), Integer.valueOf(sv2Var.f410215i)) && oy0.f.a(Integer.valueOf(this.f410216m), Integer.valueOf(sv2Var.f410216m)) && oy0.f.a(this.f410217n, sv2Var.f410217n) && oy0.f.a(Integer.valueOf(this.f410218o), Integer.valueOf(sv2Var.f410218o)) && oy0.f.a(this.f410219p, sv2Var.f410219p) && oy0.f.a(this.f410220q, sv2Var.f410220q) && oy0.f.a(Boolean.valueOf(this.f410221r), Boolean.valueOf(sv2Var.f410221r));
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
            aVar.e(2, this.f410210d);
            String str = this.f410211e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f410212f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f410213g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f410214h);
            aVar.e(7, this.f410215i);
            aVar.e(8, this.f410216m);
            String str4 = this.f410217n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f410218o);
            String str5 = this.f410219p;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f410220q;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            aVar.a(13, this.f410221r);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410210d);
            String str7 = this.f410211e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f410212f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f410213g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            int iE = i17 + gl5.a.e(6, this.f410214h) + gl5.a.e(7, this.f410215i) + gl5.a.e(8, this.f410216m);
            String str10 = this.f410217n;
            if (str10 != null) {
                iE += gl5.a.j(9, str10);
            }
            int iE2 = iE + gl5.a.e(10, this.f410218o);
            String str11 = this.f410219p;
            if (str11 != null) {
                iE2 += gl5.a.j(11, str11);
            }
            String str12 = this.f410220q;
            if (str12 != null) {
                iE2 += gl5.a.j(12, str12);
            }
            return iE2 + gl5.a.a(13, this.f410221r);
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
        sv2 sv2Var = (sv2) objArr[1];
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
                    sv2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                sv2Var.f410210d = aVar3.g(iIntValue);
                return 0;
            case 3:
                sv2Var.f410211e = aVar3.k(iIntValue);
                return 0;
            case 4:
                sv2Var.f410212f = aVar3.k(iIntValue);
                return 0;
            case 5:
                sv2Var.f410213g = aVar3.k(iIntValue);
                return 0;
            case 6:
                sv2Var.f410214h = aVar3.g(iIntValue);
                return 0;
            case 7:
                sv2Var.f410215i = aVar3.g(iIntValue);
                return 0;
            case 8:
                sv2Var.f410216m = aVar3.g(iIntValue);
                return 0;
            case 9:
                sv2Var.f410217n = aVar3.k(iIntValue);
                return 0;
            case 10:
                sv2Var.f410218o = aVar3.g(iIntValue);
                return 0;
            case 11:
                sv2Var.f410219p = aVar3.k(iIntValue);
                return 0;
            case 12:
                sv2Var.f410220q = aVar3.k(iIntValue);
                return 0;
            case 13:
                sv2Var.f410221r = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
