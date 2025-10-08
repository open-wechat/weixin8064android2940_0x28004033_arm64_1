package vv2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class w1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public h f386853d;

    /* renamed from: e, reason: collision with root package name */
    public String f386854e;

    /* renamed from: g, reason: collision with root package name */
    public n3 f386856g;

    /* renamed from: h, reason: collision with root package name */
    public c3 f386857h;

    /* renamed from: i, reason: collision with root package name */
    public y2 f386858i;

    /* renamed from: m, reason: collision with root package name */
    public r4 f386859m;

    /* renamed from: o, reason: collision with root package name */
    public d5 f386861o;

    /* renamed from: p, reason: collision with root package name */
    public b3 f386862p;

    /* renamed from: q, reason: collision with root package name */
    public w2 f386863q;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f386855f = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f386860n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) fVar;
        return oy0.f.a(this.BaseResponse, w1Var.BaseResponse) && oy0.f.a(this.f386853d, w1Var.f386853d) && oy0.f.a(this.f386854e, w1Var.f386854e) && oy0.f.a(this.f386855f, w1Var.f386855f) && oy0.f.a(this.f386856g, w1Var.f386856g) && oy0.f.a(this.f386857h, w1Var.f386857h) && oy0.f.a(this.f386858i, w1Var.f386858i) && oy0.f.a(this.f386859m, w1Var.f386859m) && oy0.f.a(this.f386860n, w1Var.f386860n) && oy0.f.a(this.f386861o, w1Var.f386861o) && oy0.f.a(this.f386862p, w1Var.f386862p) && oy0.f.a(this.f386863q, w1Var.f386863q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386860n;
        LinkedList linkedList2 = this.f386855f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            h hVar = this.f386853d;
            if (hVar != null) {
                aVar.i(2, hVar.computeSize());
                this.f386853d.writeFields(aVar);
            }
            String str = this.f386854e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList2);
            n3 n3Var = this.f386856g;
            if (n3Var != null) {
                aVar.i(5, n3Var.computeSize());
                this.f386856g.writeFields(aVar);
            }
            c3 c3Var = this.f386857h;
            if (c3Var != null) {
                aVar.i(7, c3Var.computeSize());
                this.f386857h.writeFields(aVar);
            }
            y2 y2Var = this.f386858i;
            if (y2Var != null) {
                aVar.i(8, y2Var.computeSize());
                this.f386858i.writeFields(aVar);
            }
            r4 r4Var = this.f386859m;
            if (r4Var != null) {
                aVar.i(9, r4Var.computeSize());
                this.f386859m.writeFields(aVar);
            }
            aVar.g(10, 8, linkedList);
            d5 d5Var = this.f386861o;
            if (d5Var != null) {
                aVar.i(11, d5Var.computeSize());
                this.f386861o.writeFields(aVar);
            }
            b3 b3Var = this.f386862p;
            if (b3Var != null) {
                aVar.i(12, b3Var.computeSize());
                this.f386862p.writeFields(aVar);
            }
            w2 w2Var = this.f386863q;
            if (w2Var != null) {
                aVar.i(13, w2Var.computeSize());
                this.f386863q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            h hVar2 = this.f386853d;
            if (hVar2 != null) {
                i17 += gl5.a.i(2, hVar2.computeSize());
            }
            String str2 = this.f386854e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList2);
            n3 n3Var2 = this.f386856g;
            if (n3Var2 != null) {
                iG += gl5.a.i(5, n3Var2.computeSize());
            }
            c3 c3Var2 = this.f386857h;
            if (c3Var2 != null) {
                iG += gl5.a.i(7, c3Var2.computeSize());
            }
            y2 y2Var2 = this.f386858i;
            if (y2Var2 != null) {
                iG += gl5.a.i(8, y2Var2.computeSize());
            }
            r4 r4Var2 = this.f386859m;
            if (r4Var2 != null) {
                iG += gl5.a.i(9, r4Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(10, 8, linkedList);
            d5 d5Var2 = this.f386861o;
            if (d5Var2 != null) {
                iG2 += gl5.a.i(11, d5Var2.computeSize());
            }
            b3 b3Var2 = this.f386862p;
            if (b3Var2 != null) {
                iG2 += gl5.a.i(12, b3Var2.computeSize());
            }
            w2 w2Var2 = this.f386863q;
            return w2Var2 != null ? iG2 + gl5.a.i(13, w2Var2.computeSize()) : iG2;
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
        w1 w1Var = (w1) objArr[1];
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
                    w1Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    h hVar3 = new h();
                    if (bArr3 != null && bArr3.length > 0) {
                        hVar3.parseFrom(bArr3);
                    }
                    w1Var.f386853d = hVar3;
                }
                return 0;
            case 3:
                w1Var.f386854e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    k0 k0Var = new k0();
                    if (bArr4 != null && bArr4.length > 0) {
                        k0Var.parseFrom(bArr4);
                    }
                    w1Var.f386855f.add(k0Var);
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    n3 n3Var3 = new n3();
                    if (bArr5 != null && bArr5.length > 0) {
                        n3Var3.parseFrom(bArr5);
                    }
                    w1Var.f386856g = n3Var3;
                }
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    c3 c3Var3 = new c3();
                    if (bArr6 != null && bArr6.length > 0) {
                        c3Var3.parseFrom(bArr6);
                    }
                    w1Var.f386857h = c3Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    y2 y2Var3 = new y2();
                    if (bArr7 != null && bArr7.length > 0) {
                        y2Var3.parseFrom(bArr7);
                    }
                    w1Var.f386858i = y2Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    r4 r4Var3 = new r4();
                    if (bArr8 != null && bArr8.length > 0) {
                        r4Var3.parseFrom(bArr8);
                    }
                    w1Var.f386859m = r4Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    l0 l0Var = new l0();
                    if (bArr9 != null && bArr9.length > 0) {
                        l0Var.parseFrom(bArr9);
                    }
                    w1Var.f386860n.add(l0Var);
                }
                return 0;
            case 11:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    d5 d5Var3 = new d5();
                    if (bArr10 != null && bArr10.length > 0) {
                        d5Var3.parseFrom(bArr10);
                    }
                    w1Var.f386861o = d5Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    b3 b3Var3 = new b3();
                    if (bArr11 != null && bArr11.length > 0) {
                        b3Var3.parseFrom(bArr11);
                    }
                    w1Var.f386862p = b3Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    w2 w2Var3 = new w2();
                    if (bArr12 != null && bArr12.length > 0) {
                        w2Var3.parseFrom(bArr12);
                    }
                    w1Var.f386863q = w2Var3;
                }
                return 0;
        }
    }
}
