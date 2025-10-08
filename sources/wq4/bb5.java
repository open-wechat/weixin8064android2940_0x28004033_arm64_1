package wq4;

/* loaded from: classes10.dex */
public class bb5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395436d;

    /* renamed from: e, reason: collision with root package name */
    public String f395437e;

    /* renamed from: f, reason: collision with root package name */
    public String f395438f;

    /* renamed from: g, reason: collision with root package name */
    public String f395439g;

    /* renamed from: h, reason: collision with root package name */
    public String f395440h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bb5)) {
            return false;
        }
        bb5 bb5Var = (bb5) fVar;
        return oy0.f.a(Integer.valueOf(this.f395436d), Integer.valueOf(bb5Var.f395436d)) && oy0.f.a(this.f395437e, bb5Var.f395437e) && oy0.f.a(this.f395438f, bb5Var.f395438f) && oy0.f.a(this.f395439g, bb5Var.f395439g) && oy0.f.a(this.f395440h, bb5Var.f395440h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395436d);
            String str = this.f395437e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395438f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f395439g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f395440h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395436d) + 0;
            String str5 = this.f395437e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f395438f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f395439g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f395440h;
            return str8 != null ? iE + gl5.a.j(5, str8) : iE;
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
        bb5 bb5Var = (bb5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bb5Var.f395436d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bb5Var.f395437e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bb5Var.f395438f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            bb5Var.f395439g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        bb5Var.f395440h = aVar3.k(iIntValue);
        return 0;
    }
}
