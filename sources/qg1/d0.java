package qg1;

/* loaded from: classes11.dex */
public class d0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336740d;

    /* renamed from: e, reason: collision with root package name */
    public long f336741e;

    /* renamed from: f, reason: collision with root package name */
    public long f336742f;

    /* renamed from: g, reason: collision with root package name */
    public String f336743g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) fVar;
        return oy0.f.a(this.f336740d, d0Var.f336740d) && oy0.f.a(Long.valueOf(this.f336741e), Long.valueOf(d0Var.f336741e)) && oy0.f.a(Long.valueOf(this.f336742f), Long.valueOf(d0Var.f336742f)) && oy0.f.a(this.f336743g, d0Var.f336743g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336740d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f336741e);
            aVar.h(3, this.f336742f);
            String str2 = this.f336743g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f336740d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f336741e) + gl5.a.h(3, this.f336742f);
            String str4 = this.f336743g;
            return str4 != null ? iJ + gl5.a.j(4, str4) : iJ;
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
        d0 d0Var = (d0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d0Var.f336740d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d0Var.f336741e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            d0Var.f336742f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        d0Var.f336743g = aVar3.k(iIntValue);
        return 0;
    }
}
