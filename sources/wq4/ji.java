package wq4;

/* loaded from: classes7.dex */
public class ji extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f402388d;

    /* renamed from: e */
    public int f402389e;

    /* renamed from: f */
    public String f402390f;

    /* renamed from: g */
    public String f402391g;

    /* renamed from: h */
    public int f402392h;

    /* renamed from: i */
    public int f402393i;

    /* renamed from: m */
    public int f402394m;

    /* renamed from: n */
    public String f402395n;

    /* renamed from: o */
    public String f402396o;

    /* renamed from: p */
    public int f402397p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ji)) {
            return false;
        }
        ji jiVar = (ji) fVar;
        return oy0.f.a(this.f402388d, jiVar.f402388d) && oy0.f.a(Integer.valueOf(this.f402389e), Integer.valueOf(jiVar.f402389e)) && oy0.f.a(this.f402390f, jiVar.f402390f) && oy0.f.a(this.f402391g, jiVar.f402391g) && oy0.f.a(Integer.valueOf(this.f402392h), Integer.valueOf(jiVar.f402392h)) && oy0.f.a(Integer.valueOf(this.f402393i), Integer.valueOf(jiVar.f402393i)) && oy0.f.a(Integer.valueOf(this.f402394m), Integer.valueOf(jiVar.f402394m)) && oy0.f.a(this.f402395n, jiVar.f402395n) && oy0.f.a(this.f402396o, jiVar.f402396o) && oy0.f.a(Integer.valueOf(this.f402397p), Integer.valueOf(jiVar.f402397p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402388d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f402389e);
            String str2 = this.f402390f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402391g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f402392h);
            aVar.e(6, this.f402393i);
            aVar.e(7, this.f402394m);
            String str4 = this.f402395n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f402396o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f402397p);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f402388d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f402389e);
            String str7 = this.f402390f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f402391g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            int iE = iJ + gl5.a.e(5, this.f402392h) + gl5.a.e(6, this.f402393i) + gl5.a.e(7, this.f402394m);
            String str9 = this.f402395n;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f402396o;
            if (str10 != null) {
                iE += gl5.a.j(9, str10);
            }
            return iE + gl5.a.e(10, this.f402397p);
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
        ji jiVar = (ji) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jiVar.f402388d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jiVar.f402389e = aVar3.g(iIntValue);
                return 0;
            case 3:
                jiVar.f402390f = aVar3.k(iIntValue);
                return 0;
            case 4:
                jiVar.f402391g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jiVar.f402392h = aVar3.g(iIntValue);
                return 0;
            case 6:
                jiVar.f402393i = aVar3.g(iIntValue);
                return 0;
            case 7:
                jiVar.f402394m = aVar3.g(iIntValue);
                return 0;
            case 8:
                jiVar.f402395n = aVar3.k(iIntValue);
                return 0;
            case 9:
                jiVar.f402396o = aVar3.k(iIntValue);
                return 0;
            case 10:
                jiVar.f402397p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
