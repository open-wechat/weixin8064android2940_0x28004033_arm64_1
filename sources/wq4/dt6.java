package wq4;

/* loaded from: classes4.dex */
public class dt6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397630d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397631e;

    /* renamed from: f, reason: collision with root package name */
    public String f397632f;

    /* renamed from: g, reason: collision with root package name */
    public String f397633g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dt6)) {
            return false;
        }
        dt6 dt6Var = (dt6) fVar;
        return oy0.f.a(this.f397630d, dt6Var.f397630d) && oy0.f.a(this.f397631e, dt6Var.f397631e) && oy0.f.a(this.f397632f, dt6Var.f397632f) && oy0.f.a(this.f397633g, dt6Var.f397633g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397630d;
            if (str != null) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f397631e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            String str2 = this.f397632f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f397633g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f397630d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f397631e;
            if (gVar2 != null) {
                iJ += gl5.a.b(2, gVar2);
            }
            String str5 = this.f397632f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f397633g;
            return str6 != null ? iJ + gl5.a.j(4, str6) : iJ;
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
        dt6 dt6Var = (dt6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dt6Var.f397630d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dt6Var.f397631e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            dt6Var.f397632f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        dt6Var.f397633g = aVar3.k(iIntValue);
        return 0;
    }
}
