package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class er extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398414d;

    /* renamed from: e, reason: collision with root package name */
    public String f398415e;

    /* renamed from: f, reason: collision with root package name */
    public String f398416f;

    /* renamed from: g, reason: collision with root package name */
    public String f398417g;

    /* renamed from: i, reason: collision with root package name */
    public int f398419i;

    /* renamed from: m, reason: collision with root package name */
    public String f398420m;

    /* renamed from: n, reason: collision with root package name */
    public qr f398421n;

    /* renamed from: o, reason: collision with root package name */
    public String f398422o;

    /* renamed from: q, reason: collision with root package name */
    public String f398424q;

    /* renamed from: r, reason: collision with root package name */
    public String f398425r;

    /* renamed from: s, reason: collision with root package name */
    public qr f398426s;

    /* renamed from: t, reason: collision with root package name */
    public cr f398427t;

    /* renamed from: u, reason: collision with root package name */
    public int f398428u;

    /* renamed from: v, reason: collision with root package name */
    public int f398429v;

    /* renamed from: w, reason: collision with root package name */
    public int f398430w;

    /* renamed from: x, reason: collision with root package name */
    public long f398431x;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f398418h = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f398423p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof er)) {
            return false;
        }
        er erVar = (er) fVar;
        return oy0.f.a(this.f398414d, erVar.f398414d) && oy0.f.a(this.f398415e, erVar.f398415e) && oy0.f.a(this.f398416f, erVar.f398416f) && oy0.f.a(this.f398417g, erVar.f398417g) && oy0.f.a(this.f398418h, erVar.f398418h) && oy0.f.a(Integer.valueOf(this.f398419i), Integer.valueOf(erVar.f398419i)) && oy0.f.a(this.f398420m, erVar.f398420m) && oy0.f.a(this.f398421n, erVar.f398421n) && oy0.f.a(this.f398422o, erVar.f398422o) && oy0.f.a(this.f398423p, erVar.f398423p) && oy0.f.a(this.f398424q, erVar.f398424q) && oy0.f.a(this.f398425r, erVar.f398425r) && oy0.f.a(this.f398426s, erVar.f398426s) && oy0.f.a(this.f398427t, erVar.f398427t) && oy0.f.a(Integer.valueOf(this.f398428u), Integer.valueOf(erVar.f398428u)) && oy0.f.a(Integer.valueOf(this.f398429v), Integer.valueOf(erVar.f398429v)) && oy0.f.a(Integer.valueOf(this.f398430w), Integer.valueOf(erVar.f398430w)) && oy0.f.a(Long.valueOf(this.f398431x), Long.valueOf(erVar.f398431x));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398423p;
        LinkedList linkedList2 = this.f398418h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398414d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398415e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398416f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398417g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.g(5, 8, linkedList2);
            aVar.e(6, this.f398419i);
            String str5 = this.f398420m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            qr qrVar = this.f398421n;
            if (qrVar != null) {
                aVar.i(8, qrVar.computeSize());
                this.f398421n.writeFields(aVar);
            }
            String str6 = this.f398422o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.g(10, 8, linkedList);
            String str7 = this.f398424q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f398425r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            qr qrVar2 = this.f398426s;
            if (qrVar2 != null) {
                aVar.i(13, qrVar2.computeSize());
                this.f398426s.writeFields(aVar);
            }
            cr crVar = this.f398427t;
            if (crVar != null) {
                aVar.i(14, crVar.computeSize());
                this.f398427t.writeFields(aVar);
            }
            aVar.e(15, this.f398428u);
            aVar.e(16, this.f398429v);
            aVar.e(17, this.f398430w);
            aVar.h(18, this.f398431x);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f398414d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f398415e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f398416f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f398417g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            int iG = iJ + gl5.a.g(5, 8, linkedList2) + gl5.a.e(6, this.f398419i);
            String str13 = this.f398420m;
            if (str13 != null) {
                iG += gl5.a.j(7, str13);
            }
            qr qrVar3 = this.f398421n;
            if (qrVar3 != null) {
                iG += gl5.a.i(8, qrVar3.computeSize());
            }
            String str14 = this.f398422o;
            if (str14 != null) {
                iG += gl5.a.j(9, str14);
            }
            int iG2 = iG + gl5.a.g(10, 8, linkedList);
            String str15 = this.f398424q;
            if (str15 != null) {
                iG2 += gl5.a.j(11, str15);
            }
            String str16 = this.f398425r;
            if (str16 != null) {
                iG2 += gl5.a.j(12, str16);
            }
            qr qrVar4 = this.f398426s;
            if (qrVar4 != null) {
                iG2 += gl5.a.i(13, qrVar4.computeSize());
            }
            cr crVar2 = this.f398427t;
            if (crVar2 != null) {
                iG2 += gl5.a.i(14, crVar2.computeSize());
            }
            return iG2 + gl5.a.e(15, this.f398428u) + gl5.a.e(16, this.f398429v) + gl5.a.e(17, this.f398430w) + gl5.a.h(18, this.f398431x);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        er erVar = (er) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                erVar.f398414d = aVar3.k(iIntValue);
                return 0;
            case 2:
                erVar.f398415e = aVar3.k(iIntValue);
                return 0;
            case 3:
                erVar.f398416f = aVar3.k(iIntValue);
                return 0;
            case 4:
                erVar.f398417g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    cr crVar3 = new cr();
                    if (bArr2 != null && bArr2.length > 0) {
                        crVar3.parseFrom(bArr2);
                    }
                    erVar.f398418h.add(crVar3);
                }
                return 0;
            case 6:
                erVar.f398419i = aVar3.g(iIntValue);
                return 0;
            case 7:
                erVar.f398420m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    qr qrVar5 = new qr();
                    if (bArr3 != null && bArr3.length > 0) {
                        qrVar5.parseFrom(bArr3);
                    }
                    erVar.f398421n = qrVar5;
                }
                return 0;
            case 9:
                erVar.f398422o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    br brVar = new br();
                    if (bArr4 != null && bArr4.length > 0) {
                        brVar.parseFrom(bArr4);
                    }
                    erVar.f398423p.add(brVar);
                }
                return 0;
            case 11:
                erVar.f398424q = aVar3.k(iIntValue);
                return 0;
            case 12:
                erVar.f398425r = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    qr qrVar6 = new qr();
                    if (bArr5 != null && bArr5.length > 0) {
                        qrVar6.parseFrom(bArr5);
                    }
                    erVar.f398426s = qrVar6;
                }
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    cr crVar4 = new cr();
                    if (bArr6 != null && bArr6.length > 0) {
                        crVar4.parseFrom(bArr6);
                    }
                    erVar.f398427t = crVar4;
                }
                return 0;
            case 15:
                erVar.f398428u = aVar3.g(iIntValue);
                return 0;
            case 16:
                erVar.f398429v = aVar3.g(iIntValue);
                return 0;
            case 17:
                erVar.f398430w = aVar3.g(iIntValue);
                return 0;
            case 18:
                erVar.f398431x = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
