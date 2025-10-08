package wq4;

/* loaded from: classes4.dex */
public class rw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409369d;

    /* renamed from: e, reason: collision with root package name */
    public long f409370e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409371f;

    /* renamed from: g, reason: collision with root package name */
    public int f409372g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rw6)) {
            return false;
        }
        rw6 rw6Var = (rw6) fVar;
        return oy0.f.a(this.f409369d, rw6Var.f409369d) && oy0.f.a(Long.valueOf(this.f409370e), Long.valueOf(rw6Var.f409370e)) && oy0.f.a(this.f409371f, rw6Var.f409371f) && oy0.f.a(Integer.valueOf(this.f409372g), Integer.valueOf(rw6Var.f409372g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409369d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f409370e);
            com.tencent.mm.protobuf.g gVar = this.f409371f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f409372g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409369d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f409370e);
            com.tencent.mm.protobuf.g gVar2 = this.f409371f;
            if (gVar2 != null) {
                iJ += gl5.a.b(3, gVar2);
            }
            return iJ + gl5.a.e(4, this.f409372g);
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
        rw6 rw6Var = (rw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rw6Var.f409369d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rw6Var.f409370e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rw6Var.f409371f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        rw6Var.f409372g = aVar3.g(iIntValue);
        return 0;
    }
}
