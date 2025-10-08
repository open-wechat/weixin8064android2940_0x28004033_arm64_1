package wq4;

/* loaded from: classes2.dex */
public class a27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394384d;

    /* renamed from: e, reason: collision with root package name */
    public String f394385e;

    /* renamed from: f, reason: collision with root package name */
    public String f394386f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f394387g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a27)) {
            return false;
        }
        a27 a27Var = (a27) fVar;
        return oy0.f.a(Integer.valueOf(this.f394384d), Integer.valueOf(a27Var.f394384d)) && oy0.f.a(this.f394385e, a27Var.f394385e) && oy0.f.a(this.f394386f, a27Var.f394386f) && oy0.f.a(Boolean.valueOf(this.f394387g), Boolean.valueOf(a27Var.f394387g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394384d);
            String str = this.f394385e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394386f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f394387g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394384d) + 0;
            String str3 = this.f394385e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f394386f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.a(4, this.f394387g);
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
        a27 a27Var = (a27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a27Var.f394384d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a27Var.f394385e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a27Var.f394386f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        a27Var.f394387g = aVar3.c(iIntValue);
        return 0;
    }
}
