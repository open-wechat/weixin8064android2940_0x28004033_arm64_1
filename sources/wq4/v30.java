package wq4;

/* loaded from: classes4.dex */
public class v30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412202d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412203e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v30)) {
            return false;
        }
        v30 v30Var = (v30) fVar;
        return oy0.f.a(Integer.valueOf(this.f412202d), Integer.valueOf(v30Var.f412202d)) && oy0.f.a(this.f412203e, v30Var.f412203e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412202d);
            com.tencent.mm.protobuf.g gVar = this.f412203e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412202d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f412203e;
            return gVar2 != null ? iE + gl5.a.b(2, gVar2) : iE;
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
        v30 v30Var = (v30) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v30Var.f412202d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        v30Var.f412203e = aVar3.d(iIntValue);
        return 0;
    }
}
