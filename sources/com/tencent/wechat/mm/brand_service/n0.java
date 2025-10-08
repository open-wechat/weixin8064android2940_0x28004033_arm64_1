package com.tencent.wechat.mm.brand_service;

/* loaded from: classes4.dex */
public class n0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f203963d;

    /* renamed from: e, reason: collision with root package name */
    public String f203964e;

    /* renamed from: f, reason: collision with root package name */
    public String f203965f;

    /* renamed from: g, reason: collision with root package name */
    public String f203966g;

    /* renamed from: h, reason: collision with root package name */
    public int f203967h;

    /* renamed from: i, reason: collision with root package name */
    public int f203968i;

    /* renamed from: m, reason: collision with root package name */
    public int f203969m;

    static {
        new n0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n0 parseFrom(byte[] bArr) {
        return (n0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) fVar;
        return oy0.f.a(Integer.valueOf(this.f203963d), Integer.valueOf(n0Var.f203963d)) && oy0.f.a(this.f203964e, n0Var.f203964e) && oy0.f.a(this.f203965f, n0Var.f203965f) && oy0.f.a(this.f203966g, n0Var.f203966g) && oy0.f.a(Integer.valueOf(this.f203967h), Integer.valueOf(n0Var.f203967h)) && oy0.f.a(Integer.valueOf(this.f203968i), Integer.valueOf(n0Var.f203968i)) && oy0.f.a(Integer.valueOf(this.f203969m), Integer.valueOf(n0Var.f203969m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203963d);
            String str = this.f203964e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203965f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f203966g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f203967h);
            aVar.e(6, this.f203968i);
            aVar.e(7, this.f203969m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203963d) + 0;
            String str4 = this.f203964e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f203965f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f203966g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            return iE + gl5.a.e(5, this.f203967h) + gl5.a.e(6, this.f203968i) + gl5.a.e(7, this.f203969m);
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
        switch (iIntValue) {
            case 1:
                this.f203963d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203964e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203965f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203966g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203967h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203968i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203969m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
