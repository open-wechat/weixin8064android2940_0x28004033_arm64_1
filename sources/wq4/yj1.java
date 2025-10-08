package wq4;

/* loaded from: classes3.dex */
public class yj1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415273d;

    /* renamed from: e, reason: collision with root package name */
    public String f415274e;

    /* renamed from: f, reason: collision with root package name */
    public long f415275f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yj1)) {
            return false;
        }
        yj1 yj1Var = (yj1) fVar;
        return oy0.f.a(this.f415273d, yj1Var.f415273d) && oy0.f.a(this.f415274e, yj1Var.f415274e) && oy0.f.a(Long.valueOf(this.f415275f), Long.valueOf(yj1Var.f415275f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415273d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415274e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f415275f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f415273d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f415274e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.h(3, this.f415275f);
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
        yj1 yj1Var = (yj1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yj1Var.f415273d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yj1Var.f415274e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        yj1Var.f415275f = aVar3.i(iIntValue);
        return 0;
    }
}
