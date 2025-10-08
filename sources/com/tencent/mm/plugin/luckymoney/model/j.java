package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes7.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f136705d;

    /* renamed from: e, reason: collision with root package name */
    public String f136706e;

    /* renamed from: f, reason: collision with root package name */
    public String f136707f;

    /* renamed from: g, reason: collision with root package name */
    public int f136708g;

    /* renamed from: h, reason: collision with root package name */
    public String f136709h;

    /* renamed from: i, reason: collision with root package name */
    public int f136710i;

    /* renamed from: m, reason: collision with root package name */
    public int f136711m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.f136705d, jVar.f136705d) && oy0.f.a(this.f136706e, jVar.f136706e) && oy0.f.a(this.f136707f, jVar.f136707f) && oy0.f.a(Integer.valueOf(this.f136708g), Integer.valueOf(jVar.f136708g)) && oy0.f.a(this.f136709h, jVar.f136709h) && oy0.f.a(Integer.valueOf(this.f136710i), Integer.valueOf(jVar.f136710i)) && oy0.f.a(Integer.valueOf(this.f136711m), Integer.valueOf(jVar.f136711m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f136705d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f136706e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f136707f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f136708g);
            String str4 = this.f136709h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f136710i);
            aVar.e(7, this.f136711m);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f136705d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f136706e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f136707f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f136708g);
            String str8 = this.f136709h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            return iE + gl5.a.e(6, this.f136710i) + gl5.a.e(7, this.f136711m);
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jVar.f136705d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jVar.f136706e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jVar.f136707f = aVar3.k(iIntValue);
                return 0;
            case 4:
                jVar.f136708g = aVar3.g(iIntValue);
                return 0;
            case 5:
                jVar.f136709h = aVar3.k(iIntValue);
                return 0;
            case 6:
                jVar.f136710i = aVar3.g(iIntValue);
                return 0;
            case 7:
                jVar.f136711m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
