package wq4;

/* loaded from: classes7.dex */
public class ry6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409396d;

    /* renamed from: e, reason: collision with root package name */
    public String f409397e;

    /* renamed from: f, reason: collision with root package name */
    public int f409398f;

    /* renamed from: g, reason: collision with root package name */
    public int f409399g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ry6)) {
            return false;
        }
        ry6 ry6Var = (ry6) fVar;
        return oy0.f.a(this.f409396d, ry6Var.f409396d) && oy0.f.a(this.f409397e, ry6Var.f409397e) && oy0.f.a(Integer.valueOf(this.f409398f), Integer.valueOf(ry6Var.f409398f)) && oy0.f.a(Integer.valueOf(this.f409399g), Integer.valueOf(ry6Var.f409399g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409396d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409397e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f409398f);
            aVar.e(4, this.f409399g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f409396d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f409397e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f409398f) + gl5.a.e(4, this.f409399g);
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
        ry6 ry6Var = (ry6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ry6Var.f409396d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ry6Var.f409397e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ry6Var.f409398f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ry6Var.f409399g = aVar3.g(iIntValue);
        return 0;
    }
}
