package wq4;

/* loaded from: classes8.dex */
public class sb4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409767d;

    /* renamed from: e, reason: collision with root package name */
    public String f409768e;

    /* renamed from: f, reason: collision with root package name */
    public String f409769f;

    /* renamed from: g, reason: collision with root package name */
    public String f409770g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sb4)) {
            return false;
        }
        sb4 sb4Var = (sb4) fVar;
        return oy0.f.a(this.f409767d, sb4Var.f409767d) && oy0.f.a(this.f409768e, sb4Var.f409768e) && oy0.f.a(this.f409769f, sb4Var.f409769f) && oy0.f.a(this.f409770g, sb4Var.f409770g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409767d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409768e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409769f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f409770g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f409767d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f409768e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f409769f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f409770g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        sb4 sb4Var = (sb4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sb4Var.f409767d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sb4Var.f409768e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            sb4Var.f409769f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        sb4Var.f409770g = aVar3.k(iIntValue);
        return 0;
    }
}
