package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class lk0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f404117d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public c25 f404118e;

    /* renamed from: f, reason: collision with root package name */
    public String f404119f;

    /* renamed from: g, reason: collision with root package name */
    public String f404120g;

    /* renamed from: h, reason: collision with root package name */
    public String f404121h;

    /* renamed from: i, reason: collision with root package name */
    public String f404122i;

    /* renamed from: m, reason: collision with root package name */
    public float f404123m;

    /* renamed from: n, reason: collision with root package name */
    public int f404124n;

    /* renamed from: o, reason: collision with root package name */
    public String f404125o;

    /* renamed from: p, reason: collision with root package name */
    public String f404126p;

    /* renamed from: q, reason: collision with root package name */
    public float f404127q;

    /* renamed from: r, reason: collision with root package name */
    public String f404128r;

    /* renamed from: s, reason: collision with root package name */
    public String f404129s;

    /* renamed from: t, reason: collision with root package name */
    public String f404130t;

    /* renamed from: u, reason: collision with root package name */
    public String f404131u;

    /* renamed from: v, reason: collision with root package name */
    public c25 f404132v;

    /* renamed from: w, reason: collision with root package name */
    public String f404133w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lk0)) {
            return false;
        }
        lk0 lk0Var = (lk0) fVar;
        return oy0.f.a(this.BaseResponse, lk0Var.BaseResponse) && oy0.f.a(this.f404117d, lk0Var.f404117d) && oy0.f.a(this.f404118e, lk0Var.f404118e) && oy0.f.a(this.f404119f, lk0Var.f404119f) && oy0.f.a(this.f404120g, lk0Var.f404120g) && oy0.f.a(this.f404121h, lk0Var.f404121h) && oy0.f.a(this.f404122i, lk0Var.f404122i) && oy0.f.a(Float.valueOf(this.f404123m), Float.valueOf(lk0Var.f404123m)) && oy0.f.a(Integer.valueOf(this.f404124n), Integer.valueOf(lk0Var.f404124n)) && oy0.f.a(this.f404125o, lk0Var.f404125o) && oy0.f.a(this.f404126p, lk0Var.f404126p) && oy0.f.a(Float.valueOf(this.f404127q), Float.valueOf(lk0Var.f404127q)) && oy0.f.a(this.f404128r, lk0Var.f404128r) && oy0.f.a(this.f404129s, lk0Var.f404129s) && oy0.f.a(this.f404130t, lk0Var.f404130t) && oy0.f.a(this.f404131u, lk0Var.f404131u) && oy0.f.a(this.f404132v, lk0Var.f404132v) && oy0.f.a(this.f404133w, lk0Var.f404133w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404117d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            c25 c25Var = this.f404118e;
            if (c25Var != null) {
                aVar.i(3, c25Var.computeSize());
                this.f404118e.writeFields(aVar);
            }
            String str = this.f404119f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f404120g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f404121h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f404122i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.d(8, this.f404123m);
            aVar.e(9, this.f404124n);
            String str5 = this.f404125o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f404126p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.d(12, this.f404127q);
            String str7 = this.f404128r;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f404129s;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f404130t;
            if (str9 != null) {
                aVar.j(15, str9);
            }
            String str10 = this.f404131u;
            if (str10 != null) {
                aVar.j(16, str10);
            }
            c25 c25Var2 = this.f404132v;
            if (c25Var2 != null) {
                aVar.i(17, c25Var2.computeSize());
                this.f404132v.writeFields(aVar);
            }
            String str11 = this.f404133w;
            if (str11 != null) {
                aVar.j(18, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.g(2, 8, linkedList);
            c25 c25Var3 = this.f404118e;
            if (c25Var3 != null) {
                i17 += gl5.a.i(3, c25Var3.computeSize());
            }
            String str12 = this.f404119f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f404120g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            String str14 = this.f404121h;
            if (str14 != null) {
                i17 += gl5.a.j(6, str14);
            }
            String str15 = this.f404122i;
            if (str15 != null) {
                i17 += gl5.a.j(7, str15);
            }
            int iD = i17 + gl5.a.d(8, this.f404123m) + gl5.a.e(9, this.f404124n);
            String str16 = this.f404125o;
            if (str16 != null) {
                iD += gl5.a.j(10, str16);
            }
            String str17 = this.f404126p;
            if (str17 != null) {
                iD += gl5.a.j(11, str17);
            }
            int iD2 = iD + gl5.a.d(12, this.f404127q);
            String str18 = this.f404128r;
            if (str18 != null) {
                iD2 += gl5.a.j(13, str18);
            }
            String str19 = this.f404129s;
            if (str19 != null) {
                iD2 += gl5.a.j(14, str19);
            }
            String str20 = this.f404130t;
            if (str20 != null) {
                iD2 += gl5.a.j(15, str20);
            }
            String str21 = this.f404131u;
            if (str21 != null) {
                iD2 += gl5.a.j(16, str21);
            }
            c25 c25Var4 = this.f404132v;
            if (c25Var4 != null) {
                iD2 += gl5.a.i(17, c25Var4.computeSize());
            }
            String str22 = this.f404133w;
            return str22 != null ? iD2 + gl5.a.j(18, str22) : iD2;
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
        lk0 lk0Var = (lk0) objArr[1];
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
                    lk0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    lu3 lu3Var = new lu3();
                    if (bArr3 != null && bArr3.length > 0) {
                        lu3Var.parseFrom(bArr3);
                    }
                    lk0Var.f404117d.add(lu3Var);
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    c25 c25Var5 = new c25();
                    if (bArr4 != null && bArr4.length > 0) {
                        c25Var5.parseFrom(bArr4);
                    }
                    lk0Var.f404118e = c25Var5;
                }
                return 0;
            case 4:
                lk0Var.f404119f = aVar3.k(iIntValue);
                return 0;
            case 5:
                lk0Var.f404120g = aVar3.k(iIntValue);
                return 0;
            case 6:
                lk0Var.f404121h = aVar3.k(iIntValue);
                return 0;
            case 7:
                lk0Var.f404122i = aVar3.k(iIntValue);
                return 0;
            case 8:
                lk0Var.f404123m = aVar3.f(iIntValue);
                return 0;
            case 9:
                lk0Var.f404124n = aVar3.g(iIntValue);
                return 0;
            case 10:
                lk0Var.f404125o = aVar3.k(iIntValue);
                return 0;
            case 11:
                lk0Var.f404126p = aVar3.k(iIntValue);
                return 0;
            case 12:
                lk0Var.f404127q = aVar3.f(iIntValue);
                return 0;
            case 13:
                lk0Var.f404128r = aVar3.k(iIntValue);
                return 0;
            case 14:
                lk0Var.f404129s = aVar3.k(iIntValue);
                return 0;
            case 15:
                lk0Var.f404130t = aVar3.k(iIntValue);
                return 0;
            case 16:
                lk0Var.f404131u = aVar3.k(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    c25 c25Var6 = new c25();
                    if (bArr5 != null && bArr5.length > 0) {
                        c25Var6.parseFrom(bArr5);
                    }
                    lk0Var.f404132v = c25Var6;
                }
                return 0;
            case 18:
                lk0Var.f404133w = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
