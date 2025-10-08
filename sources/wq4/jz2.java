package wq4;

/* loaded from: classes8.dex */
public class jz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f402755d;

    /* renamed from: e, reason: collision with root package name */
    public int f402756e;

    /* renamed from: f, reason: collision with root package name */
    public int f402757f;

    /* renamed from: g, reason: collision with root package name */
    public int f402758g;

    /* renamed from: h, reason: collision with root package name */
    public String f402759h;

    /* renamed from: i, reason: collision with root package name */
    public int f402760i;

    /* renamed from: m, reason: collision with root package name */
    public String f402761m;

    /* renamed from: n, reason: collision with root package name */
    public String f402762n;

    /* renamed from: o, reason: collision with root package name */
    public long f402763o;

    /* renamed from: p, reason: collision with root package name */
    public String f402764p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jz2)) {
            return false;
        }
        jz2 jz2Var = (jz2) fVar;
        return oy0.f.a(Long.valueOf(this.f402755d), Long.valueOf(jz2Var.f402755d)) && oy0.f.a(Integer.valueOf(this.f402756e), Integer.valueOf(jz2Var.f402756e)) && oy0.f.a(Integer.valueOf(this.f402757f), Integer.valueOf(jz2Var.f402757f)) && oy0.f.a(Integer.valueOf(this.f402758g), Integer.valueOf(jz2Var.f402758g)) && oy0.f.a(this.f402759h, jz2Var.f402759h) && oy0.f.a(Integer.valueOf(this.f402760i), Integer.valueOf(jz2Var.f402760i)) && oy0.f.a(this.f402761m, jz2Var.f402761m) && oy0.f.a(this.f402762n, jz2Var.f402762n) && oy0.f.a(Long.valueOf(this.f402763o), Long.valueOf(jz2Var.f402763o)) && oy0.f.a(this.f402764p, jz2Var.f402764p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f402755d);
            aVar.e(2, this.f402756e);
            aVar.e(5, this.f402757f);
            aVar.e(6, this.f402758g);
            String str = this.f402759h;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.e(8, this.f402760i);
            String str2 = this.f402761m;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            String str3 = this.f402762n;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.h(11, this.f402763o);
            String str4 = this.f402764p;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f402755d) + 0 + gl5.a.e(2, this.f402756e) + gl5.a.e(5, this.f402757f) + gl5.a.e(6, this.f402758g);
            String str5 = this.f402759h;
            if (str5 != null) {
                iH += gl5.a.j(7, str5);
            }
            int iE = iH + gl5.a.e(8, this.f402760i);
            String str6 = this.f402761m;
            if (str6 != null) {
                iE += gl5.a.j(9, str6);
            }
            String str7 = this.f402762n;
            if (str7 != null) {
                iE += gl5.a.j(10, str7);
            }
            int iH2 = iE + gl5.a.h(11, this.f402763o);
            String str8 = this.f402764p;
            return str8 != null ? iH2 + gl5.a.j(12, str8) : iH2;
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
        jz2 jz2Var = (jz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jz2Var.f402755d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            jz2Var.f402756e = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 5:
                jz2Var.f402757f = aVar3.g(iIntValue);
                return 0;
            case 6:
                jz2Var.f402758g = aVar3.g(iIntValue);
                return 0;
            case 7:
                jz2Var.f402759h = aVar3.k(iIntValue);
                return 0;
            case 8:
                jz2Var.f402760i = aVar3.g(iIntValue);
                return 0;
            case 9:
                jz2Var.f402761m = aVar3.k(iIntValue);
                return 0;
            case 10:
                jz2Var.f402762n = aVar3.k(iIntValue);
                return 0;
            case 11:
                jz2Var.f402763o = aVar3.i(iIntValue);
                return 0;
            case 12:
                jz2Var.f402764p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
