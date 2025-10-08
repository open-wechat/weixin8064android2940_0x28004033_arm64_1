package wq4;

/* loaded from: classes4.dex */
public class z40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415725d;

    /* renamed from: e, reason: collision with root package name */
    public long f415726e;

    /* renamed from: f, reason: collision with root package name */
    public int f415727f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f415728g = true;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z40)) {
            return false;
        }
        z40 z40Var = (z40) fVar;
        return oy0.f.a(this.f415725d, z40Var.f415725d) && oy0.f.a(Long.valueOf(this.f415726e), Long.valueOf(z40Var.f415726e)) && oy0.f.a(Integer.valueOf(this.f415727f), Integer.valueOf(z40Var.f415727f)) && oy0.f.a(Boolean.valueOf(this.f415728g), Boolean.valueOf(z40Var.f415728g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415725d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f415726e);
            aVar.e(3, this.f415727f);
            aVar.a(4, this.f415728g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f415725d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f415726e) + gl5.a.e(3, this.f415727f) + gl5.a.a(4, this.f415728g);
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
        z40 z40Var = (z40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            z40Var.f415725d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            z40Var.f415726e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            z40Var.f415727f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        z40Var.f415728g = aVar3.c(iIntValue);
        return 0;
    }
}
