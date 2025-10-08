package of3;

/* loaded from: classes12.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f319306d;

    /* renamed from: e, reason: collision with root package name */
    public String f319307e;

    /* renamed from: f, reason: collision with root package name */
    public int f319308f;

    /* renamed from: g, reason: collision with root package name */
    public String f319309g;

    /* renamed from: h, reason: collision with root package name */
    public String f319310h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f319306d, aVar.f319306d) && oy0.f.a(this.f319307e, aVar.f319307e) && oy0.f.a(Integer.valueOf(this.f319308f), Integer.valueOf(aVar.f319308f)) && oy0.f.a(this.f319309g, aVar.f319309g) && oy0.f.a(this.f319310h, aVar.f319310h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f319306d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f319307e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f319308f);
            String str3 = this.f319309g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f319310h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f319306d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f319307e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f319308f);
            String str7 = this.f319309g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f319310h;
            return str8 != null ? iE + gl5.a.j(5, str8) : iE;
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aVar4.f319306d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            aVar4.f319307e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            aVar4.f319308f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            aVar4.f319309g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        aVar4.f319310h = aVar3.k(iIntValue);
        return 0;
    }
}
