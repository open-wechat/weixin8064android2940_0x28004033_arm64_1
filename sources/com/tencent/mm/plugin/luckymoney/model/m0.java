package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes10.dex */
public class m0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f136785d;

    /* renamed from: e, reason: collision with root package name */
    public String f136786e;

    /* renamed from: f, reason: collision with root package name */
    public String f136787f;

    /* renamed from: g, reason: collision with root package name */
    public int f136788g;

    /* renamed from: h, reason: collision with root package name */
    public String f136789h;

    /* renamed from: i, reason: collision with root package name */
    public String f136790i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f136785d), Boolean.valueOf(m0Var.f136785d)) && oy0.f.a(this.f136786e, m0Var.f136786e) && oy0.f.a(this.f136787f, m0Var.f136787f) && oy0.f.a(Integer.valueOf(this.f136788g), Integer.valueOf(m0Var.f136788g)) && oy0.f.a(this.f136789h, m0Var.f136789h) && oy0.f.a(this.f136790i, m0Var.f136790i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f136785d);
            String str = this.f136786e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f136787f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f136788g);
            String str3 = this.f136789h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f136790i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f136785d) + 0;
            String str5 = this.f136786e;
            if (str5 != null) {
                iA += gl5.a.j(2, str5);
            }
            String str6 = this.f136787f;
            if (str6 != null) {
                iA += gl5.a.j(3, str6);
            }
            int iE = iA + gl5.a.e(4, this.f136788g);
            String str7 = this.f136789h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f136790i;
            return str8 != null ? iE + gl5.a.j(6, str8) : iE;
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
        m0 m0Var = (m0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                m0Var.f136785d = aVar3.c(iIntValue);
                return 0;
            case 2:
                m0Var.f136786e = aVar3.k(iIntValue);
                return 0;
            case 3:
                m0Var.f136787f = aVar3.k(iIntValue);
                return 0;
            case 4:
                m0Var.f136788g = aVar3.g(iIntValue);
                return 0;
            case 5:
                m0Var.f136789h = aVar3.k(iIntValue);
                return 0;
            case 6:
                m0Var.f136790i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
