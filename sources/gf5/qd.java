package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243669d;

    /* renamed from: e, reason: collision with root package name */
    public String f243670e;

    /* renamed from: g, reason: collision with root package name */
    public String f243672g;

    /* renamed from: h, reason: collision with root package name */
    public String f243673h;

    /* renamed from: i, reason: collision with root package name */
    public String f243674i;

    /* renamed from: m, reason: collision with root package name */
    public int f243675m;

    /* renamed from: n, reason: collision with root package name */
    public String f243676n;

    /* renamed from: q, reason: collision with root package name */
    public int f243679q;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f243671f = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f243677o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f243678p = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f243680r = new boolean[12];

    static {
        new qd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qd parseFrom(byte[] bArr) {
        return (qd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qd)) {
            return false;
        }
        qd qdVar = (qd) fVar;
        return oy0.f.a(this.f243669d, qdVar.f243669d) && oy0.f.a(this.f243670e, qdVar.f243670e) && oy0.f.a(this.f243671f, qdVar.f243671f) && oy0.f.a(this.f243672g, qdVar.f243672g) && oy0.f.a(this.f243673h, qdVar.f243673h) && oy0.f.a(this.f243674i, qdVar.f243674i) && oy0.f.a(Integer.valueOf(this.f243675m), Integer.valueOf(qdVar.f243675m)) && oy0.f.a(this.f243676n, qdVar.f243676n) && oy0.f.a(this.f243677o, qdVar.f243677o) && oy0.f.a(this.f243678p, qdVar.f243678p) && oy0.f.a(Integer.valueOf(this.f243679q), Integer.valueOf(qdVar.f243679q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243678p;
        LinkedList linkedList2 = this.f243677o;
        LinkedList linkedList3 = this.f243671f;
        boolean[] zArr = this.f243680r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243669d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243670e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList3);
            String str3 = this.f243672g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f243673h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f243674i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243675m);
            }
            String str6 = this.f243676n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            aVar.g(9, 1, linkedList2);
            aVar.g(10, 8, linkedList);
            if (!zArr[11]) {
                return 0;
            }
            aVar.e(11, this.f243679q);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f243669d;
            int iJ = (str7 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str7);
            String str8 = this.f243670e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList3);
            String str9 = this.f243672g;
            if (str9 != null && zArr[4]) {
                iG += gl5.a.j(4, str9);
            }
            String str10 = this.f243673h;
            if (str10 != null && zArr[5]) {
                iG += gl5.a.j(5, str10);
            }
            String str11 = this.f243674i;
            if (str11 != null && zArr[6]) {
                iG += gl5.a.j(6, str11);
            }
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f243675m);
            }
            String str12 = this.f243676n;
            if (str12 != null && zArr[8]) {
                iG += gl5.a.j(8, str12);
            }
            int iG2 = iG + gl5.a.g(9, 1, linkedList2) + gl5.a.g(10, 8, linkedList);
            return zArr[11] ? iG2 + gl5.a.e(11, this.f243679q) : iG2;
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
                this.f243669d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243670e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    od odVar = new od();
                    if (bArr != null && bArr.length > 0) {
                        odVar.parseFrom(bArr);
                    }
                    linkedList3.add(odVar);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f243672g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243673h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243674i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243675m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243676n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nd ndVar = new nd();
                    if (bArr2 != null && bArr2.length > 0) {
                        ndVar.parseFrom(bArr2);
                    }
                    linkedList.add(ndVar);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f243679q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
