package wq4;

/* loaded from: classes4.dex */
public class h44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400513d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400514e;

    /* renamed from: f, reason: collision with root package name */
    public int f400515f;

    /* renamed from: g, reason: collision with root package name */
    public String f400516g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h44)) {
            return false;
        }
        h44 h44Var = (h44) fVar;
        return oy0.f.a(Integer.valueOf(this.f400513d), Integer.valueOf(h44Var.f400513d)) && oy0.f.a(this.f400514e, h44Var.f400514e) && oy0.f.a(Integer.valueOf(this.f400515f), Integer.valueOf(h44Var.f400515f)) && oy0.f.a(this.f400516g, h44Var.f400516g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400513d);
            com.tencent.mm.protobuf.g gVar = this.f400514e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f400515f);
            String str = this.f400516g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400513d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f400514e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            int iE2 = iE + gl5.a.e(3, this.f400515f);
            String str2 = this.f400516g;
            return str2 != null ? iE2 + gl5.a.j(4, str2) : iE2;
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
        h44 h44Var = (h44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h44Var.f400513d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h44Var.f400514e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            h44Var.f400515f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        h44Var.f400516g = aVar3.k(iIntValue);
        return 0;
    }
}
