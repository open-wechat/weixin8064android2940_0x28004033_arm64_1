package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class br extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395851d;

    /* renamed from: e, reason: collision with root package name */
    public String f395852e;

    /* renamed from: f, reason: collision with root package name */
    public String f395853f;

    /* renamed from: g, reason: collision with root package name */
    public String f395854g;

    /* renamed from: h, reason: collision with root package name */
    public String f395855h;

    /* renamed from: i, reason: collision with root package name */
    public String f395856i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f395857m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public int f395858n;

    /* renamed from: o, reason: collision with root package name */
    public String f395859o;

    /* renamed from: p, reason: collision with root package name */
    public String f395860p;

    /* renamed from: q, reason: collision with root package name */
    public String f395861q;

    /* renamed from: r, reason: collision with root package name */
    public int f395862r;

    /* renamed from: s, reason: collision with root package name */
    public String f395863s;

    /* renamed from: t, reason: collision with root package name */
    public int f395864t;

    /* renamed from: u, reason: collision with root package name */
    public String f395865u;

    /* renamed from: v, reason: collision with root package name */
    public int f395866v;

    /* renamed from: w, reason: collision with root package name */
    public String f395867w;

    /* renamed from: x, reason: collision with root package name */
    public qr f395868x;

    /* renamed from: y, reason: collision with root package name */
    public String f395869y;

    /* renamed from: z, reason: collision with root package name */
    public String f395870z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof br)) {
            return false;
        }
        br brVar = (br) fVar;
        return oy0.f.a(this.f395851d, brVar.f395851d) && oy0.f.a(this.f395852e, brVar.f395852e) && oy0.f.a(this.f395853f, brVar.f395853f) && oy0.f.a(this.f395854g, brVar.f395854g) && oy0.f.a(this.f395855h, brVar.f395855h) && oy0.f.a(this.f395856i, brVar.f395856i) && oy0.f.a(this.f395857m, brVar.f395857m) && oy0.f.a(Integer.valueOf(this.f395858n), Integer.valueOf(brVar.f395858n)) && oy0.f.a(this.f395859o, brVar.f395859o) && oy0.f.a(this.f395860p, brVar.f395860p) && oy0.f.a(this.f395861q, brVar.f395861q) && oy0.f.a(Integer.valueOf(this.f395862r), Integer.valueOf(brVar.f395862r)) && oy0.f.a(this.f395863s, brVar.f395863s) && oy0.f.a(Integer.valueOf(this.f395864t), Integer.valueOf(brVar.f395864t)) && oy0.f.a(this.f395865u, brVar.f395865u) && oy0.f.a(Integer.valueOf(this.f395866v), Integer.valueOf(brVar.f395866v)) && oy0.f.a(this.f395867w, brVar.f395867w) && oy0.f.a(this.f395868x, brVar.f395868x) && oy0.f.a(this.f395869y, brVar.f395869y) && oy0.f.a(this.f395870z, brVar.f395870z);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395857m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395851d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395852e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f395853f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f395854g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f395855h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f395856i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f395858n);
            String str7 = this.f395859o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f395860p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f395861q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            aVar.e(12, this.f395862r);
            String str10 = this.f395863s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            aVar.e(14, this.f395864t);
            String str11 = this.f395865u;
            if (str11 != null) {
                aVar.j(15, str11);
            }
            aVar.e(16, this.f395866v);
            String str12 = this.f395867w;
            if (str12 != null) {
                aVar.j(17, str12);
            }
            qr qrVar = this.f395868x;
            if (qrVar != null) {
                aVar.i(18, qrVar.computeSize());
                this.f395868x.writeFields(aVar);
            }
            String str13 = this.f395869y;
            if (str13 != null) {
                aVar.j(19, str13);
            }
            String str14 = this.f395870z;
            if (str14 != null) {
                aVar.j(20, str14);
            }
            return 0;
        }
        if (i16 == 1) {
            String str15 = this.f395851d;
            int iJ = str15 != null ? gl5.a.j(1, str15) + 0 : 0;
            String str16 = this.f395852e;
            if (str16 != null) {
                iJ += gl5.a.j(2, str16);
            }
            String str17 = this.f395853f;
            if (str17 != null) {
                iJ += gl5.a.j(3, str17);
            }
            String str18 = this.f395854g;
            if (str18 != null) {
                iJ += gl5.a.j(4, str18);
            }
            String str19 = this.f395855h;
            if (str19 != null) {
                iJ += gl5.a.j(5, str19);
            }
            String str20 = this.f395856i;
            if (str20 != null) {
                iJ += gl5.a.j(6, str20);
            }
            int iG = iJ + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f395858n);
            String str21 = this.f395859o;
            if (str21 != null) {
                iG += gl5.a.j(9, str21);
            }
            String str22 = this.f395860p;
            if (str22 != null) {
                iG += gl5.a.j(10, str22);
            }
            String str23 = this.f395861q;
            if (str23 != null) {
                iG += gl5.a.j(11, str23);
            }
            int iE = iG + gl5.a.e(12, this.f395862r);
            String str24 = this.f395863s;
            if (str24 != null) {
                iE += gl5.a.j(13, str24);
            }
            int iE2 = iE + gl5.a.e(14, this.f395864t);
            String str25 = this.f395865u;
            if (str25 != null) {
                iE2 += gl5.a.j(15, str25);
            }
            int iE3 = iE2 + gl5.a.e(16, this.f395866v);
            String str26 = this.f395867w;
            if (str26 != null) {
                iE3 += gl5.a.j(17, str26);
            }
            qr qrVar2 = this.f395868x;
            if (qrVar2 != null) {
                iE3 += gl5.a.i(18, qrVar2.computeSize());
            }
            String str27 = this.f395869y;
            if (str27 != null) {
                iE3 += gl5.a.j(19, str27);
            }
            String str28 = this.f395870z;
            return str28 != null ? iE3 + gl5.a.j(20, str28) : iE3;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        br brVar = (br) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                brVar.f395851d = aVar3.k(iIntValue);
                return 0;
            case 2:
                brVar.f395852e = aVar3.k(iIntValue);
                return 0;
            case 3:
                brVar.f395853f = aVar3.k(iIntValue);
                return 0;
            case 4:
                brVar.f395854g = aVar3.k(iIntValue);
                return 0;
            case 5:
                brVar.f395855h = aVar3.k(iIntValue);
                return 0;
            case 6:
                brVar.f395856i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ar arVar = new ar();
                    if (bArr2 != null && bArr2.length > 0) {
                        arVar.parseFrom(bArr2);
                    }
                    brVar.f395857m.add(arVar);
                }
                return 0;
            case 8:
                brVar.f395858n = aVar3.g(iIntValue);
                return 0;
            case 9:
                brVar.f395859o = aVar3.k(iIntValue);
                return 0;
            case 10:
                brVar.f395860p = aVar3.k(iIntValue);
                return 0;
            case 11:
                brVar.f395861q = aVar3.k(iIntValue);
                return 0;
            case 12:
                brVar.f395862r = aVar3.g(iIntValue);
                return 0;
            case 13:
                brVar.f395863s = aVar3.k(iIntValue);
                return 0;
            case 14:
                brVar.f395864t = aVar3.g(iIntValue);
                return 0;
            case 15:
                brVar.f395865u = aVar3.k(iIntValue);
                return 0;
            case 16:
                brVar.f395866v = aVar3.g(iIntValue);
                return 0;
            case 17:
                brVar.f395867w = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    qr qrVar3 = new qr();
                    if (bArr3 != null && bArr3.length > 0) {
                        qrVar3.parseFrom(bArr3);
                    }
                    brVar.f395868x = qrVar3;
                }
                return 0;
            case 19:
                brVar.f395869y = aVar3.k(iIntValue);
                return 0;
            case 20:
                brVar.f395870z = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
