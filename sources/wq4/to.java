package wq4;

/* loaded from: classes4.dex */
public class to extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410894d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f410895e;

    /* renamed from: f, reason: collision with root package name */
    public int f410896f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof to)) {
            return false;
        }
        to toVar = (to) fVar;
        return oy0.f.a(this.f410894d, toVar.f410894d) && oy0.f.a(this.f410895e, toVar.f410895e) && oy0.f.a(Integer.valueOf(this.f410896f), Integer.valueOf(toVar.f410896f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410894d;
            if (str != null) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f410895e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f410896f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f410894d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f410895e;
            if (gVar2 != null) {
                iJ += gl5.a.b(2, gVar2);
            }
            return iJ + gl5.a.e(3, this.f410896f);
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
        to toVar = (to) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            toVar.f410894d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            toVar.f410895e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        toVar.f410896f = aVar3.g(iIntValue);
        return 0;
    }
}
