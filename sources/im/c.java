package im;

import com.tencent.mm.protobuf.f;

/* loaded from: classes7.dex */
public class c extends f {

    /* renamed from: d, reason: collision with root package name */
    public String f270834d;

    /* renamed from: e, reason: collision with root package name */
    public String f270835e;

    /* renamed from: f, reason: collision with root package name */
    public String f270836f;

    /* renamed from: g, reason: collision with root package name */
    public String f270837g;

    /* renamed from: h, reason: collision with root package name */
    public String f270838h;

    /* renamed from: i, reason: collision with root package name */
    public String f270839i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f270834d, cVar.f270834d) && oy0.f.a(this.f270835e, cVar.f270835e) && oy0.f.a(this.f270836f, cVar.f270836f) && oy0.f.a(this.f270837g, cVar.f270837g) && oy0.f.a(this.f270838h, cVar.f270838h) && oy0.f.a(this.f270839i, cVar.f270839i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f270834d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f270835e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f270836f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f270837g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f270838h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f270839i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f270834d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f270835e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f270836f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f270837g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f270838h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f270839i;
            return str12 != null ? iJ + gl5.a.j(6, str12) : iJ;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cVar.f270834d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cVar.f270835e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cVar.f270836f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cVar.f270837g = aVar3.k(iIntValue);
                return 0;
            case 5:
                cVar.f270838h = aVar3.k(iIntValue);
                return 0;
            case 6:
                cVar.f270839i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
