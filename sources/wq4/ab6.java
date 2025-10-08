package wq4;

/* loaded from: classes7.dex */
public class ab6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394608d;

    /* renamed from: e, reason: collision with root package name */
    public String f394609e;

    /* renamed from: f, reason: collision with root package name */
    public String f394610f;

    /* renamed from: g, reason: collision with root package name */
    public int f394611g;

    /* renamed from: h, reason: collision with root package name */
    public long f394612h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ab6)) {
            return false;
        }
        ab6 ab6Var = (ab6) fVar;
        return oy0.f.a(Integer.valueOf(this.f394608d), Integer.valueOf(ab6Var.f394608d)) && oy0.f.a(this.f394609e, ab6Var.f394609e) && oy0.f.a(this.f394610f, ab6Var.f394610f) && oy0.f.a(Integer.valueOf(this.f394611g), Integer.valueOf(ab6Var.f394611g)) && oy0.f.a(Long.valueOf(this.f394612h), Long.valueOf(ab6Var.f394612h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394608d);
            String str = this.f394609e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394610f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f394611g);
            aVar.h(5, this.f394612h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394608d) + 0;
            String str3 = this.f394609e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f394610f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.e(4, this.f394611g) + gl5.a.h(5, this.f394612h);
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
        ab6 ab6Var = (ab6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ab6Var.f394608d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ab6Var.f394609e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ab6Var.f394610f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ab6Var.f394611g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        ab6Var.f394612h = aVar3.i(iIntValue);
        return 0;
    }
}
