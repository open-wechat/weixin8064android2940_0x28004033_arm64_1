package wq4;

/* loaded from: classes2.dex */
public class a61 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f394481d;

    /* renamed from: e, reason: collision with root package name */
    public int f394482e;

    /* renamed from: f, reason: collision with root package name */
    public int f394483f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a61)) {
            return false;
        }
        a61 a61Var = (a61) fVar;
        return oy0.f.a(Long.valueOf(this.f394481d), Long.valueOf(a61Var.f394481d)) && oy0.f.a(Integer.valueOf(this.f394482e), Integer.valueOf(a61Var.f394482e)) && oy0.f.a(Integer.valueOf(this.f394483f), Integer.valueOf(a61Var.f394483f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f394481d);
            aVar.e(2, this.f394482e);
            aVar.e(3, this.f394483f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f394481d) + 0 + gl5.a.e(2, this.f394482e) + gl5.a.e(3, this.f394483f);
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
        a61 a61Var = (a61) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a61Var.f394481d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a61Var.f394482e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        a61Var.f394483f = aVar3.g(iIntValue);
        return 0;
    }
}
