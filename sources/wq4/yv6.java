package wq4;

/* loaded from: classes8.dex */
public class yv6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415568d;

    /* renamed from: e, reason: collision with root package name */
    public String f415569e;

    /* renamed from: f, reason: collision with root package name */
    public long f415570f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yv6)) {
            return false;
        }
        yv6 yv6Var = (yv6) fVar;
        return oy0.f.a(this.f415568d, yv6Var.f415568d) && oy0.f.a(this.f415569e, yv6Var.f415569e) && oy0.f.a(Long.valueOf(this.f415570f), Long.valueOf(yv6Var.f415570f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415568d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415569e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f415570f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f415568d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f415569e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.h(3, this.f415570f);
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
        yv6 yv6Var = (yv6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yv6Var.f415568d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yv6Var.f415569e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        yv6Var.f415570f = aVar3.i(iIntValue);
        return 0;
    }
}
