package wq4;

/* loaded from: classes2.dex */
public class wd6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413297d;

    /* renamed from: e, reason: collision with root package name */
    public String f413298e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413299f;

    /* renamed from: g, reason: collision with root package name */
    public int f413300g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wd6)) {
            return false;
        }
        wd6 wd6Var = (wd6) fVar;
        return oy0.f.a(this.f413297d, wd6Var.f413297d) && oy0.f.a(this.f413298e, wd6Var.f413298e) && oy0.f.a(this.f413299f, wd6Var.f413299f) && oy0.f.a(Integer.valueOf(this.f413300g), Integer.valueOf(wd6Var.f413300g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f413297d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            String str = this.f413298e;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f413299f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            aVar.e(4, this.f413300g);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f413297d;
            int iB = gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0;
            String str2 = this.f413298e;
            if (str2 != null) {
                iB += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f413299f;
            if (gVar4 != null) {
                iB += gl5.a.b(3, gVar4);
            }
            return iB + gl5.a.e(4, this.f413300g);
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
        wd6 wd6Var = (wd6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wd6Var.f413297d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wd6Var.f413298e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wd6Var.f413299f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        wd6Var.f413300g = aVar3.g(iIntValue);
        return 0;
    }
}
