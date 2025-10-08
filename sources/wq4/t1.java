package wq4;

/* loaded from: classes8.dex */
public class t1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f410381d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f410382e;

    /* renamed from: f, reason: collision with root package name */
    public int f410383f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f410384g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f410385h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) fVar;
        return oy0.f.a(Boolean.valueOf(this.f410381d), Boolean.valueOf(t1Var.f410381d)) && oy0.f.a(Boolean.valueOf(this.f410382e), Boolean.valueOf(t1Var.f410382e)) && oy0.f.a(Integer.valueOf(this.f410383f), Integer.valueOf(t1Var.f410383f)) && oy0.f.a(Boolean.valueOf(this.f410384g), Boolean.valueOf(t1Var.f410384g)) && oy0.f.a(this.f410385h, t1Var.f410385h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f410381d);
            aVar.a(2, this.f410382e);
            aVar.e(3, this.f410383f);
            aVar.a(4, this.f410384g);
            com.tencent.mm.protobuf.g gVar = this.f410385h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f410381d) + 0 + gl5.a.a(2, this.f410382e) + gl5.a.e(3, this.f410383f) + gl5.a.a(4, this.f410384g);
            com.tencent.mm.protobuf.g gVar2 = this.f410385h;
            return gVar2 != null ? iA + gl5.a.b(5, gVar2) : iA;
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
        t1 t1Var = (t1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t1Var.f410381d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            t1Var.f410382e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            t1Var.f410383f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            t1Var.f410384g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        t1Var.f410385h = aVar3.d(iIntValue);
        return 0;
    }
}
