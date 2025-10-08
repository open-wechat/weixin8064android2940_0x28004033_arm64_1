package xg3;

/* loaded from: classes4.dex */
public class x0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f423538d;

    /* renamed from: e, reason: collision with root package name */
    public String f423539e;

    /* renamed from: f, reason: collision with root package name */
    public long f423540f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) fVar;
        return oy0.f.a(this.f423538d, x0Var.f423538d) && oy0.f.a(this.f423539e, x0Var.f423539e) && oy0.f.a(Long.valueOf(this.f423540f), Long.valueOf(x0Var.f423540f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f423538d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f423539e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f423540f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f423538d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f423539e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.h(3, this.f423540f);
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
        x0 x0Var = (x0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            x0Var.f423538d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            x0Var.f423539e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        x0Var.f423540f = aVar3.i(iIntValue);
        return 0;
    }
}
