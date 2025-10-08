package wq4;

/* loaded from: classes4.dex */
public class yk0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415294d;

    /* renamed from: e, reason: collision with root package name */
    public int f415295e;

    /* renamed from: f, reason: collision with root package name */
    public int f415296f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yk0)) {
            return false;
        }
        yk0 yk0Var = (yk0) fVar;
        return oy0.f.a(Integer.valueOf(this.f415294d), Integer.valueOf(yk0Var.f415294d)) && oy0.f.a(Integer.valueOf(this.f415295e), Integer.valueOf(yk0Var.f415295e)) && oy0.f.a(Integer.valueOf(this.f415296f), Integer.valueOf(yk0Var.f415296f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415294d);
            aVar.e(2, this.f415295e);
            aVar.e(3, this.f415296f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f415294d) + 0 + gl5.a.e(2, this.f415295e) + gl5.a.e(3, this.f415296f);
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
        yk0 yk0Var = (yk0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yk0Var.f415294d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yk0Var.f415295e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        yk0Var.f415296f = aVar3.g(iIntValue);
        return 0;
    }
}
