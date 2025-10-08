package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class mo6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405060d;

    /* renamed from: e, reason: collision with root package name */
    public int f405061e;

    /* renamed from: f, reason: collision with root package name */
    public int f405062f;

    /* renamed from: g, reason: collision with root package name */
    public hq6 f405063g;

    /* renamed from: h, reason: collision with root package name */
    public hq6 f405064h;

    /* renamed from: i, reason: collision with root package name */
    public long f405065i;

    /* renamed from: m, reason: collision with root package name */
    public int f405066m;

    /* renamed from: n, reason: collision with root package name */
    public long f405067n;

    /* renamed from: o, reason: collision with root package name */
    public int f405068o;

    /* renamed from: p, reason: collision with root package name */
    public int f405069p;

    /* renamed from: q, reason: collision with root package name */
    public int f405070q;

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f405071r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public int f405072s;

    /* renamed from: t, reason: collision with root package name */
    public kp6 f405073t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mo6)) {
            return false;
        }
        mo6 mo6Var = (mo6) fVar;
        return oy0.f.a(this.BaseRequest, mo6Var.BaseRequest) && oy0.f.a(this.f405060d, mo6Var.f405060d) && oy0.f.a(Integer.valueOf(this.f405061e), Integer.valueOf(mo6Var.f405061e)) && oy0.f.a(Integer.valueOf(this.f405062f), Integer.valueOf(mo6Var.f405062f)) && oy0.f.a(this.f405063g, mo6Var.f405063g) && oy0.f.a(this.f405064h, mo6Var.f405064h) && oy0.f.a(Long.valueOf(this.f405065i), Long.valueOf(mo6Var.f405065i)) && oy0.f.a(Integer.valueOf(this.f405066m), Integer.valueOf(mo6Var.f405066m)) && oy0.f.a(Long.valueOf(this.f405067n), Long.valueOf(mo6Var.f405067n)) && oy0.f.a(Integer.valueOf(this.f405068o), Integer.valueOf(mo6Var.f405068o)) && oy0.f.a(Integer.valueOf(this.f405069p), Integer.valueOf(mo6Var.f405069p)) && oy0.f.a(Integer.valueOf(this.f405070q), Integer.valueOf(mo6Var.f405070q)) && oy0.f.a(this.f405071r, mo6Var.f405071r) && oy0.f.a(Integer.valueOf(this.f405072s), Integer.valueOf(mo6Var.f405072s)) && oy0.f.a(this.f405073t, mo6Var.f405073t);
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
            String str = this.f405060d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f405061e);
            aVar.e(4, this.f405062f);
            hq6 hq6Var = this.f405063g;
            if (hq6Var != null) {
                aVar.i(5, hq6Var.computeSize());
                this.f405063g.writeFields(aVar);
            }
            hq6 hq6Var2 = this.f405064h;
            if (hq6Var2 != null) {
                aVar.i(6, hq6Var2.computeSize());
                this.f405064h.writeFields(aVar);
            }
            aVar.h(7, this.f405065i);
            aVar.e(8, this.f405066m);
            aVar.h(9, this.f405067n);
            aVar.e(10, this.f405068o);
            aVar.e(11, this.f405069p);
            aVar.e(12, this.f405070q);
            aVar.g(13, 8, this.f405071r);
            aVar.e(14, this.f405072s);
            kp6 kp6Var = this.f405073t;
            if (kp6Var != null) {
                aVar.i(15, kp6Var.computeSize());
                this.f405073t.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str2 = this.f405060d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f405061e) + gl5.a.e(4, this.f405062f);
            hq6 hq6Var3 = this.f405063g;
            if (hq6Var3 != null) {
                iE += gl5.a.i(5, hq6Var3.computeSize());
            }
            hq6 hq6Var4 = this.f405064h;
            if (hq6Var4 != null) {
                iE += gl5.a.i(6, hq6Var4.computeSize());
            }
            int iH = iE + gl5.a.h(7, this.f405065i) + gl5.a.e(8, this.f405066m) + gl5.a.h(9, this.f405067n) + gl5.a.e(10, this.f405068o) + gl5.a.e(11, this.f405069p) + gl5.a.e(12, this.f405070q) + gl5.a.g(13, 8, this.f405071r) + gl5.a.e(14, this.f405072s);
            kp6 kp6Var2 = this.f405073t;
            return kp6Var2 != null ? iH + gl5.a.i(15, kp6Var2.computeSize()) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405071r.clear();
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
        mo6 mo6Var = (mo6) objArr[1];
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
                    mo6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                mo6Var.f405060d = aVar3.k(iIntValue);
                return 0;
            case 3:
                mo6Var.f405061e = aVar3.g(iIntValue);
                return 0;
            case 4:
                mo6Var.f405062f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    hq6 hq6Var5 = new hq6();
                    if (bArr3 != null && bArr3.length > 0) {
                        hq6Var5.parseFrom(bArr3);
                    }
                    mo6Var.f405063g = hq6Var5;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    hq6 hq6Var6 = new hq6();
                    if (bArr4 != null && bArr4.length > 0) {
                        hq6Var6.parseFrom(bArr4);
                    }
                    mo6Var.f405064h = hq6Var6;
                }
                return 0;
            case 7:
                mo6Var.f405065i = aVar3.i(iIntValue);
                return 0;
            case 8:
                mo6Var.f405066m = aVar3.g(iIntValue);
                return 0;
            case 9:
                mo6Var.f405067n = aVar3.i(iIntValue);
                return 0;
            case 10:
                mo6Var.f405068o = aVar3.g(iIntValue);
                return 0;
            case 11:
                mo6Var.f405069p = aVar3.g(iIntValue);
                return 0;
            case 12:
                mo6Var.f405070q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    yh4 yh4Var = new yh4();
                    if (bArr5 != null && bArr5.length > 0) {
                        yh4Var.parseFrom(bArr5);
                    }
                    mo6Var.f405071r.add(yh4Var);
                }
                return 0;
            case 14:
                mo6Var.f405072s = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    kp6 kp6Var3 = new kp6();
                    if (bArr6 != null && bArr6.length > 0) {
                        kp6Var3.parseFrom(bArr6);
                    }
                    mo6Var.f405073t = kp6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
