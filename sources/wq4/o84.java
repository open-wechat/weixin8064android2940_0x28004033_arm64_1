package wq4;

/* loaded from: classes4.dex */
public class o84 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406374d;

    /* renamed from: e, reason: collision with root package name */
    public int f406375e;

    /* renamed from: f, reason: collision with root package name */
    public int f406376f;

    /* renamed from: g, reason: collision with root package name */
    public String f406377g;

    /* renamed from: h, reason: collision with root package name */
    public int f406378h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o84)) {
            return false;
        }
        o84 o84Var = (o84) fVar;
        return oy0.f.a(Integer.valueOf(this.f406374d), Integer.valueOf(o84Var.f406374d)) && oy0.f.a(Integer.valueOf(this.f406375e), Integer.valueOf(o84Var.f406375e)) && oy0.f.a(Integer.valueOf(this.f406376f), Integer.valueOf(o84Var.f406376f)) && oy0.f.a(this.f406377g, o84Var.f406377g) && oy0.f.a(Integer.valueOf(this.f406378h), Integer.valueOf(o84Var.f406378h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406374d);
            aVar.e(2, this.f406375e);
            aVar.e(3, this.f406376f);
            String str = this.f406377g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f406378h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406374d) + 0 + gl5.a.e(2, this.f406375e) + gl5.a.e(3, this.f406376f);
            String str2 = this.f406377g;
            if (str2 != null) {
                iE += gl5.a.j(4, str2);
            }
            return iE + gl5.a.e(5, this.f406378h);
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
        o84 o84Var = (o84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o84Var.f406374d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            o84Var.f406375e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o84Var.f406376f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            o84Var.f406377g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        o84Var.f406378h = aVar3.g(iIntValue);
        return 0;
    }
}
