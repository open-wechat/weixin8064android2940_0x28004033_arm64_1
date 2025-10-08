package wq4;

/* loaded from: classes8.dex */
public class s40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409578d;

    /* renamed from: e, reason: collision with root package name */
    public String f409579e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409580f;

    /* renamed from: g, reason: collision with root package name */
    public int f409581g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s40)) {
            return false;
        }
        s40 s40Var = (s40) fVar;
        return oy0.f.a(this.f409578d, s40Var.f409578d) && oy0.f.a(this.f409579e, s40Var.f409579e) && oy0.f.a(this.f409580f, s40Var.f409580f) && oy0.f.a(Integer.valueOf(this.f409581g), Integer.valueOf(s40Var.f409581g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409578d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409579e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f409580f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f409581g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f409578d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f409579e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f409580f;
            if (gVar2 != null) {
                iJ += gl5.a.b(3, gVar2);
            }
            return iJ + gl5.a.e(4, this.f409581g);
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
        s40 s40Var = (s40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s40Var.f409578d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s40Var.f409579e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s40Var.f409580f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        s40Var.f409581g = aVar3.g(iIntValue);
        return 0;
    }
}
