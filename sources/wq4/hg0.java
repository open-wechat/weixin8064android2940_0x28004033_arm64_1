package wq4;

/* loaded from: classes4.dex */
public class hg0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400772d;

    /* renamed from: e, reason: collision with root package name */
    public String f400773e;

    /* renamed from: f, reason: collision with root package name */
    public String f400774f;

    /* renamed from: g, reason: collision with root package name */
    public String f400775g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hg0)) {
            return false;
        }
        hg0 hg0Var = (hg0) fVar;
        return oy0.f.a(Integer.valueOf(this.f400772d), Integer.valueOf(hg0Var.f400772d)) && oy0.f.a(this.f400773e, hg0Var.f400773e) && oy0.f.a(this.f400774f, hg0Var.f400774f) && oy0.f.a(this.f400775g, hg0Var.f400775g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400772d);
            String str = this.f400773e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400774f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f400775g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400772d) + 0;
            String str4 = this.f400773e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f400774f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f400775g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        hg0 hg0Var = (hg0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hg0Var.f400772d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hg0Var.f400773e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hg0Var.f400774f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        hg0Var.f400775g = aVar3.k(iIntValue);
        return 0;
    }
}
