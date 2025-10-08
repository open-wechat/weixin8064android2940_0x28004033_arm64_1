package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ud extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245024d;

    /* renamed from: e, reason: collision with root package name */
    public String f245025e;

    /* renamed from: f, reason: collision with root package name */
    public String f245026f;

    /* renamed from: g, reason: collision with root package name */
    public String f245027g;

    /* renamed from: i, reason: collision with root package name */
    public int f245029i;

    /* renamed from: m, reason: collision with root package name */
    public String f245030m;

    /* renamed from: n, reason: collision with root package name */
    public String f245031n;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f245028h = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f245032o = new boolean[9];

    static {
        new ud();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ud parseFrom(byte[] bArr) {
        return (ud) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ud)) {
            return false;
        }
        ud udVar = (ud) fVar;
        return oy0.f.a(this.f245024d, udVar.f245024d) && oy0.f.a(this.f245025e, udVar.f245025e) && oy0.f.a(this.f245026f, udVar.f245026f) && oy0.f.a(this.f245027g, udVar.f245027g) && oy0.f.a(this.f245028h, udVar.f245028h) && oy0.f.a(Integer.valueOf(this.f245029i), Integer.valueOf(udVar.f245029i)) && oy0.f.a(this.f245030m, udVar.f245030m) && oy0.f.a(this.f245031n, udVar.f245031n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ud();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245028h;
        int iJ = 0;
        boolean[] zArr = this.f245032o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245024d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245025e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f245026f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f245027g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            aVar.g(5, 1, linkedList);
            if (zArr[6]) {
                aVar.e(6, this.f245029i);
            }
            String str5 = this.f245030m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f245031n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f245024d;
            if (str7 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str7);
            }
            String str8 = this.f245025e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f245026f;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f245027g;
            if (str10 != null && zArr[4]) {
                iJ += gl5.a.j(4, str10);
            }
            int iG = iJ + gl5.a.g(5, 1, linkedList);
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f245029i);
            }
            String str11 = this.f245030m;
            if (str11 != null && zArr[7]) {
                iG += gl5.a.j(7, str11);
            }
            String str12 = this.f245031n;
            return (str12 == null || !zArr[8]) ? iG : iG + gl5.a.j(8, str12);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f245024d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245025e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245026f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245027g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                linkedList.add(aVar3.k(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                this.f245029i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245030m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245031n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
