package ks1;

/* loaded from: classes2.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f293923d;

    /* renamed from: e, reason: collision with root package name */
    public String f293924e;

    /* renamed from: f, reason: collision with root package name */
    public String f293925f;

    /* renamed from: g, reason: collision with root package name */
    public String f293926g;

    /* renamed from: h, reason: collision with root package name */
    public int f293927h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f293928i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(Boolean.valueOf(this.f293923d), Boolean.valueOf(lVar.f293923d)) && oy0.f.a(this.f293924e, lVar.f293924e) && oy0.f.a(this.f293925f, lVar.f293925f) && oy0.f.a(this.f293926g, lVar.f293926g) && oy0.f.a(Integer.valueOf(this.f293927h), Integer.valueOf(lVar.f293927h)) && oy0.f.a(Boolean.valueOf(this.f293928i), Boolean.valueOf(lVar.f293928i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f293923d);
            String str = this.f293924e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f293925f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f293926g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f293927h);
            aVar.a(6, this.f293928i);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f293923d) + 0;
            String str4 = this.f293924e;
            if (str4 != null) {
                iA += gl5.a.j(2, str4);
            }
            String str5 = this.f293925f;
            if (str5 != null) {
                iA += gl5.a.j(3, str5);
            }
            String str6 = this.f293926g;
            if (str6 != null) {
                iA += gl5.a.j(4, str6);
            }
            return iA + gl5.a.e(5, this.f293927h) + gl5.a.a(6, this.f293928i);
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
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lVar.f293923d = aVar3.c(iIntValue);
                return 0;
            case 2:
                lVar.f293924e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lVar.f293925f = aVar3.k(iIntValue);
                return 0;
            case 4:
                lVar.f293926g = aVar3.k(iIntValue);
                return 0;
            case 5:
                lVar.f293927h = aVar3.g(iIntValue);
                return 0;
            case 6:
                lVar.f293928i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
