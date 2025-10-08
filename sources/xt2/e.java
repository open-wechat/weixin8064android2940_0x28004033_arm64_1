package xt2;

/* loaded from: classes2.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f427614d;

    /* renamed from: e, reason: collision with root package name */
    public String f427615e;

    /* renamed from: f, reason: collision with root package name */
    public int f427616f;

    /* renamed from: g, reason: collision with root package name */
    public int f427617g;

    /* renamed from: h, reason: collision with root package name */
    public String f427618h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f427614d, eVar.f427614d) && oy0.f.a(this.f427615e, eVar.f427615e) && oy0.f.a(Integer.valueOf(this.f427616f), Integer.valueOf(eVar.f427616f)) && oy0.f.a(Integer.valueOf(this.f427617g), Integer.valueOf(eVar.f427617g)) && oy0.f.a(this.f427618h, eVar.f427618h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f427614d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f427615e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f427616f);
            aVar.e(4, this.f427617g);
            String str3 = this.f427618h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f427614d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f427615e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f427616f) + gl5.a.e(4, this.f427617g);
            String str6 = this.f427618h;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eVar.f427614d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eVar.f427615e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eVar.f427616f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            eVar.f427617g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        eVar.f427618h = aVar3.k(iIntValue);
        return 0;
    }
}
