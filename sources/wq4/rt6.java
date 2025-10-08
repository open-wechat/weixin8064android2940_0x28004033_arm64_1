package wq4;

/* loaded from: classes9.dex */
public class rt6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409278d;

    /* renamed from: e, reason: collision with root package name */
    public String f409279e;

    /* renamed from: f, reason: collision with root package name */
    public String f409280f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rt6)) {
            return false;
        }
        rt6 rt6Var = (rt6) fVar;
        return oy0.f.a(this.f409278d, rt6Var.f409278d) && oy0.f.a(this.f409279e, rt6Var.f409279e) && oy0.f.a(this.f409280f, rt6Var.f409280f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409278d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409279e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409280f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f409278d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f409279e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f409280f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        rt6 rt6Var = (rt6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rt6Var.f409278d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rt6Var.f409279e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        rt6Var.f409280f = aVar3.k(iIntValue);
        return 0;
    }
}
