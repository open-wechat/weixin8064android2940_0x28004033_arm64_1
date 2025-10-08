package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ci6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396435d;

    /* renamed from: e, reason: collision with root package name */
    public String f396436e;

    /* renamed from: f, reason: collision with root package name */
    public int f396437f;

    /* renamed from: g, reason: collision with root package name */
    public int f396438g;

    /* renamed from: h, reason: collision with root package name */
    public int f396439h;

    /* renamed from: i, reason: collision with root package name */
    public String f396440i;

    /* renamed from: m, reason: collision with root package name */
    public int f396441m;

    /* renamed from: n, reason: collision with root package name */
    public int f396442n;

    /* renamed from: o, reason: collision with root package name */
    public int f396443o;

    /* renamed from: p, reason: collision with root package name */
    public int f396444p;

    /* renamed from: q, reason: collision with root package name */
    public long f396445q;

    /* renamed from: r, reason: collision with root package name */
    public int f396446r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ci6)) {
            return false;
        }
        ci6 ci6Var = (ci6) fVar;
        return oy0.f.a(this.f396435d, ci6Var.f396435d) && oy0.f.a(this.f396436e, ci6Var.f396436e) && oy0.f.a(Integer.valueOf(this.f396437f), Integer.valueOf(ci6Var.f396437f)) && oy0.f.a(Integer.valueOf(this.f396438g), Integer.valueOf(ci6Var.f396438g)) && oy0.f.a(Integer.valueOf(this.f396439h), Integer.valueOf(ci6Var.f396439h)) && oy0.f.a(this.f396440i, ci6Var.f396440i) && oy0.f.a(Integer.valueOf(this.f396441m), Integer.valueOf(ci6Var.f396441m)) && oy0.f.a(Integer.valueOf(this.f396442n), Integer.valueOf(ci6Var.f396442n)) && oy0.f.a(Integer.valueOf(this.f396443o), Integer.valueOf(ci6Var.f396443o)) && oy0.f.a(this.BaseResponse, ci6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f396444p), Integer.valueOf(ci6Var.f396444p)) && oy0.f.a(Long.valueOf(this.f396445q), Long.valueOf(ci6Var.f396445q)) && oy0.f.a(Integer.valueOf(this.f396446r), Integer.valueOf(ci6Var.f396446r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396435d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396436e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f396437f);
            aVar.e(4, this.f396438g);
            aVar.e(5, this.f396439h);
            String str3 = this.f396440i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f396441m);
            aVar.e(8, this.f396442n);
            aVar.e(9, this.f396443o);
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(10, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(11, this.f396444p);
            aVar.h(12, this.f396445q);
            aVar.e(13, this.f396446r);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f396435d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f396436e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f396437f) + gl5.a.e(4, this.f396438g) + gl5.a.e(5, this.f396439h);
            String str6 = this.f396440i;
            if (str6 != null) {
                iE += gl5.a.j(6, str6);
            }
            int iE2 = iE + gl5.a.e(7, this.f396441m) + gl5.a.e(8, this.f396442n) + gl5.a.e(9, this.f396443o);
            kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null) {
                iE2 += gl5.a.i(10, kdVar2.computeSize());
            }
            return iE2 + gl5.a.e(11, this.f396444p) + gl5.a.h(12, this.f396445q) + gl5.a.e(13, this.f396446r);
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
        ci6 ci6Var = (ci6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ci6Var.f396435d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ci6Var.f396436e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ci6Var.f396437f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ci6Var.f396438g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ci6Var.f396439h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ci6Var.f396440i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ci6Var.f396441m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ci6Var.f396442n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ci6Var.f396443o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    ci6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 11:
                ci6Var.f396444p = aVar3.g(iIntValue);
                return 0;
            case 12:
                ci6Var.f396445q = aVar3.i(iIntValue);
                return 0;
            case 13:
                ci6Var.f396446r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
