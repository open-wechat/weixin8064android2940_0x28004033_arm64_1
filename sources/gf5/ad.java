package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ad extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238273d;

    /* renamed from: e, reason: collision with root package name */
    public String f238274e;

    /* renamed from: f, reason: collision with root package name */
    public String f238275f;

    /* renamed from: g, reason: collision with root package name */
    public String f238276g;

    /* renamed from: h, reason: collision with root package name */
    public double f238277h;

    /* renamed from: n, reason: collision with root package name */
    public zc f238280n;

    /* renamed from: o, reason: collision with root package name */
    public String f238281o;

    /* renamed from: q, reason: collision with root package name */
    public String f238283q;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f238278i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f238279m = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f238282p = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f238284r = new boolean[12];

    static {
        new ad();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ad parseFrom(byte[] bArr) {
        return (ad) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ad)) {
            return false;
        }
        ad adVar = (ad) fVar;
        return oy0.f.a(this.f238273d, adVar.f238273d) && oy0.f.a(this.f238274e, adVar.f238274e) && oy0.f.a(this.f238275f, adVar.f238275f) && oy0.f.a(this.f238276g, adVar.f238276g) && oy0.f.a(Double.valueOf(this.f238277h), Double.valueOf(adVar.f238277h)) && oy0.f.a(this.f238278i, adVar.f238278i) && oy0.f.a(this.f238279m, adVar.f238279m) && oy0.f.a(this.f238280n, adVar.f238280n) && oy0.f.a(this.f238281o, adVar.f238281o) && oy0.f.a(this.f238282p, adVar.f238282p) && oy0.f.a(this.f238283q, adVar.f238283q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ad();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238282p;
        LinkedList linkedList2 = this.f238279m;
        LinkedList linkedList3 = this.f238278i;
        boolean[] zArr = this.f238284r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238273d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238274e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238275f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f238276g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.c(5, this.f238277h);
            }
            aVar.g(6, 1, linkedList3);
            aVar.g(7, 1, linkedList2);
            zc zcVar = this.f238280n;
            if (zcVar != null && zArr[8]) {
                aVar.i(8, zcVar.computeSize());
                this.f238280n.writeFields(aVar);
            }
            String str5 = this.f238281o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            aVar.g(10, 1, linkedList);
            String str6 = this.f238283q;
            if (str6 == null || !zArr[11]) {
                return 0;
            }
            aVar.j(11, str6);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f238273d;
            int iJ = (str7 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str7);
            String str8 = this.f238274e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f238275f;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f238276g;
            if (str10 != null && zArr[4]) {
                iJ += gl5.a.j(4, str10);
            }
            if (zArr[5]) {
                iJ += gl5.a.c(5, this.f238277h);
            }
            int iG = iJ + gl5.a.g(6, 1, linkedList3) + gl5.a.g(7, 1, linkedList2);
            zc zcVar2 = this.f238280n;
            if (zcVar2 != null && zArr[8]) {
                iG += gl5.a.i(8, zcVar2.computeSize());
            }
            String str11 = this.f238281o;
            if (str11 != null && zArr[9]) {
                iG += gl5.a.j(9, str11);
            }
            int iG2 = iG + gl5.a.g(10, 1, linkedList);
            String str12 = this.f238283q;
            return (str12 == null || !zArr[11]) ? iG2 : iG2 + gl5.a.j(11, str12);
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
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
                this.f238273d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238274e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238275f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238276g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238277h = aVar3.e(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                linkedList3.add(aVar3.k(iIntValue));
                zArr[6] = true;
                return 0;
            case 7:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    zc zcVar3 = new zc();
                    if (bArr != null && bArr.length > 0) {
                        zcVar3.parseFrom(bArr);
                    }
                    this.f238280n = zcVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f238281o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                linkedList.add(aVar3.k(iIntValue));
                zArr[10] = true;
                return 0;
            case 11:
                this.f238283q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
