package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nw0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f406071d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406072e;

    /* renamed from: f, reason: collision with root package name */
    public long f406073f;

    /* renamed from: g, reason: collision with root package name */
    public int f406074g;

    /* renamed from: h, reason: collision with root package name */
    public float f406075h;

    /* renamed from: i, reason: collision with root package name */
    public float f406076i;

    /* renamed from: m, reason: collision with root package name */
    public String f406077m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f406078n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f406079o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public is0 f406080p;

    /* renamed from: q, reason: collision with root package name */
    public int f406081q;

    /* renamed from: r, reason: collision with root package name */
    public int f406082r;

    /* renamed from: s, reason: collision with root package name */
    public long f406083s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nw0)) {
            return false;
        }
        nw0 nw0Var = (nw0) fVar;
        return oy0.f.a(this.BaseRequest, nw0Var.BaseRequest) && oy0.f.a(this.f406071d, nw0Var.f406071d) && oy0.f.a(this.f406072e, nw0Var.f406072e) && oy0.f.a(Long.valueOf(this.f406073f), Long.valueOf(nw0Var.f406073f)) && oy0.f.a(Integer.valueOf(this.f406074g), Integer.valueOf(nw0Var.f406074g)) && oy0.f.a(Float.valueOf(this.f406075h), Float.valueOf(nw0Var.f406075h)) && oy0.f.a(Float.valueOf(this.f406076i), Float.valueOf(nw0Var.f406076i)) && oy0.f.a(this.f406077m, nw0Var.f406077m) && oy0.f.a(this.f406078n, nw0Var.f406078n) && oy0.f.a(this.f406079o, nw0Var.f406079o) && oy0.f.a(this.f406080p, nw0Var.f406080p) && oy0.f.a(Integer.valueOf(this.f406081q), Integer.valueOf(nw0Var.f406081q)) && oy0.f.a(Integer.valueOf(this.f406082r), Integer.valueOf(nw0Var.f406082r)) && oy0.f.a(Long.valueOf(this.f406083s), Long.valueOf(nw0Var.f406083s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406079o;
        LinkedList linkedList2 = this.f406078n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            rq0 rq0Var = this.f406071d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f406071d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f406072e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.h(4, this.f406073f);
            aVar.e(5, this.f406074g);
            aVar.d(6, this.f406075h);
            aVar.d(7, this.f406076i);
            String str = this.f406077m;
            if (str != null) {
                aVar.j(8, str);
            }
            aVar.g(9, 8, linkedList2);
            aVar.g(10, 8, linkedList);
            is0 is0Var = this.f406080p;
            if (is0Var != null) {
                aVar.i(11, is0Var.computeSize());
                this.f406080p.writeFields(aVar);
            }
            aVar.e(12, this.f406081q);
            aVar.e(13, this.f406082r);
            aVar.h(14, this.f406083s);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            rq0 rq0Var2 = this.f406071d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f406072e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iH = i17 + gl5.a.h(4, this.f406073f) + gl5.a.e(5, this.f406074g) + gl5.a.d(6, this.f406075h) + gl5.a.d(7, this.f406076i);
            String str2 = this.f406077m;
            if (str2 != null) {
                iH += gl5.a.j(8, str2);
            }
            int iG = iH + gl5.a.g(9, 8, linkedList2) + gl5.a.g(10, 8, linkedList);
            is0 is0Var2 = this.f406080p;
            if (is0Var2 != null) {
                iG += gl5.a.i(11, is0Var2.computeSize());
            }
            return iG + gl5.a.e(12, this.f406081q) + gl5.a.e(13, this.f406082r) + gl5.a.h(14, this.f406083s);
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
        nw0 nw0Var = (nw0) objArr[1];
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
                    nw0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr3 != null && bArr3.length > 0) {
                        rq0Var3.parseFrom(bArr3);
                    }
                    nw0Var.f406071d = rq0Var3;
                }
                return 0;
            case 3:
                nw0Var.f406072e = aVar3.d(iIntValue);
                return 0;
            case 4:
                nw0Var.f406073f = aVar3.i(iIntValue);
                return 0;
            case 5:
                nw0Var.f406074g = aVar3.g(iIntValue);
                return 0;
            case 6:
                nw0Var.f406075h = aVar3.f(iIntValue);
                return 0;
            case 7:
                nw0Var.f406076i = aVar3.f(iIntValue);
                return 0;
            case 8:
                nw0Var.f406077m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    u06 u06Var = new u06();
                    if (bArr4 != null && bArr4.length > 0) {
                        u06Var.parseFrom(bArr4);
                    }
                    nw0Var.f406078n.add(u06Var);
                }
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    js2 js2Var = new js2();
                    if (bArr5 != null && bArr5.length > 0) {
                        js2Var.parseFrom(bArr5);
                    }
                    nw0Var.f406079o.add(js2Var);
                }
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    is0 is0Var3 = new is0();
                    if (bArr6 != null && bArr6.length > 0) {
                        is0Var3.parseFrom(bArr6);
                    }
                    nw0Var.f406080p = is0Var3;
                }
                return 0;
            case 12:
                nw0Var.f406081q = aVar3.g(iIntValue);
                return 0;
            case 13:
                nw0Var.f406082r = aVar3.g(iIntValue);
                return 0;
            case 14:
                nw0Var.f406083s = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
