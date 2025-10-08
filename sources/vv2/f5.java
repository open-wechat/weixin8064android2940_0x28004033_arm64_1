package vv2;

/* loaded from: classes8.dex */
public class f5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386394d;

    /* renamed from: e, reason: collision with root package name */
    public String f386395e;

    /* renamed from: f, reason: collision with root package name */
    public String f386396f;

    /* renamed from: g, reason: collision with root package name */
    public int f386397g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f5)) {
            return false;
        }
        f5 f5Var = (f5) fVar;
        return oy0.f.a(this.f386394d, f5Var.f386394d) && oy0.f.a(this.f386395e, f5Var.f386395e) && oy0.f.a(this.f386396f, f5Var.f386396f) && oy0.f.a(Integer.valueOf(this.f386397g), Integer.valueOf(f5Var.f386397g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386394d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386395e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386396f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f386397g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386394d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f386395e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f386396f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f386397g);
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
        f5 f5Var = (f5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f5Var.f386394d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            f5Var.f386395e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            f5Var.f386396f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        f5Var.f386397g = aVar3.g(iIntValue);
        return 0;
    }
}
