package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes10.dex */
public class b6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f136537d;

    /* renamed from: e, reason: collision with root package name */
    public String f136538e;

    /* renamed from: f, reason: collision with root package name */
    public String f136539f;

    /* renamed from: g, reason: collision with root package name */
    public String f136540g;

    /* renamed from: h, reason: collision with root package name */
    public int f136541h;

    /* renamed from: i, reason: collision with root package name */
    public String f136542i;

    /* renamed from: m, reason: collision with root package name */
    public int f136543m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b6)) {
            return false;
        }
        b6 b6Var = (b6) fVar;
        return oy0.f.a(Integer.valueOf(this.f136537d), Integer.valueOf(b6Var.f136537d)) && oy0.f.a(this.f136538e, b6Var.f136538e) && oy0.f.a(this.f136539f, b6Var.f136539f) && oy0.f.a(this.f136540g, b6Var.f136540g) && oy0.f.a(Integer.valueOf(this.f136541h), Integer.valueOf(b6Var.f136541h)) && oy0.f.a(this.f136542i, b6Var.f136542i) && oy0.f.a(Integer.valueOf(this.f136543m), Integer.valueOf(b6Var.f136543m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f136537d);
            String str = this.f136538e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f136539f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f136540g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f136541h);
            String str4 = this.f136542i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f136543m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f136537d) + 0;
            String str5 = this.f136538e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f136539f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f136540g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            int iE2 = iE + gl5.a.e(5, this.f136541h);
            String str8 = this.f136542i;
            if (str8 != null) {
                iE2 += gl5.a.j(6, str8);
            }
            return iE2 + gl5.a.e(7, this.f136543m);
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
        b6 b6Var = (b6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b6Var.f136537d = aVar3.g(iIntValue);
                return 0;
            case 2:
                b6Var.f136538e = aVar3.k(iIntValue);
                return 0;
            case 3:
                b6Var.f136539f = aVar3.k(iIntValue);
                return 0;
            case 4:
                b6Var.f136540g = aVar3.k(iIntValue);
                return 0;
            case 5:
                b6Var.f136541h = aVar3.g(iIntValue);
                return 0;
            case 6:
                b6Var.f136542i = aVar3.k(iIntValue);
                return 0;
            case 7:
                b6Var.f136543m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
