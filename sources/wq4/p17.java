package wq4;

/* loaded from: classes8.dex */
public class p17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406980d;

    /* renamed from: e, reason: collision with root package name */
    public int f406981e;

    /* renamed from: f, reason: collision with root package name */
    public int f406982f;

    /* renamed from: g, reason: collision with root package name */
    public int f406983g;

    /* renamed from: h, reason: collision with root package name */
    public int f406984h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p17)) {
            return false;
        }
        p17 p17Var = (p17) fVar;
        return oy0.f.a(Integer.valueOf(this.f406980d), Integer.valueOf(p17Var.f406980d)) && oy0.f.a(Integer.valueOf(this.f406981e), Integer.valueOf(p17Var.f406981e)) && oy0.f.a(Integer.valueOf(this.f406982f), Integer.valueOf(p17Var.f406982f)) && oy0.f.a(Integer.valueOf(this.f406983g), Integer.valueOf(p17Var.f406983g)) && oy0.f.a(Integer.valueOf(this.f406984h), Integer.valueOf(p17Var.f406984h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406980d);
            aVar.e(2, this.f406981e);
            aVar.e(3, this.f406982f);
            aVar.e(4, this.f406983g);
            aVar.e(5, this.f406984h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f406980d) + 0 + gl5.a.e(2, this.f406981e) + gl5.a.e(3, this.f406982f) + gl5.a.e(4, this.f406983g) + gl5.a.e(5, this.f406984h);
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
        p17 p17Var = (p17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p17Var.f406980d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            p17Var.f406981e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            p17Var.f406982f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            p17Var.f406983g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        p17Var.f406984h = aVar3.g(iIntValue);
        return 0;
    }
}
