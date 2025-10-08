package wq4;

/* loaded from: classes4.dex */
public class wn5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413571d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413572e;

    /* renamed from: f, reason: collision with root package name */
    public String f413573f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wn5)) {
            return false;
        }
        wn5 wn5Var = (wn5) fVar;
        return oy0.f.a(this.f413571d, wn5Var.f413571d) && oy0.f.a(this.f413572e, wn5Var.f413572e) && oy0.f.a(this.f413573f, wn5Var.f413573f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f413571d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f413572e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            String str = this.f413573f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f413571d;
            int iB = gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f413572e;
            if (gVar4 != null) {
                iB += gl5.a.b(2, gVar4);
            }
            String str2 = this.f413573f;
            return str2 != null ? iB + gl5.a.j(3, str2) : iB;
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
        wn5 wn5Var = (wn5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wn5Var.f413571d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wn5Var.f413572e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        wn5Var.f413573f = aVar3.k(iIntValue);
        return 0;
    }
}
