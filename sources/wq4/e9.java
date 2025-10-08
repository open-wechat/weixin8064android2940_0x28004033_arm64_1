package wq4;

/* loaded from: classes4.dex */
public class e9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398043d;

    /* renamed from: e, reason: collision with root package name */
    public int f398044e;

    /* renamed from: f, reason: collision with root package name */
    public String f398045f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e9)) {
            return false;
        }
        e9 e9Var = (e9) fVar;
        return oy0.f.a(this.f398043d, e9Var.f398043d) && oy0.f.a(Integer.valueOf(this.f398044e), Integer.valueOf(e9Var.f398044e)) && oy0.f.a(this.f398045f, e9Var.f398045f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398043d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398044e);
            String str2 = this.f398045f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f398043d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f398044e);
            String str4 = this.f398045f;
            return str4 != null ? iJ + gl5.a.j(3, str4) : iJ;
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
        e9 e9Var = (e9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e9Var.f398043d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            e9Var.f398044e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        e9Var.f398045f = aVar3.k(iIntValue);
        return 0;
    }
}
