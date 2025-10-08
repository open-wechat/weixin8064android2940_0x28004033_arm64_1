package wq4;

/* loaded from: classes4.dex */
public class kw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f403524d;

    /* renamed from: e, reason: collision with root package name */
    public String f403525e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kw6)) {
            return false;
        }
        kw6 kw6Var = (kw6) fVar;
        return oy0.f.a(Long.valueOf(this.f403524d), Long.valueOf(kw6Var.f403524d)) && oy0.f.a(this.f403525e, kw6Var.f403525e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f403524d);
            String str = this.f403525e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f403524d) + 0;
            String str2 = this.f403525e;
            return str2 != null ? iH + gl5.a.j(2, str2) : iH;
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
        kw6 kw6Var = (kw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kw6Var.f403524d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        kw6Var.f403525e = aVar3.k(iIntValue);
        return 0;
    }
}
