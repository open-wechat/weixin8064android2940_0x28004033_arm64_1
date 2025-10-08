package wq4;

/* loaded from: classes12.dex */
public class nl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405729d;

    /* renamed from: e, reason: collision with root package name */
    public String f405730e;

    /* renamed from: f, reason: collision with root package name */
    public String f405731f;

    /* renamed from: g, reason: collision with root package name */
    public int f405732g;

    /* renamed from: h, reason: collision with root package name */
    public String f405733h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405734i;

    /* renamed from: m, reason: collision with root package name */
    public int f405735m;

    /* renamed from: n, reason: collision with root package name */
    public int f405736n = 2;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nl)) {
            return false;
        }
        nl nlVar = (nl) fVar;
        return oy0.f.a(this.f405729d, nlVar.f405729d) && oy0.f.a(this.f405730e, nlVar.f405730e) && oy0.f.a(this.f405731f, nlVar.f405731f) && oy0.f.a(Integer.valueOf(this.f405732g), Integer.valueOf(nlVar.f405732g)) && oy0.f.a(this.f405733h, nlVar.f405733h) && oy0.f.a(this.f405734i, nlVar.f405734i) && oy0.f.a(Integer.valueOf(this.f405735m), Integer.valueOf(nlVar.f405735m)) && oy0.f.a(Integer.valueOf(this.f405736n), Integer.valueOf(nlVar.f405736n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405729d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405730e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405731f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f405732g);
            String str4 = this.f405733h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f405734i;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            aVar.e(7, this.f405735m);
            aVar.e(8, this.f405736n);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f405729d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f405730e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f405731f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f405732g);
            String str8 = this.f405733h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f405734i;
            if (gVar2 != null) {
                iE += gl5.a.b(6, gVar2);
            }
            return iE + gl5.a.e(7, this.f405735m) + gl5.a.e(8, this.f405736n);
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
        nl nlVar = (nl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nlVar.f405729d = aVar3.k(iIntValue);
                return 0;
            case 2:
                nlVar.f405730e = aVar3.k(iIntValue);
                return 0;
            case 3:
                nlVar.f405731f = aVar3.k(iIntValue);
                return 0;
            case 4:
                nlVar.f405732g = aVar3.g(iIntValue);
                return 0;
            case 5:
                nlVar.f405733h = aVar3.k(iIntValue);
                return 0;
            case 6:
                nlVar.f405734i = aVar3.d(iIntValue);
                return 0;
            case 7:
                nlVar.f405735m = aVar3.g(iIntValue);
                return 0;
            case 8:
                nlVar.f405736n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
