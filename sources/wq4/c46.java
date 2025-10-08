package wq4;

/* loaded from: classes2.dex */
public class c46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396154d;

    /* renamed from: e, reason: collision with root package name */
    public int f396155e;

    /* renamed from: f, reason: collision with root package name */
    public float f396156f;

    /* renamed from: g, reason: collision with root package name */
    public float f396157g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c46)) {
            return false;
        }
        c46 c46Var = (c46) fVar;
        return oy0.f.a(this.f396154d, c46Var.f396154d) && oy0.f.a(Integer.valueOf(this.f396155e), Integer.valueOf(c46Var.f396155e)) && oy0.f.a(Float.valueOf(this.f396156f), Float.valueOf(c46Var.f396156f)) && oy0.f.a(Float.valueOf(this.f396157g), Float.valueOf(c46Var.f396157g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396154d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f396155e);
            aVar.d(3, this.f396156f);
            aVar.d(4, this.f396157g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f396154d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f396155e) + gl5.a.d(3, this.f396156f) + gl5.a.d(4, this.f396157g);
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
        c46 c46Var = (c46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c46Var.f396154d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            c46Var.f396155e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c46Var.f396156f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        c46Var.f396157g = aVar3.f(iIntValue);
        return 0;
    }
}
