package wq4;

/* loaded from: classes4.dex */
public class da4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397248d;

    /* renamed from: e, reason: collision with root package name */
    public String f397249e;

    /* renamed from: f, reason: collision with root package name */
    public String f397250f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof da4)) {
            return false;
        }
        da4 da4Var = (da4) fVar;
        return oy0.f.a(this.f397248d, da4Var.f397248d) && oy0.f.a(this.f397249e, da4Var.f397249e) && oy0.f.a(this.f397250f, da4Var.f397250f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397248d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397249e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397250f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f397248d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f397249e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f397250f;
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
        da4 da4Var = (da4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            da4Var.f397248d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            da4Var.f397249e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        da4Var.f397250f = aVar3.k(iIntValue);
        return 0;
    }
}
