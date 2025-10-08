package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class t0 extends com.tencent.mm.protobuf.f {

    /* renamed from: o */
    public static final t0 f202591o = new t0();

    /* renamed from: d */
    public int f202592d = 0;

    /* renamed from: e */
    public String f202593e = "";

    /* renamed from: f */
    public String f202594f = "";

    /* renamed from: g */
    public String f202595g = "";

    /* renamed from: h */
    public String f202596h = "";

    /* renamed from: i */
    public String f202597i = "";

    /* renamed from: m */
    public String f202598m = "";

    /* renamed from: n */
    public boolean f202599n = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) fVar;
        return oy0.f.a(Integer.valueOf(this.f202592d), Integer.valueOf(t0Var.f202592d)) && oy0.f.a(this.f202593e, t0Var.f202593e) && oy0.f.a(this.f202594f, t0Var.f202594f) && oy0.f.a(this.f202595g, t0Var.f202595g) && oy0.f.a(this.f202596h, t0Var.f202596h) && oy0.f.a(this.f202597i, t0Var.f202597i) && oy0.f.a(this.f202598m, t0Var.f202598m) && oy0.f.a(Boolean.valueOf(this.f202599n), Boolean.valueOf(t0Var.f202599n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f202592d);
            String str = this.f202593e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f202594f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f202595g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f202596h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f202597i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f202598m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.a(8, this.f202599n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f202592d) + 0;
            String str7 = this.f202593e;
            if (str7 != null) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f202594f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f202595g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f202596h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f202597i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f202598m;
            if (str12 != null) {
                iE += gl5.a.j(7, str12);
            }
            return iE + gl5.a.a(8, this.f202599n);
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
                this.f202592d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f202593e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f202594f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f202595g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f202596h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f202597i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f202598m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f202599n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (t0) super.parseFrom(bArr);
    }
}
