package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class az4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395173d;

    /* renamed from: e, reason: collision with root package name */
    public String f395174e;

    /* renamed from: f, reason: collision with root package name */
    public ip3 f395175f;

    /* renamed from: g, reason: collision with root package name */
    public e25 f395176g;

    /* renamed from: h, reason: collision with root package name */
    public String f395177h;

    /* renamed from: n, reason: collision with root package name */
    public int f395180n;

    /* renamed from: o, reason: collision with root package name */
    public String f395181o;

    /* renamed from: p, reason: collision with root package name */
    public int f395182p;

    /* renamed from: q, reason: collision with root package name */
    public long f395183q;

    /* renamed from: r, reason: collision with root package name */
    public String f395184r;

    /* renamed from: s, reason: collision with root package name */
    public String f395185s;

    /* renamed from: t, reason: collision with root package name */
    public String f395186t;

    /* renamed from: u, reason: collision with root package name */
    public String f395187u;

    /* renamed from: v, reason: collision with root package name */
    public String f395188v;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f395178i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f395179m = true;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f395189w = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof az4)) {
            return false;
        }
        az4 az4Var = (az4) fVar;
        return oy0.f.a(this.BaseResponse, az4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395173d), Integer.valueOf(az4Var.f395173d)) && oy0.f.a(this.f395174e, az4Var.f395174e) && oy0.f.a(this.f395175f, az4Var.f395175f) && oy0.f.a(this.f395176g, az4Var.f395176g) && oy0.f.a(this.f395177h, az4Var.f395177h) && oy0.f.a(this.f395178i, az4Var.f395178i) && oy0.f.a(Boolean.valueOf(this.f395179m), Boolean.valueOf(az4Var.f395179m)) && oy0.f.a(Integer.valueOf(this.f395180n), Integer.valueOf(az4Var.f395180n)) && oy0.f.a(this.f395181o, az4Var.f395181o) && oy0.f.a(Integer.valueOf(this.f395182p), Integer.valueOf(az4Var.f395182p)) && oy0.f.a(Long.valueOf(this.f395183q), Long.valueOf(az4Var.f395183q)) && oy0.f.a(this.f395184r, az4Var.f395184r) && oy0.f.a(this.f395185s, az4Var.f395185s) && oy0.f.a(this.f395186t, az4Var.f395186t) && oy0.f.a(this.f395187u, az4Var.f395187u) && oy0.f.a(this.f395188v, az4Var.f395188v) && oy0.f.a(this.f395189w, az4Var.f395189w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395189w;
        LinkedList linkedList2 = this.f395178i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f395173d);
            String str = this.f395174e;
            if (str != null) {
                aVar.j(3, str);
            }
            ip3 ip3Var = this.f395175f;
            if (ip3Var != null) {
                aVar.i(4, ip3Var.computeSize());
                this.f395175f.writeFields(aVar);
            }
            e25 e25Var = this.f395176g;
            if (e25Var != null) {
                aVar.i(5, e25Var.computeSize());
                this.f395176g.writeFields(aVar);
            }
            String str2 = this.f395177h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList2);
            aVar.a(8, this.f395179m);
            aVar.e(9, this.f395180n);
            String str3 = this.f395181o;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.e(11, this.f395182p);
            aVar.h(12, this.f395183q);
            String str4 = this.f395184r;
            if (str4 != null) {
                aVar.j(13, str4);
            }
            String str5 = this.f395185s;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            String str6 = this.f395186t;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f395187u;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            String str8 = this.f395188v;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            aVar.g(18, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f395173d);
            String str9 = this.f395174e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            ip3 ip3Var2 = this.f395175f;
            if (ip3Var2 != null) {
                i17 += gl5.a.i(4, ip3Var2.computeSize());
            }
            e25 e25Var2 = this.f395176g;
            if (e25Var2 != null) {
                i17 += gl5.a.i(5, e25Var2.computeSize());
            }
            String str10 = this.f395177h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            int iG = i17 + gl5.a.g(7, 8, linkedList2) + gl5.a.a(8, this.f395179m) + gl5.a.e(9, this.f395180n);
            String str11 = this.f395181o;
            if (str11 != null) {
                iG += gl5.a.j(10, str11);
            }
            int iE = iG + gl5.a.e(11, this.f395182p) + gl5.a.h(12, this.f395183q);
            String str12 = this.f395184r;
            if (str12 != null) {
                iE += gl5.a.j(13, str12);
            }
            String str13 = this.f395185s;
            if (str13 != null) {
                iE += gl5.a.j(14, str13);
            }
            String str14 = this.f395186t;
            if (str14 != null) {
                iE += gl5.a.j(15, str14);
            }
            String str15 = this.f395187u;
            if (str15 != null) {
                iE += gl5.a.j(16, str15);
            }
            String str16 = this.f395188v;
            if (str16 != null) {
                iE += gl5.a.j(17, str16);
            }
            return iE + gl5.a.g(18, 8, linkedList);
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
        az4 az4Var = (az4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    az4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                az4Var.f395173d = aVar3.g(iIntValue);
                return 0;
            case 3:
                az4Var.f395174e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ip3 ip3Var3 = new ip3();
                    if (bArr3 != null && bArr3.length > 0) {
                        ip3Var3.parseFrom(bArr3);
                    }
                    az4Var.f395175f = ip3Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    e25 e25Var3 = new e25();
                    if (bArr4 != null && bArr4.length > 0) {
                        e25Var3.parseFrom(bArr4);
                    }
                    az4Var.f395176g = e25Var3;
                }
                return 0;
            case 6:
                az4Var.f395177h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    ys ysVar = new ys();
                    if (bArr5 != null && bArr5.length > 0) {
                        ysVar.parseFrom(bArr5);
                    }
                    az4Var.f395178i.add(ysVar);
                }
                return 0;
            case 8:
                az4Var.f395179m = aVar3.c(iIntValue);
                return 0;
            case 9:
                az4Var.f395180n = aVar3.g(iIntValue);
                return 0;
            case 10:
                az4Var.f395181o = aVar3.k(iIntValue);
                return 0;
            case 11:
                az4Var.f395182p = aVar3.g(iIntValue);
                return 0;
            case 12:
                az4Var.f395183q = aVar3.i(iIntValue);
                return 0;
            case 13:
                az4Var.f395184r = aVar3.k(iIntValue);
                return 0;
            case 14:
                az4Var.f395185s = aVar3.k(iIntValue);
                return 0;
            case 15:
                az4Var.f395186t = aVar3.k(iIntValue);
                return 0;
            case 16:
                az4Var.f395187u = aVar3.k(iIntValue);
                return 0;
            case 17:
                az4Var.f395188v = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    o95 o95Var = new o95();
                    if (bArr6 != null && bArr6.length > 0) {
                        o95Var.parseFrom(bArr6);
                    }
                    az4Var.f395189w.add(o95Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
