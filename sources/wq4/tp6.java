package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class tp6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f410927d;

    /* renamed from: e, reason: collision with root package name */
    public int f410928e;

    /* renamed from: g, reason: collision with root package name */
    public hq6 f410930g;

    /* renamed from: h, reason: collision with root package name */
    public hq6 f410931h;

    /* renamed from: i, reason: collision with root package name */
    public int f410932i;

    /* renamed from: m, reason: collision with root package name */
    public int f410933m;

    /* renamed from: n, reason: collision with root package name */
    public int f410934n;

    /* renamed from: o, reason: collision with root package name */
    public long f410935o;

    /* renamed from: p, reason: collision with root package name */
    public int f410936p;

    /* renamed from: q, reason: collision with root package name */
    public long f410937q;

    /* renamed from: r, reason: collision with root package name */
    public int f410938r;

    /* renamed from: s, reason: collision with root package name */
    public int f410939s;

    /* renamed from: t, reason: collision with root package name */
    public int f410940t;

    /* renamed from: u, reason: collision with root package name */
    public int f410941u;

    /* renamed from: w, reason: collision with root package name */
    public int f410943w;

    /* renamed from: x, reason: collision with root package name */
    public kp6 f410944x;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f410929f = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public LinkedList f410942v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tp6)) {
            return false;
        }
        tp6 tp6Var = (tp6) fVar;
        return oy0.f.a(this.BaseRequest, tp6Var.BaseRequest) && oy0.f.a(this.f410927d, tp6Var.f410927d) && oy0.f.a(Integer.valueOf(this.f410928e), Integer.valueOf(tp6Var.f410928e)) && oy0.f.a(this.f410929f, tp6Var.f410929f) && oy0.f.a(this.f410930g, tp6Var.f410930g) && oy0.f.a(this.f410931h, tp6Var.f410931h) && oy0.f.a(Integer.valueOf(this.f410932i), Integer.valueOf(tp6Var.f410932i)) && oy0.f.a(Integer.valueOf(this.f410933m), Integer.valueOf(tp6Var.f410933m)) && oy0.f.a(Integer.valueOf(this.f410934n), Integer.valueOf(tp6Var.f410934n)) && oy0.f.a(Long.valueOf(this.f410935o), Long.valueOf(tp6Var.f410935o)) && oy0.f.a(Integer.valueOf(this.f410936p), Integer.valueOf(tp6Var.f410936p)) && oy0.f.a(Long.valueOf(this.f410937q), Long.valueOf(tp6Var.f410937q)) && oy0.f.a(Integer.valueOf(this.f410938r), Integer.valueOf(tp6Var.f410938r)) && oy0.f.a(Integer.valueOf(this.f410939s), Integer.valueOf(tp6Var.f410939s)) && oy0.f.a(Integer.valueOf(this.f410940t), Integer.valueOf(tp6Var.f410940t)) && oy0.f.a(Integer.valueOf(this.f410941u), Integer.valueOf(tp6Var.f410941u)) && oy0.f.a(this.f410942v, tp6Var.f410942v) && oy0.f.a(Integer.valueOf(this.f410943w), Integer.valueOf(tp6Var.f410943w)) && oy0.f.a(this.f410944x, tp6Var.f410944x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f410927d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f410928e);
            aVar.g(4, 8, this.f410929f);
            hq6 hq6Var = this.f410930g;
            if (hq6Var != null) {
                aVar.i(6, hq6Var.computeSize());
                this.f410930g.writeFields(aVar);
            }
            hq6 hq6Var2 = this.f410931h;
            if (hq6Var2 != null) {
                aVar.i(7, hq6Var2.computeSize());
                this.f410931h.writeFields(aVar);
            }
            aVar.e(8, this.f410932i);
            aVar.e(9, this.f410933m);
            aVar.e(10, this.f410934n);
            aVar.h(11, this.f410935o);
            aVar.e(12, this.f410936p);
            aVar.h(13, this.f410937q);
            aVar.e(14, this.f410938r);
            aVar.e(15, this.f410939s);
            aVar.e(16, this.f410940t);
            aVar.e(17, this.f410941u);
            aVar.g(18, 8, this.f410942v);
            aVar.e(19, this.f410943w);
            kp6 kp6Var = this.f410944x;
            if (kp6Var != null) {
                aVar.i(20, kp6Var.computeSize());
                this.f410944x.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str2 = this.f410927d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f410928e) + gl5.a.g(4, 8, this.f410929f);
            hq6 hq6Var3 = this.f410930g;
            if (hq6Var3 != null) {
                iE += gl5.a.i(6, hq6Var3.computeSize());
            }
            hq6 hq6Var4 = this.f410931h;
            if (hq6Var4 != null) {
                iE += gl5.a.i(7, hq6Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f410932i) + gl5.a.e(9, this.f410933m) + gl5.a.e(10, this.f410934n) + gl5.a.h(11, this.f410935o) + gl5.a.e(12, this.f410936p) + gl5.a.h(13, this.f410937q) + gl5.a.e(14, this.f410938r) + gl5.a.e(15, this.f410939s) + gl5.a.e(16, this.f410940t) + gl5.a.e(17, this.f410941u) + gl5.a.g(18, 8, this.f410942v) + gl5.a.e(19, this.f410943w);
            kp6 kp6Var2 = this.f410944x;
            return kp6Var2 != null ? iE2 + gl5.a.i(20, kp6Var2.computeSize()) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410929f.clear();
            this.f410942v.clear();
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
        tp6 tp6Var = (tp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    tp6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                tp6Var.f410927d = aVar3.k(iIntValue);
                return 0;
            case 3:
                tp6Var.f410928e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var.b(bArr3);
                    }
                    tp6Var.f410929f.add(oh5Var);
                }
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    hq6 hq6Var5 = new hq6();
                    if (bArr4 != null && bArr4.length > 0) {
                        hq6Var5.parseFrom(bArr4);
                    }
                    tp6Var.f410930g = hq6Var5;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    hq6 hq6Var6 = new hq6();
                    if (bArr5 != null && bArr5.length > 0) {
                        hq6Var6.parseFrom(bArr5);
                    }
                    tp6Var.f410931h = hq6Var6;
                }
                return 0;
            case 8:
                tp6Var.f410932i = aVar3.g(iIntValue);
                return 0;
            case 9:
                tp6Var.f410933m = aVar3.g(iIntValue);
                return 0;
            case 10:
                tp6Var.f410934n = aVar3.g(iIntValue);
                return 0;
            case 11:
                tp6Var.f410935o = aVar3.i(iIntValue);
                return 0;
            case 12:
                tp6Var.f410936p = aVar3.g(iIntValue);
                return 0;
            case 13:
                tp6Var.f410937q = aVar3.i(iIntValue);
                return 0;
            case 14:
                tp6Var.f410938r = aVar3.g(iIntValue);
                return 0;
            case 15:
                tp6Var.f410939s = aVar3.g(iIntValue);
                return 0;
            case 16:
                tp6Var.f410940t = aVar3.g(iIntValue);
                return 0;
            case 17:
                tp6Var.f410941u = aVar3.g(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    yh4 yh4Var = new yh4();
                    if (bArr6 != null && bArr6.length > 0) {
                        yh4Var.parseFrom(bArr6);
                    }
                    tp6Var.f410942v.add(yh4Var);
                }
                return 0;
            case 19:
                tp6Var.f410943w = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    kp6 kp6Var3 = new kp6();
                    if (bArr7 != null && bArr7.length > 0) {
                        kp6Var3.parseFrom(bArr7);
                    }
                    tp6Var.f410944x = kp6Var3;
                }
                return 0;
        }
    }
}
