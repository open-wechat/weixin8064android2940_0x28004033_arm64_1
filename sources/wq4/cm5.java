package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class cm5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396564d;

    /* renamed from: e, reason: collision with root package name */
    public String f396565e;

    /* renamed from: f, reason: collision with root package name */
    public String f396566f;

    /* renamed from: g, reason: collision with root package name */
    public int f396567g;

    /* renamed from: h, reason: collision with root package name */
    public String f396568h;

    /* renamed from: i, reason: collision with root package name */
    public int f396569i;

    /* renamed from: m, reason: collision with root package name */
    public int f396570m;

    /* renamed from: n, reason: collision with root package name */
    public long f396571n;

    /* renamed from: o, reason: collision with root package name */
    public String f396572o;

    /* renamed from: p, reason: collision with root package name */
    public String f396573p;

    /* renamed from: q, reason: collision with root package name */
    public int f396574q;

    /* renamed from: r, reason: collision with root package name */
    public String f396575r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cm5)) {
            return false;
        }
        cm5 cm5Var = (cm5) fVar;
        return oy0.f.a(this.BaseResponse, cm5Var.BaseResponse) && oy0.f.a(this.f396564d, cm5Var.f396564d) && oy0.f.a(this.f396565e, cm5Var.f396565e) && oy0.f.a(this.f396566f, cm5Var.f396566f) && oy0.f.a(Integer.valueOf(this.f396567g), Integer.valueOf(cm5Var.f396567g)) && oy0.f.a(this.f396568h, cm5Var.f396568h) && oy0.f.a(Integer.valueOf(this.f396569i), Integer.valueOf(cm5Var.f396569i)) && oy0.f.a(Integer.valueOf(this.f396570m), Integer.valueOf(cm5Var.f396570m)) && oy0.f.a(Long.valueOf(this.f396571n), Long.valueOf(cm5Var.f396571n)) && oy0.f.a(this.f396572o, cm5Var.f396572o) && oy0.f.a(this.f396573p, cm5Var.f396573p) && oy0.f.a(Integer.valueOf(this.f396574q), Integer.valueOf(cm5Var.f396574q)) && oy0.f.a(this.f396575r, cm5Var.f396575r);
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
            String str = this.f396564d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396565e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396566f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f396567g);
            String str4 = this.f396568h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f396569i);
            aVar.e(8, this.f396570m);
            aVar.h(9, this.f396571n);
            String str5 = this.f396572o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f396573p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f396574q);
            String str7 = this.f396575r;
            if (str7 == null) {
                return 0;
            }
            aVar.j(13, str7);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str8 = this.f396564d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f396565e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f396566f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            int iE = i17 + gl5.a.e(5, this.f396567g);
            String str11 = this.f396568h;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            int iE2 = iE + gl5.a.e(7, this.f396569i) + gl5.a.e(8, this.f396570m) + gl5.a.h(9, this.f396571n);
            String str12 = this.f396572o;
            if (str12 != null) {
                iE2 += gl5.a.j(10, str12);
            }
            String str13 = this.f396573p;
            if (str13 != null) {
                iE2 += gl5.a.j(11, str13);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f396574q);
            String str14 = this.f396575r;
            return str14 != null ? iE3 + gl5.a.j(13, str14) : iE3;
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
        cm5 cm5Var = (cm5) objArr[1];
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
                    cm5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                cm5Var.f396564d = aVar3.k(iIntValue);
                return 0;
            case 3:
                cm5Var.f396565e = aVar3.k(iIntValue);
                return 0;
            case 4:
                cm5Var.f396566f = aVar3.k(iIntValue);
                return 0;
            case 5:
                cm5Var.f396567g = aVar3.g(iIntValue);
                return 0;
            case 6:
                cm5Var.f396568h = aVar3.k(iIntValue);
                return 0;
            case 7:
                cm5Var.f396569i = aVar3.g(iIntValue);
                return 0;
            case 8:
                cm5Var.f396570m = aVar3.g(iIntValue);
                return 0;
            case 9:
                cm5Var.f396571n = aVar3.i(iIntValue);
                return 0;
            case 10:
                cm5Var.f396572o = aVar3.k(iIntValue);
                return 0;
            case 11:
                cm5Var.f396573p = aVar3.k(iIntValue);
                return 0;
            case 12:
                cm5Var.f396574q = aVar3.g(iIntValue);
                return 0;
            case 13:
                cm5Var.f396575r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
