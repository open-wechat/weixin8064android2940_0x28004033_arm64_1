package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class k0 extends com.tencent.mm.protobuf.f {

    /* renamed from: n, reason: collision with root package name */
    public static final k0 f203266n = new k0();

    /* renamed from: d, reason: collision with root package name */
    public int f203267d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203268e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203269f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f203270g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203271h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203272i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f203273m = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k0 parseFrom(byte[] bArr) {
        return (k0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) fVar;
        return oy0.f.a(Integer.valueOf(this.f203267d), Integer.valueOf(k0Var.f203267d)) && oy0.f.a(Integer.valueOf(this.f203268e), Integer.valueOf(k0Var.f203268e)) && oy0.f.a(Integer.valueOf(this.f203269f), Integer.valueOf(k0Var.f203269f)) && oy0.f.a(this.f203270g, k0Var.f203270g) && oy0.f.a(this.f203271h, k0Var.f203271h) && oy0.f.a(this.f203272i, k0Var.f203272i) && oy0.f.a(this.f203273m, k0Var.f203273m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203267d);
            aVar.e(2, this.f203268e);
            aVar.e(3, this.f203269f);
            String str = this.f203270g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f203271h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f203272i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f203273m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203267d) + 0 + gl5.a.e(2, this.f203268e) + gl5.a.e(3, this.f203269f);
            String str5 = this.f203270g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f203271h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            String str7 = this.f203272i;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f203273m;
            return str8 != null ? iE + gl5.a.j(7, str8) : iE;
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
                this.f203267d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203268e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203269f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203270g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203271h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203272i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203273m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
