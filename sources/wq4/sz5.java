package wq4;

/* loaded from: classes10.dex */
public class sz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f410337d;

    /* renamed from: e, reason: collision with root package name */
    public int f410338e;

    /* renamed from: f, reason: collision with root package name */
    public int f410339f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f410340g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f410341h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sz5)) {
            return false;
        }
        sz5 sz5Var = (sz5) fVar;
        return oy0.f.a(Long.valueOf(this.f410337d), Long.valueOf(sz5Var.f410337d)) && oy0.f.a(Integer.valueOf(this.f410338e), Integer.valueOf(sz5Var.f410338e)) && oy0.f.a(Integer.valueOf(this.f410339f), Integer.valueOf(sz5Var.f410339f)) && oy0.f.a(Boolean.valueOf(this.f410340g), Boolean.valueOf(sz5Var.f410340g)) && oy0.f.a(Boolean.valueOf(this.f410341h), Boolean.valueOf(sz5Var.f410341h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f410337d);
            aVar.e(2, this.f410338e);
            aVar.e(3, this.f410339f);
            aVar.a(4, this.f410340g);
            aVar.a(5, this.f410341h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f410337d) + 0 + gl5.a.e(2, this.f410338e) + gl5.a.e(3, this.f410339f) + gl5.a.a(4, this.f410340g) + gl5.a.a(5, this.f410341h);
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
        sz5 sz5Var = (sz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sz5Var.f410337d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sz5Var.f410338e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            sz5Var.f410339f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            sz5Var.f410340g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        sz5Var.f410341h = aVar3.c(iIntValue);
        return 0;
    }
}
