package wq4;

/* loaded from: classes10.dex */
public class c1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396057d;

    /* renamed from: e, reason: collision with root package name */
    public int f396058e;

    /* renamed from: f, reason: collision with root package name */
    public int f396059f;

    /* renamed from: g, reason: collision with root package name */
    public int f396060g;

    /* renamed from: h, reason: collision with root package name */
    public int f396061h;

    /* renamed from: i, reason: collision with root package name */
    public int f396062i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) fVar;
        return oy0.f.a(Integer.valueOf(this.f396057d), Integer.valueOf(c1Var.f396057d)) && oy0.f.a(Integer.valueOf(this.f396058e), Integer.valueOf(c1Var.f396058e)) && oy0.f.a(Integer.valueOf(this.f396059f), Integer.valueOf(c1Var.f396059f)) && oy0.f.a(Integer.valueOf(this.f396060g), Integer.valueOf(c1Var.f396060g)) && oy0.f.a(Integer.valueOf(this.f396061h), Integer.valueOf(c1Var.f396061h)) && oy0.f.a(Integer.valueOf(this.f396062i), Integer.valueOf(c1Var.f396062i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396057d);
            aVar.e(2, this.f396058e);
            aVar.e(3, this.f396059f);
            aVar.e(4, this.f396060g);
            aVar.e(5, this.f396061h);
            aVar.e(6, this.f396062i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f396057d) + 0 + gl5.a.e(2, this.f396058e) + gl5.a.e(3, this.f396059f) + gl5.a.e(4, this.f396060g) + gl5.a.e(5, this.f396061h) + gl5.a.e(6, this.f396062i);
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
        c1 c1Var = (c1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                c1Var.f396057d = aVar3.g(iIntValue);
                return 0;
            case 2:
                c1Var.f396058e = aVar3.g(iIntValue);
                return 0;
            case 3:
                c1Var.f396059f = aVar3.g(iIntValue);
                return 0;
            case 4:
                c1Var.f396060g = aVar3.g(iIntValue);
                return 0;
            case 5:
                c1Var.f396061h = aVar3.g(iIntValue);
                return 0;
            case 6:
                c1Var.f396062i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
