package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o8 extends com.tencent.mm.protobuf.f {
    public int A;
    public j8 B;
    public i8 F;

    /* renamed from: d, reason: collision with root package name */
    public n8 f242939d;

    /* renamed from: e, reason: collision with root package name */
    public String f242940e;

    /* renamed from: f, reason: collision with root package name */
    public int f242941f;

    /* renamed from: h, reason: collision with root package name */
    public String f242943h;

    /* renamed from: i, reason: collision with root package name */
    public String f242944i;

    /* renamed from: m, reason: collision with root package name */
    public String f242945m;

    /* renamed from: n, reason: collision with root package name */
    public String f242946n;

    /* renamed from: q, reason: collision with root package name */
    public int f242949q;

    /* renamed from: r, reason: collision with root package name */
    public int f242950r;

    /* renamed from: s, reason: collision with root package name */
    public String f242951s;

    /* renamed from: z, reason: collision with root package name */
    public m8 f242958z;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f242942g = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f242947o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f242948p = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f242952t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f242953u = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f242954v = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f242955w = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public final LinkedList f242956x = new LinkedList();

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f242957y = new LinkedList();
    public final LinkedList C = new LinkedList();
    public final LinkedList D = new LinkedList();
    public final LinkedList E = new LinkedList();
    public final boolean[] G = new boolean[28];

    static {
        new o8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o8 parseFrom(byte[] bArr) {
        return (o8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o8)) {
            return false;
        }
        o8 o8Var = (o8) fVar;
        return oy0.f.a(this.f242939d, o8Var.f242939d) && oy0.f.a(this.f242940e, o8Var.f242940e) && oy0.f.a(Integer.valueOf(this.f242941f), Integer.valueOf(o8Var.f242941f)) && oy0.f.a(this.f242942g, o8Var.f242942g) && oy0.f.a(this.f242943h, o8Var.f242943h) && oy0.f.a(this.f242944i, o8Var.f242944i) && oy0.f.a(this.f242945m, o8Var.f242945m) && oy0.f.a(this.f242946n, o8Var.f242946n) && oy0.f.a(this.f242947o, o8Var.f242947o) && oy0.f.a(this.f242948p, o8Var.f242948p) && oy0.f.a(Integer.valueOf(this.f242949q), Integer.valueOf(o8Var.f242949q)) && oy0.f.a(Integer.valueOf(this.f242950r), Integer.valueOf(o8Var.f242950r)) && oy0.f.a(this.f242951s, o8Var.f242951s) && oy0.f.a(this.f242952t, o8Var.f242952t) && oy0.f.a(this.f242953u, o8Var.f242953u) && oy0.f.a(this.f242954v, o8Var.f242954v) && oy0.f.a(this.f242955w, o8Var.f242955w) && oy0.f.a(this.f242956x, o8Var.f242956x) && oy0.f.a(this.f242957y, o8Var.f242957y) && oy0.f.a(this.f242958z, o8Var.f242958z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(o8Var.A)) && oy0.f.a(this.B, o8Var.B) && oy0.f.a(this.C, o8Var.C) && oy0.f.a(this.D, o8Var.D) && oy0.f.a(this.E, o8Var.E) && oy0.f.a(this.F, o8Var.F);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242954v;
        LinkedList linkedList2 = this.f242953u;
        LinkedList linkedList3 = this.f242952t;
        LinkedList linkedList4 = this.f242948p;
        LinkedList linkedList5 = this.f242947o;
        LinkedList linkedList6 = this.f242942g;
        int iE = 0;
        boolean[] zArr = this.G;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            n8 n8Var = this.f242939d;
            if (n8Var != null && zArr[1]) {
                aVar.e(1, n8Var.f242694d);
            }
            String str = this.f242940e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242941f);
            }
            aVar.g(4, 8, linkedList6);
            String str2 = this.f242943h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f242944i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f242945m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            String str5 = this.f242946n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            aVar.g(9, 1, linkedList5);
            aVar.g(10, 8, linkedList4);
            if (zArr[11]) {
                aVar.e(11, this.f242949q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f242950r);
            }
            String str6 = this.f242951s;
            if (str6 != null && zArr[13]) {
                aVar.j(13, str6);
            }
            aVar.g(14, 8, linkedList3);
            aVar.g(15, 8, linkedList2);
            aVar.g(16, 8, linkedList);
            aVar.g(17, 8, this.f242955w);
            aVar.g(18, 8, this.f242956x);
            aVar.g(19, 8, this.f242957y);
            m8 m8Var = this.f242958z;
            if (m8Var != null && zArr[20]) {
                aVar.i(20, m8Var.computeSize());
                this.f242958z.writeFields(aVar);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            j8 j8Var = this.B;
            if (j8Var != null && zArr[22]) {
                aVar.i(22, j8Var.computeSize());
                this.B.writeFields(aVar);
            }
            aVar.g(23, 2, this.C);
            aVar.g(24, 8, this.D);
            aVar.g(25, 8, this.E);
            i8 i8Var = this.F;
            if (i8Var != null && zArr[27]) {
                aVar.i(27, i8Var.computeSize());
                this.F.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            n8 n8Var2 = this.f242939d;
            if (n8Var2 != null && zArr[1]) {
                iE = gl5.a.e(1, n8Var2.f242694d) + 0;
            }
            String str7 = this.f242940e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f242941f);
            }
            int iG = iE + gl5.a.g(4, 8, linkedList6);
            String str8 = this.f242943h;
            if (str8 != null && zArr[5]) {
                iG += gl5.a.j(5, str8);
            }
            String str9 = this.f242944i;
            if (str9 != null && zArr[6]) {
                iG += gl5.a.j(6, str9);
            }
            String str10 = this.f242945m;
            if (str10 != null && zArr[7]) {
                iG += gl5.a.j(7, str10);
            }
            String str11 = this.f242946n;
            if (str11 != null && zArr[8]) {
                iG += gl5.a.j(8, str11);
            }
            int iG2 = iG + gl5.a.g(9, 1, linkedList5) + gl5.a.g(10, 8, linkedList4);
            if (zArr[11]) {
                iG2 += gl5.a.e(11, this.f242949q);
            }
            if (zArr[12]) {
                iG2 += gl5.a.e(12, this.f242950r);
            }
            String str12 = this.f242951s;
            if (str12 != null && zArr[13]) {
                iG2 += gl5.a.j(13, str12);
            }
            int iG3 = iG2 + gl5.a.g(14, 8, linkedList3) + gl5.a.g(15, 8, linkedList2) + gl5.a.g(16, 8, linkedList) + gl5.a.g(17, 8, this.f242955w) + gl5.a.g(18, 8, this.f242956x) + gl5.a.g(19, 8, this.f242957y);
            m8 m8Var2 = this.f242958z;
            if (m8Var2 != null && zArr[20]) {
                iG3 += gl5.a.i(20, m8Var2.computeSize());
            }
            if (zArr[21]) {
                iG3 += gl5.a.e(21, this.A);
            }
            j8 j8Var2 = this.B;
            if (j8Var2 != null && zArr[22]) {
                iG3 += gl5.a.i(22, j8Var2.computeSize());
            }
            int iG4 = iG3 + gl5.a.g(23, 2, this.C) + gl5.a.g(24, 8, this.D) + gl5.a.g(25, 8, this.E);
            i8 i8Var2 = this.F;
            return (i8Var2 == null || !zArr[27]) ? iG4 : iG4 + gl5.a.i(27, i8Var2.computeSize());
        }
        if (i16 == 2) {
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            this.f242955w.clear();
            this.f242956x.clear();
            this.f242957y.clear();
            this.C.clear();
            this.D.clear();
            this.E.clear();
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
                int iG5 = aVar3.g(iIntValue);
                this.f242939d = iG5 != 0 ? iG5 != 1 ? iG5 != 2 ? iG5 != 3 ? iG5 != 4 ? iG5 != 5 ? null : n8.NET_5G : n8.NET_4G : n8.NET_3G : n8.NET_2G : n8.NET_WIFI : n8.NET_NULL;
                zArr[1] = true;
                return 0;
            case 2:
                this.f242940e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242941f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    v9 v9Var = new v9();
                    if (bArr != null && bArr.length > 0) {
                        v9Var.parseFrom(bArr);
                    }
                    linkedList6.add(v9Var);
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f242943h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242944i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242945m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242946n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                linkedList5.add(aVar3.k(iIntValue));
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    oa oaVar = new oa();
                    if (bArr2 != null && bArr2.length > 0) {
                        oaVar.parseFrom(bArr2);
                    }
                    linkedList4.add(oaVar);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f242949q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242950r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f242951s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    a4 a4Var = new a4();
                    if (bArr3 != null && bArr3.length > 0) {
                        a4Var.parseFrom(bArr3);
                    }
                    linkedList3.add(a4Var);
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    a4 a4Var2 = new a4();
                    if (bArr4 != null && bArr4.length > 0) {
                        a4Var2.parseFrom(bArr4);
                    }
                    linkedList2.add(a4Var2);
                }
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    v9 v9Var2 = new v9();
                    if (bArr5 != null && bArr5.length > 0) {
                        v9Var2.parseFrom(bArr5);
                    }
                    linkedList.add(v9Var2);
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    a4 a4Var3 = new a4();
                    if (bArr6 != null && bArr6.length > 0) {
                        a4Var3.parseFrom(bArr6);
                    }
                    this.f242955w.add(a4Var3);
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    a4 a4Var4 = new a4();
                    if (bArr7 != null && bArr7.length > 0) {
                        a4Var4.parseFrom(bArr7);
                    }
                    this.f242956x.add(a4Var4);
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    v9 v9Var3 = new v9();
                    if (bArr8 != null && bArr8.length > 0) {
                        v9Var3.parseFrom(bArr8);
                    }
                    this.f242957y.add(v9Var3);
                }
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    m8 m8Var3 = new m8();
                    if (bArr9 != null && bArr9.length > 0) {
                        m8Var3.parseFrom(bArr9);
                    }
                    this.f242958z = m8Var3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    j8 j8Var3 = new j8();
                    if (bArr10 != null && bArr10.length > 0) {
                        j8Var3.parseFrom(bArr10);
                    }
                    this.B = j8Var3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                this.C.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    k8 k8Var = new k8();
                    if (bArr11 != null && bArr11.length > 0) {
                        k8Var.parseFrom(bArr11);
                    }
                    this.D.add(k8Var);
                }
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    k8 k8Var2 = new k8();
                    if (bArr12 != null && bArr12.length > 0) {
                        k8Var2.parseFrom(bArr12);
                    }
                    this.E.add(k8Var2);
                }
                zArr[25] = true;
                return 0;
            case 26:
            default:
                return -1;
            case 27:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    i8 i8Var3 = new i8();
                    if (bArr13 != null && bArr13.length > 0) {
                        i8Var3.parseFrom(bArr13);
                    }
                    this.F = i8Var3;
                }
                zArr[27] = true;
                return 0;
        }
    }
}
