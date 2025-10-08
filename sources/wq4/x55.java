package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class x55 extends yf5 {

    /* renamed from: d */
    public long f414035d;

    /* renamed from: e */
    public int f414036e;

    /* renamed from: f */
    public long f414037f;

    /* renamed from: g */
    public int f414038g;

    /* renamed from: h */
    public long f414039h;

    /* renamed from: i */
    public int f414040i;

    /* renamed from: m */
    public final LinkedList f414041m = new LinkedList();

    /* renamed from: n */
    public String f414042n;

    /* renamed from: o */
    public String f414043o;

    /* renamed from: p */
    public String f414044p;

    /* renamed from: q */
    public String f414045q;

    /* renamed from: r */
    public int f414046r;

    /* renamed from: s */
    public String f414047s;

    /* renamed from: t */
    public int f414048t;

    /* renamed from: u */
    public String f414049u;

    /* renamed from: v */
    public int f414050v;

    /* renamed from: w */
    public int f414051w;

    /* renamed from: x */
    public int f414052x;

    /* renamed from: y */
    public String f414053y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x55)) {
            return false;
        }
        x55 x55Var = (x55) fVar;
        return oy0.f.a(this.BaseResponse, x55Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f414035d), Long.valueOf(x55Var.f414035d)) && oy0.f.a(Integer.valueOf(this.f414036e), Integer.valueOf(x55Var.f414036e)) && oy0.f.a(Long.valueOf(this.f414037f), Long.valueOf(x55Var.f414037f)) && oy0.f.a(Integer.valueOf(this.f414038g), Integer.valueOf(x55Var.f414038g)) && oy0.f.a(Long.valueOf(this.f414039h), Long.valueOf(x55Var.f414039h)) && oy0.f.a(Integer.valueOf(this.f414040i), Integer.valueOf(x55Var.f414040i)) && oy0.f.a(this.f414041m, x55Var.f414041m) && oy0.f.a(this.f414042n, x55Var.f414042n) && oy0.f.a(this.f414043o, x55Var.f414043o) && oy0.f.a(this.f414044p, x55Var.f414044p) && oy0.f.a(this.f414045q, x55Var.f414045q) && oy0.f.a(Integer.valueOf(this.f414046r), Integer.valueOf(x55Var.f414046r)) && oy0.f.a(this.f414047s, x55Var.f414047s) && oy0.f.a(Integer.valueOf(this.f414048t), Integer.valueOf(x55Var.f414048t)) && oy0.f.a(this.f414049u, x55Var.f414049u) && oy0.f.a(Integer.valueOf(this.f414050v), Integer.valueOf(x55Var.f414050v)) && oy0.f.a(Integer.valueOf(this.f414051w), Integer.valueOf(x55Var.f414051w)) && oy0.f.a(Integer.valueOf(this.f414052x), Integer.valueOf(x55Var.f414052x)) && oy0.f.a(this.f414053y, x55Var.f414053y);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414041m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.h(2, this.f414035d);
            aVar.e(3, this.f414036e);
            aVar.h(4, this.f414037f);
            aVar.e(5, this.f414038g);
            aVar.h(6, this.f414039h);
            aVar.e(9, this.f414040i);
            aVar.g(10, 8, linkedList);
            String str = this.f414042n;
            if (str != null) {
                aVar.j(11, str);
            }
            String str2 = this.f414043o;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            String str3 = this.f414044p;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            String str4 = this.f414045q;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            aVar.e(15, this.f414046r);
            String str5 = this.f414047s;
            if (str5 != null) {
                aVar.j(16, str5);
            }
            aVar.e(17, this.f414048t);
            String str6 = this.f414049u;
            if (str6 != null) {
                aVar.j(18, str6);
            }
            aVar.e(19, this.f414050v);
            aVar.e(20, this.f414051w);
            aVar.e(21, this.f414052x);
            String str7 = this.f414053y;
            if (str7 != null) {
                aVar.j(22, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.h(2, this.f414035d) + gl5.a.e(3, this.f414036e) + gl5.a.h(4, this.f414037f) + gl5.a.e(5, this.f414038g) + gl5.a.h(6, this.f414039h) + gl5.a.e(9, this.f414040i) + gl5.a.g(10, 8, linkedList);
            String str8 = this.f414042n;
            if (str8 != null) {
                i17 += gl5.a.j(11, str8);
            }
            String str9 = this.f414043o;
            if (str9 != null) {
                i17 += gl5.a.j(12, str9);
            }
            String str10 = this.f414044p;
            if (str10 != null) {
                i17 += gl5.a.j(13, str10);
            }
            String str11 = this.f414045q;
            if (str11 != null) {
                i17 += gl5.a.j(14, str11);
            }
            int iE = i17 + gl5.a.e(15, this.f414046r);
            String str12 = this.f414047s;
            if (str12 != null) {
                iE += gl5.a.j(16, str12);
            }
            int iE2 = iE + gl5.a.e(17, this.f414048t);
            String str13 = this.f414049u;
            if (str13 != null) {
                iE2 += gl5.a.j(18, str13);
            }
            int iE3 = iE2 + gl5.a.e(19, this.f414050v) + gl5.a.e(20, this.f414051w) + gl5.a.e(21, this.f414052x);
            String str14 = this.f414053y;
            return str14 != null ? iE3 + gl5.a.j(22, str14) : iE3;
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
        x55 x55Var = (x55) objArr[1];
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
                    x55Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                x55Var.f414035d = aVar3.i(iIntValue);
                return 0;
            case 3:
                x55Var.f414036e = aVar3.g(iIntValue);
                return 0;
            case 4:
                x55Var.f414037f = aVar3.i(iIntValue);
                return 0;
            case 5:
                x55Var.f414038g = aVar3.g(iIntValue);
                return 0;
            case 6:
                x55Var.f414039h = aVar3.i(iIntValue);
                return 0;
            case 7:
            case 8:
            default:
                return -1;
            case 9:
                x55Var.f414040i = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    bl3 bl3Var = new bl3();
                    if (bArr3 != null && bArr3.length > 0) {
                        bl3Var.parseFrom(bArr3);
                    }
                    x55Var.f414041m.add(bl3Var);
                }
                return 0;
            case 11:
                x55Var.f414042n = aVar3.k(iIntValue);
                return 0;
            case 12:
                x55Var.f414043o = aVar3.k(iIntValue);
                return 0;
            case 13:
                x55Var.f414044p = aVar3.k(iIntValue);
                return 0;
            case 14:
                x55Var.f414045q = aVar3.k(iIntValue);
                return 0;
            case 15:
                x55Var.f414046r = aVar3.g(iIntValue);
                return 0;
            case 16:
                x55Var.f414047s = aVar3.k(iIntValue);
                return 0;
            case 17:
                x55Var.f414048t = aVar3.g(iIntValue);
                return 0;
            case 18:
                x55Var.f414049u = aVar3.k(iIntValue);
                return 0;
            case 19:
                x55Var.f414050v = aVar3.g(iIntValue);
                return 0;
            case 20:
                x55Var.f414051w = aVar3.g(iIntValue);
                return 0;
            case 21:
                x55Var.f414052x = aVar3.g(iIntValue);
                return 0;
            case 22:
                x55Var.f414053y = aVar3.k(iIntValue);
                return 0;
        }
    }
}
