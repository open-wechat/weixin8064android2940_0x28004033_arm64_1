package wq4;

/* loaded from: classes12.dex */
public class s16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409513d;

    /* renamed from: e, reason: collision with root package name */
    public String f409514e;

    /* renamed from: f, reason: collision with root package name */
    public String f409515f;

    /* renamed from: g, reason: collision with root package name */
    public String f409516g;

    /* renamed from: h, reason: collision with root package name */
    public String f409517h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s16)) {
            return false;
        }
        s16 s16Var = (s16) fVar;
        return oy0.f.a(this.f409513d, s16Var.f409513d) && oy0.f.a(this.f409514e, s16Var.f409514e) && oy0.f.a(this.f409515f, s16Var.f409515f) && oy0.f.a(this.f409516g, s16Var.f409516g) && oy0.f.a(this.f409517h, s16Var.f409517h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409513d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409514e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409515f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f409516g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f409517h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f409513d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f409514e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f409515f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f409516g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f409517h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        s16 s16Var = (s16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s16Var.f409513d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s16Var.f409514e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s16Var.f409515f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            s16Var.f409516g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        s16Var.f409517h = aVar3.k(iIntValue);
        return 0;
    }
}
