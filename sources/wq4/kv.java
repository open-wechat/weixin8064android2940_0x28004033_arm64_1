package wq4;

/* loaded from: classes4.dex */
public class kv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403474d;

    /* renamed from: e, reason: collision with root package name */
    public String f403475e;

    /* renamed from: f, reason: collision with root package name */
    public String f403476f;

    /* renamed from: g, reason: collision with root package name */
    public String f403477g;

    /* renamed from: h, reason: collision with root package name */
    public String f403478h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kv)) {
            return false;
        }
        kv kvVar = (kv) fVar;
        return oy0.f.a(Integer.valueOf(this.f403474d), Integer.valueOf(kvVar.f403474d)) && oy0.f.a(this.f403475e, kvVar.f403475e) && oy0.f.a(this.f403476f, kvVar.f403476f) && oy0.f.a(this.f403477g, kvVar.f403477g) && oy0.f.a(this.f403478h, kvVar.f403478h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403474d);
            String str = this.f403475e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403476f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f403477g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f403478h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403474d) + 0;
            String str5 = this.f403475e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f403476f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f403477g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f403478h;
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
        kv kvVar = (kv) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kvVar.f403474d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kvVar.f403475e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kvVar.f403476f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            kvVar.f403477g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        kvVar.f403478h = aVar3.k(iIntValue);
        return 0;
    }
}
