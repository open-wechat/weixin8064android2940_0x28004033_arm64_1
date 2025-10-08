package com.tencent.wechat.mm.brand_service;

/* loaded from: classes2.dex */
public class d1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203733d;

    /* renamed from: e, reason: collision with root package name */
    public String f203734e;

    /* renamed from: f, reason: collision with root package name */
    public String f203735f;

    /* renamed from: g, reason: collision with root package name */
    public String f203736g;

    /* renamed from: h, reason: collision with root package name */
    public int f203737h;

    static {
        new d1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d1 parseFrom(byte[] bArr) {
        return (d1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) fVar;
        return oy0.f.a(this.f203733d, d1Var.f203733d) && oy0.f.a(this.f203734e, d1Var.f203734e) && oy0.f.a(this.f203735f, d1Var.f203735f) && oy0.f.a(this.f203736g, d1Var.f203736g) && oy0.f.a(Integer.valueOf(this.f203737h), Integer.valueOf(d1Var.f203737h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203733d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203734e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203735f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203736g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f203737h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f203733d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f203734e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f203735f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f203736g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f203737h);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f203733d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203734e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203735f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203736g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f203737h = aVar3.g(iIntValue);
        return 0;
    }
}
