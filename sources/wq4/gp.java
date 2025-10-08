package wq4;

/* loaded from: classes4.dex */
public class gp extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f400130d;

    /* renamed from: e */
    public int f400131e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f400132f;

    /* renamed from: g */
    public int f400133g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gp)) {
            return false;
        }
        gp gpVar = (gp) fVar;
        return oy0.f.a(Integer.valueOf(this.f400130d), Integer.valueOf(gpVar.f400130d)) && oy0.f.a(Integer.valueOf(this.f400131e), Integer.valueOf(gpVar.f400131e)) && oy0.f.a(this.f400132f, gpVar.f400132f) && oy0.f.a(Integer.valueOf(this.f400133g), Integer.valueOf(gpVar.f400133g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400130d);
            aVar.e(2, this.f400131e);
            com.tencent.mm.protobuf.g gVar = this.f400132f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f400133g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400130d) + 0 + gl5.a.e(2, this.f400131e);
            com.tencent.mm.protobuf.g gVar2 = this.f400132f;
            if (gVar2 != null) {
                iE += gl5.a.b(3, gVar2);
            }
            return iE + gl5.a.e(4, this.f400133g);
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
        gp gpVar = (gp) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gpVar.f400130d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gpVar.f400131e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gpVar.f400132f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        gpVar.f400133g = aVar3.g(iIntValue);
        return 0;
    }
}
