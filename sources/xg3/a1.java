package xg3;

/* loaded from: classes7.dex */
public class a1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f423386d;

    /* renamed from: e, reason: collision with root package name */
    public String f423387e;

    /* renamed from: f, reason: collision with root package name */
    public int f423388f;

    /* renamed from: g, reason: collision with root package name */
    public String f423389g;

    /* renamed from: h, reason: collision with root package name */
    public String f423390h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) fVar;
        return oy0.f.a(Long.valueOf(this.f423386d), Long.valueOf(a1Var.f423386d)) && oy0.f.a(this.f423387e, a1Var.f423387e) && oy0.f.a(Integer.valueOf(this.f423388f), Integer.valueOf(a1Var.f423388f)) && oy0.f.a(this.f423389g, a1Var.f423389g) && oy0.f.a(this.f423390h, a1Var.f423390h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f423386d);
            String str = this.f423387e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f423388f);
            String str2 = this.f423389g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f423390h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f423386d) + 0;
            String str4 = this.f423387e;
            if (str4 != null) {
                iH += gl5.a.j(2, str4);
            }
            int iE = iH + gl5.a.e(3, this.f423388f);
            String str5 = this.f423389g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f423390h;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        a1 a1Var = (a1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a1Var.f423386d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a1Var.f423387e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a1Var.f423388f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a1Var.f423389g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        a1Var.f423390h = aVar3.k(iIntValue);
        return 0;
    }
}
