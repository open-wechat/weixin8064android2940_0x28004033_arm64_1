package wq4;

/* loaded from: classes4.dex */
public class jn3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402566d;

    /* renamed from: e, reason: collision with root package name */
    public long f402567e;

    /* renamed from: f, reason: collision with root package name */
    public int f402568f;

    /* renamed from: g, reason: collision with root package name */
    public long f402569g;

    /* renamed from: h, reason: collision with root package name */
    public long f402570h;

    /* renamed from: i, reason: collision with root package name */
    public String f402571i;

    /* renamed from: m, reason: collision with root package name */
    public String f402572m;

    /* renamed from: n, reason: collision with root package name */
    public int f402573n;

    /* renamed from: o, reason: collision with root package name */
    public String f402574o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jn3)) {
            return false;
        }
        jn3 jn3Var = (jn3) fVar;
        return oy0.f.a(this.f402566d, jn3Var.f402566d) && oy0.f.a(Long.valueOf(this.f402567e), Long.valueOf(jn3Var.f402567e)) && oy0.f.a(Integer.valueOf(this.f402568f), Integer.valueOf(jn3Var.f402568f)) && oy0.f.a(Long.valueOf(this.f402569g), Long.valueOf(jn3Var.f402569g)) && oy0.f.a(Long.valueOf(this.f402570h), Long.valueOf(jn3Var.f402570h)) && oy0.f.a(this.f402571i, jn3Var.f402571i) && oy0.f.a(this.f402572m, jn3Var.f402572m) && oy0.f.a(Integer.valueOf(this.f402573n), Integer.valueOf(jn3Var.f402573n)) && oy0.f.a(this.f402574o, jn3Var.f402574o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402566d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f402567e);
            aVar.e(3, this.f402568f);
            aVar.h(4, this.f402569g);
            aVar.h(5, this.f402570h);
            String str2 = this.f402571i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f402572m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f402573n);
            String str4 = this.f402574o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f402566d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.h(2, this.f402567e) + gl5.a.e(3, this.f402568f) + gl5.a.h(4, this.f402569g) + gl5.a.h(5, this.f402570h);
            String str6 = this.f402571i;
            if (str6 != null) {
                iJ += gl5.a.j(6, str6);
            }
            String str7 = this.f402572m;
            if (str7 != null) {
                iJ += gl5.a.j(7, str7);
            }
            int iE = iJ + gl5.a.e(8, this.f402573n);
            String str8 = this.f402574o;
            return str8 != null ? iE + gl5.a.j(9, str8) : iE;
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
        jn3 jn3Var = (jn3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jn3Var.f402566d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jn3Var.f402567e = aVar3.i(iIntValue);
                return 0;
            case 3:
                jn3Var.f402568f = aVar3.g(iIntValue);
                return 0;
            case 4:
                jn3Var.f402569g = aVar3.i(iIntValue);
                return 0;
            case 5:
                jn3Var.f402570h = aVar3.i(iIntValue);
                return 0;
            case 6:
                jn3Var.f402571i = aVar3.k(iIntValue);
                return 0;
            case 7:
                jn3Var.f402572m = aVar3.k(iIntValue);
                return 0;
            case 8:
                jn3Var.f402573n = aVar3.g(iIntValue);
                return 0;
            case 9:
                jn3Var.f402574o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
