package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ao6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f394956d;

    /* renamed from: e, reason: collision with root package name */
    public int f394957e;

    /* renamed from: f, reason: collision with root package name */
    public String f394958f;

    /* renamed from: g, reason: collision with root package name */
    public int f394959g;

    /* renamed from: h, reason: collision with root package name */
    public int f394960h;

    /* renamed from: i, reason: collision with root package name */
    public int f394961i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394962m;

    /* renamed from: n, reason: collision with root package name */
    public int f394963n;

    /* renamed from: o, reason: collision with root package name */
    public int f394964o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f394965p;

    /* renamed from: q, reason: collision with root package name */
    public String f394966q;

    /* renamed from: r, reason: collision with root package name */
    public String f394967r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ao6)) {
            return false;
        }
        ao6 ao6Var = (ao6) fVar;
        return oy0.f.a(this.BaseResponse, ao6Var.BaseResponse) && oy0.f.a(this.f394956d, ao6Var.f394956d) && oy0.f.a(Integer.valueOf(this.f394957e), Integer.valueOf(ao6Var.f394957e)) && oy0.f.a(this.f394958f, ao6Var.f394958f) && oy0.f.a(Integer.valueOf(this.f394959g), Integer.valueOf(ao6Var.f394959g)) && oy0.f.a(Integer.valueOf(this.f394960h), Integer.valueOf(ao6Var.f394960h)) && oy0.f.a(Integer.valueOf(this.f394961i), Integer.valueOf(ao6Var.f394961i)) && oy0.f.a(this.f394962m, ao6Var.f394962m) && oy0.f.a(Integer.valueOf(this.f394963n), Integer.valueOf(ao6Var.f394963n)) && oy0.f.a(Integer.valueOf(this.f394964o), Integer.valueOf(ao6Var.f394964o)) && oy0.f.a(Boolean.valueOf(this.f394965p), Boolean.valueOf(ao6Var.f394965p)) && oy0.f.a(this.f394966q, ao6Var.f394966q) && oy0.f.a(this.f394967r, ao6Var.f394967r);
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
            String str = this.f394956d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f394957e);
            String str2 = this.f394958f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f394959g);
            aVar.e(6, this.f394960h);
            aVar.e(7, this.f394961i);
            com.tencent.mm.protobuf.g gVar = this.f394962m;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            aVar.e(100, this.f394963n);
            aVar.e(101, this.f394964o);
            aVar.a(200, this.f394965p);
            String str3 = this.f394966q;
            if (str3 != null) {
                aVar.j(201, str3);
            }
            String str4 = this.f394967r;
            if (str4 == null) {
                return 0;
            }
            aVar.j(202, str4);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f394956d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f394957e);
            String str6 = this.f394958f;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            int iE2 = iE + gl5.a.e(5, this.f394959g) + gl5.a.e(6, this.f394960h) + gl5.a.e(7, this.f394961i);
            com.tencent.mm.protobuf.g gVar2 = this.f394962m;
            if (gVar2 != null) {
                iE2 += gl5.a.b(8, gVar2);
            }
            int iE3 = iE2 + gl5.a.e(100, this.f394963n) + gl5.a.e(101, this.f394964o) + gl5.a.a(200, this.f394965p);
            String str7 = this.f394966q;
            if (str7 != null) {
                iE3 += gl5.a.j(201, str7);
            }
            String str8 = this.f394967r;
            return str8 != null ? iE3 + gl5.a.j(202, str8) : iE3;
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
        ao6 ao6Var = (ao6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            ao6Var.f394963n = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 101) {
            ao6Var.f394964o = aVar3.g(iIntValue);
            return 0;
        }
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
                    ao6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ao6Var.f394956d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ao6Var.f394957e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ao6Var.f394958f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ao6Var.f394959g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ao6Var.f394960h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ao6Var.f394961i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ao6Var.f394962m = aVar3.d(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 200:
                        ao6Var.f394965p = aVar3.c(iIntValue);
                        return 0;
                    case 201:
                        ao6Var.f394966q = aVar3.k(iIntValue);
                        return 0;
                    case 202:
                        ao6Var.f394967r = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
