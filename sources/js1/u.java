package js1;

/* loaded from: classes2.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f283885d;

    /* renamed from: e, reason: collision with root package name */
    public int f283886e;

    /* renamed from: f, reason: collision with root package name */
    public int f283887f;

    /* renamed from: g, reason: collision with root package name */
    public int f283888g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(Integer.valueOf(this.f283885d), Integer.valueOf(uVar.f283885d)) && oy0.f.a(Integer.valueOf(this.f283886e), Integer.valueOf(uVar.f283886e)) && oy0.f.a(Integer.valueOf(this.f283887f), Integer.valueOf(uVar.f283887f)) && oy0.f.a(Integer.valueOf(this.f283888g), Integer.valueOf(uVar.f283888g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f283885d);
            aVar.e(2, this.f283886e);
            aVar.e(3, this.f283887f);
            aVar.e(4, this.f283888g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f283885d) + 0 + gl5.a.e(2, this.f283886e) + gl5.a.e(3, this.f283887f) + gl5.a.e(4, this.f283888g);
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
        u uVar = (u) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uVar.f283885d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uVar.f283886e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            uVar.f283887f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        uVar.f283888g = aVar3.g(iIntValue);
        return 0;
    }
}
