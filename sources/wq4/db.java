package wq4;

/* loaded from: classes10.dex */
public class db extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f397260d;

    /* renamed from: e, reason: collision with root package name */
    public int f397261e;

    /* renamed from: f, reason: collision with root package name */
    public String f397262f;

    /* renamed from: g, reason: collision with root package name */
    public String f397263g;

    /* renamed from: h, reason: collision with root package name */
    public String f397264h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof db)) {
            return false;
        }
        db dbVar = (db) fVar;
        return oy0.f.a(Boolean.valueOf(this.f397260d), Boolean.valueOf(dbVar.f397260d)) && oy0.f.a(Integer.valueOf(this.f397261e), Integer.valueOf(dbVar.f397261e)) && oy0.f.a(this.f397262f, dbVar.f397262f) && oy0.f.a(this.f397263g, dbVar.f397263g) && oy0.f.a(this.f397264h, dbVar.f397264h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f397260d);
            aVar.e(2, this.f397261e);
            String str = this.f397262f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f397263g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f397264h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f397260d) + 0 + gl5.a.e(2, this.f397261e);
            String str4 = this.f397262f;
            if (str4 != null) {
                iA += gl5.a.j(3, str4);
            }
            String str5 = this.f397263g;
            if (str5 != null) {
                iA += gl5.a.j(4, str5);
            }
            String str6 = this.f397264h;
            return str6 != null ? iA + gl5.a.j(5, str6) : iA;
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
        db dbVar = (db) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dbVar.f397260d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dbVar.f397261e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            dbVar.f397262f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            dbVar.f397263g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        dbVar.f397264h = aVar3.k(iIntValue);
        return 0;
    }
}
