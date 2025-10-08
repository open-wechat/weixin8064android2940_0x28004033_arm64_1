package wq4;

/* loaded from: classes10.dex */
public class jw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402732d;

    /* renamed from: e, reason: collision with root package name */
    public String f402733e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402734f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402735g;

    /* renamed from: h, reason: collision with root package name */
    public String f402736h;

    /* renamed from: i, reason: collision with root package name */
    public String f402737i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jw6)) {
            return false;
        }
        jw6 jw6Var = (jw6) fVar;
        return oy0.f.a(Integer.valueOf(this.f402732d), Integer.valueOf(jw6Var.f402732d)) && oy0.f.a(this.f402733e, jw6Var.f402733e) && oy0.f.a(this.f402734f, jw6Var.f402734f) && oy0.f.a(this.f402735g, jw6Var.f402735g) && oy0.f.a(this.f402736h, jw6Var.f402736h) && oy0.f.a(this.f402737i, jw6Var.f402737i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402732d);
            String str = this.f402733e;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f402734f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f402735g;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            String str2 = this.f402736h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f402737i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402732d) + 0;
            String str4 = this.f402733e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f402734f;
            if (gVar3 != null) {
                iE += gl5.a.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f402735g;
            if (gVar4 != null) {
                iE += gl5.a.b(4, gVar4);
            }
            String str5 = this.f402736h;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f402737i;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        jw6 jw6Var = (jw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jw6Var.f402732d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jw6Var.f402733e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jw6Var.f402734f = aVar3.d(iIntValue);
                return 0;
            case 4:
                jw6Var.f402735g = aVar3.d(iIntValue);
                return 0;
            case 5:
                jw6Var.f402736h = aVar3.k(iIntValue);
                return 0;
            case 6:
                jw6Var.f402737i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
