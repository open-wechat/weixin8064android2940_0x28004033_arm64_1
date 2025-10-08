package wq4;

/* loaded from: classes12.dex */
public class eq6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398409d;

    /* renamed from: e, reason: collision with root package name */
    public int f398410e;

    /* renamed from: f, reason: collision with root package name */
    public int f398411f;

    /* renamed from: g, reason: collision with root package name */
    public String f398412g;

    /* renamed from: h, reason: collision with root package name */
    public String f398413h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eq6)) {
            return false;
        }
        eq6 eq6Var = (eq6) fVar;
        return oy0.f.a(Integer.valueOf(this.f398409d), Integer.valueOf(eq6Var.f398409d)) && oy0.f.a(Integer.valueOf(this.f398410e), Integer.valueOf(eq6Var.f398410e)) && oy0.f.a(Integer.valueOf(this.f398411f), Integer.valueOf(eq6Var.f398411f)) && oy0.f.a(this.f398412g, eq6Var.f398412g) && oy0.f.a(this.f398413h, eq6Var.f398413h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398409d);
            aVar.e(2, this.f398410e);
            aVar.e(3, this.f398411f);
            String str = this.f398412g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f398413h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398409d) + 0 + gl5.a.e(2, this.f398410e) + gl5.a.e(3, this.f398411f);
            String str3 = this.f398412g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f398413h;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
        eq6 eq6Var = (eq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eq6Var.f398409d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eq6Var.f398410e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eq6Var.f398411f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            eq6Var.f398412g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        eq6Var.f398413h = aVar3.k(iIntValue);
        return 0;
    }
}
