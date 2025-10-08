package vv2;

/* loaded from: classes7.dex */
public class a3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386270d;

    /* renamed from: e, reason: collision with root package name */
    public String f386271e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386272f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) fVar;
        return oy0.f.a(this.f386270d, a3Var.f386270d) && oy0.f.a(this.f386271e, a3Var.f386271e) && oy0.f.a(Boolean.valueOf(this.f386272f), Boolean.valueOf(a3Var.f386272f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386270d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386271e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.a(3, this.f386272f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f386270d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f386271e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.a(3, this.f386272f);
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
        a3 a3Var = (a3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a3Var.f386270d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a3Var.f386271e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        a3Var.f386272f = aVar3.c(iIntValue);
        return 0;
    }
}
