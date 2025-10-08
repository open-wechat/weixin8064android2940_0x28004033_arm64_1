package wq4;

/* loaded from: classes2.dex */
public class iy0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401972d;

    /* renamed from: e, reason: collision with root package name */
    public String f401973e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f401974f;

    /* renamed from: g, reason: collision with root package name */
    public long f401975g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iy0)) {
            return false;
        }
        iy0 iy0Var = (iy0) fVar;
        return oy0.f.a(this.f401972d, iy0Var.f401972d) && oy0.f.a(this.f401973e, iy0Var.f401973e) && oy0.f.a(Boolean.valueOf(this.f401974f), Boolean.valueOf(iy0Var.f401974f)) && oy0.f.a(Long.valueOf(this.f401975g), Long.valueOf(iy0Var.f401975g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401972d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401973e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.a(3, this.f401974f);
            aVar.h(4, this.f401975g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f401972d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f401973e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.a(3, this.f401974f) + gl5.a.h(4, this.f401975g);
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
        iy0 iy0Var = (iy0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            iy0Var.f401972d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            iy0Var.f401973e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            iy0Var.f401974f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        iy0Var.f401975g = aVar3.i(iIntValue);
        return 0;
    }
}
