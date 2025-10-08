package wq4;

/* loaded from: classes10.dex */
public class fy6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399505d;

    /* renamed from: e, reason: collision with root package name */
    public int f399506e;

    /* renamed from: f, reason: collision with root package name */
    public int f399507f;

    /* renamed from: g, reason: collision with root package name */
    public int f399508g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f399509h = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fy6)) {
            return false;
        }
        fy6 fy6Var = (fy6) fVar;
        return oy0.f.a(this.f399505d, fy6Var.f399505d) && oy0.f.a(Integer.valueOf(this.f399506e), Integer.valueOf(fy6Var.f399506e)) && oy0.f.a(Integer.valueOf(this.f399507f), Integer.valueOf(fy6Var.f399507f)) && oy0.f.a(Integer.valueOf(this.f399508g), Integer.valueOf(fy6Var.f399508g)) && oy0.f.a(Boolean.valueOf(this.f399509h), Boolean.valueOf(fy6Var.f399509h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399505d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399506e);
            aVar.e(3, this.f399507f);
            aVar.e(4, this.f399508g);
            aVar.a(5, this.f399509h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f399505d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f399506e) + gl5.a.e(3, this.f399507f) + gl5.a.e(4, this.f399508g) + gl5.a.a(5, this.f399509h);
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
        fy6 fy6Var = (fy6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fy6Var.f399505d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fy6Var.f399506e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fy6Var.f399507f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fy6Var.f399508g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        fy6Var.f399509h = aVar3.c(iIntValue);
        return 0;
    }
}
