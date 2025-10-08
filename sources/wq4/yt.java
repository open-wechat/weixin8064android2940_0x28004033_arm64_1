package wq4;

/* loaded from: classes8.dex */
public class yt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415505d;

    /* renamed from: e, reason: collision with root package name */
    public String f415506e;

    /* renamed from: f, reason: collision with root package name */
    public int f415507f;

    /* renamed from: g, reason: collision with root package name */
    public int f415508g;

    /* renamed from: h, reason: collision with root package name */
    public String f415509h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yt)) {
            return false;
        }
        yt ytVar = (yt) fVar;
        return oy0.f.a(this.f415505d, ytVar.f415505d) && oy0.f.a(this.f415506e, ytVar.f415506e) && oy0.f.a(Integer.valueOf(this.f415507f), Integer.valueOf(ytVar.f415507f)) && oy0.f.a(Integer.valueOf(this.f415508g), Integer.valueOf(ytVar.f415508g)) && oy0.f.a(this.f415509h, ytVar.f415509h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415505d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415506e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f415507f);
            aVar.e(4, this.f415508g);
            String str3 = this.f415509h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f415505d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f415506e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f415507f) + gl5.a.e(4, this.f415508g);
            String str6 = this.f415509h;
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
        yt ytVar = (yt) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ytVar.f415505d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ytVar.f415506e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ytVar.f415507f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ytVar.f415508g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        ytVar.f415509h = aVar3.k(iIntValue);
        return 0;
    }
}
