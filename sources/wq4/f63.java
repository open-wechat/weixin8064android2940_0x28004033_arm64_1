package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f63 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398820d;

    /* renamed from: e, reason: collision with root package name */
    public String f398821e;

    /* renamed from: f, reason: collision with root package name */
    public String f398822f;

    /* renamed from: g, reason: collision with root package name */
    public String f398823g;

    /* renamed from: h, reason: collision with root package name */
    public float f398824h;

    /* renamed from: i, reason: collision with root package name */
    public String f398825i;

    /* renamed from: m, reason: collision with root package name */
    public String f398826m;

    /* renamed from: n, reason: collision with root package name */
    public String f398827n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398828o;

    /* renamed from: p, reason: collision with root package name */
    public long f398829p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f63)) {
            return false;
        }
        f63 f63Var = (f63) fVar;
        return oy0.f.a(this.BaseResponse, f63Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f398820d), Integer.valueOf(f63Var.f398820d)) && oy0.f.a(this.f398821e, f63Var.f398821e) && oy0.f.a(this.f398822f, f63Var.f398822f) && oy0.f.a(this.f398823g, f63Var.f398823g) && oy0.f.a(Float.valueOf(this.f398824h), Float.valueOf(f63Var.f398824h)) && oy0.f.a(this.f398825i, f63Var.f398825i) && oy0.f.a(this.f398826m, f63Var.f398826m) && oy0.f.a(this.f398827n, f63Var.f398827n) && oy0.f.a(this.f398828o, f63Var.f398828o) && oy0.f.a(Long.valueOf(this.f398829p), Long.valueOf(f63Var.f398829p));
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
            aVar.e(2, this.f398820d);
            String str = this.f398821e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f398822f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f398823g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.d(6, this.f398824h);
            String str4 = this.f398825i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f398826m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f398827n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            com.tencent.mm.protobuf.g gVar = this.f398828o;
            if (gVar != null) {
                aVar.b(10, gVar);
            }
            aVar.h(11, this.f398829p);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398820d);
            String str7 = this.f398821e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f398822f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f398823g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            int iD = i17 + gl5.a.d(6, this.f398824h);
            String str10 = this.f398825i;
            if (str10 != null) {
                iD += gl5.a.j(7, str10);
            }
            String str11 = this.f398826m;
            if (str11 != null) {
                iD += gl5.a.j(8, str11);
            }
            String str12 = this.f398827n;
            if (str12 != null) {
                iD += gl5.a.j(9, str12);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f398828o;
            if (gVar2 != null) {
                iD += gl5.a.b(10, gVar2);
            }
            return iD + gl5.a.h(11, this.f398829p);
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
        f63 f63Var = (f63) objArr[1];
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
                    f63Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                f63Var.f398820d = aVar3.g(iIntValue);
                return 0;
            case 3:
                f63Var.f398821e = aVar3.k(iIntValue);
                return 0;
            case 4:
                f63Var.f398822f = aVar3.k(iIntValue);
                return 0;
            case 5:
                f63Var.f398823g = aVar3.k(iIntValue);
                return 0;
            case 6:
                f63Var.f398824h = aVar3.f(iIntValue);
                return 0;
            case 7:
                f63Var.f398825i = aVar3.k(iIntValue);
                return 0;
            case 8:
                f63Var.f398826m = aVar3.k(iIntValue);
                return 0;
            case 9:
                f63Var.f398827n = aVar3.k(iIntValue);
                return 0;
            case 10:
                f63Var.f398828o = aVar3.d(iIntValue);
                return 0;
            case 11:
                f63Var.f398829p = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
