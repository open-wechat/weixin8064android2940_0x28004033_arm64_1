package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public cm f244042d;

    /* renamed from: e, reason: collision with root package name */
    public um f244043e;

    /* renamed from: f, reason: collision with root package name */
    public wm f244044f;

    /* renamed from: g, reason: collision with root package name */
    public xm f244045g;

    /* renamed from: h, reason: collision with root package name */
    public an f244046h;

    /* renamed from: i, reason: collision with root package name */
    public bn f244047i;

    /* renamed from: m, reason: collision with root package name */
    public sm f244048m;

    /* renamed from: n, reason: collision with root package name */
    public tm f244049n;

    /* renamed from: o, reason: collision with root package name */
    public zm f244050o;

    /* renamed from: p, reason: collision with root package name */
    public vm f244051p;

    /* renamed from: q, reason: collision with root package name */
    public ym f244052q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f244053r = new boolean[15];

    static {
        new rm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rm parseFrom(byte[] bArr) {
        return (rm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rm)) {
            return false;
        }
        rm rmVar = (rm) fVar;
        return oy0.f.a(this.f244042d, rmVar.f244042d) && oy0.f.a(this.f244043e, rmVar.f244043e) && oy0.f.a(this.f244044f, rmVar.f244044f) && oy0.f.a(this.f244045g, rmVar.f244045g) && oy0.f.a(this.f244046h, rmVar.f244046h) && oy0.f.a(this.f244047i, rmVar.f244047i) && oy0.f.a(this.f244048m, rmVar.f244048m) && oy0.f.a(this.f244049n, rmVar.f244049n) && oy0.f.a(this.f244050o, rmVar.f244050o) && oy0.f.a(this.f244051p, rmVar.f244051p) && oy0.f.a(this.f244052q, rmVar.f244052q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f244053r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            cm cmVar = this.f244042d;
            if (cmVar != null && zArr[1]) {
                aVar.i(1, cmVar.computeSize());
                this.f244042d.writeFields(aVar);
            }
            um umVar = this.f244043e;
            if (umVar != null && zArr[2]) {
                aVar.i(2, umVar.computeSize());
                this.f244043e.writeFields(aVar);
            }
            wm wmVar = this.f244044f;
            if (wmVar != null && zArr[3]) {
                aVar.i(3, wmVar.computeSize());
                this.f244044f.writeFields(aVar);
            }
            xm xmVar = this.f244045g;
            if (xmVar != null && zArr[4]) {
                aVar.i(4, xmVar.computeSize());
                this.f244045g.writeFields(aVar);
            }
            an anVar = this.f244046h;
            if (anVar != null && zArr[5]) {
                aVar.i(5, anVar.computeSize());
                this.f244046h.writeFields(aVar);
            }
            bn bnVar = this.f244047i;
            if (bnVar != null && zArr[6]) {
                aVar.i(6, bnVar.computeSize());
                this.f244047i.writeFields(aVar);
            }
            sm smVar = this.f244048m;
            if (smVar != null && zArr[7]) {
                aVar.i(7, smVar.computeSize());
                this.f244048m.writeFields(aVar);
            }
            tm tmVar = this.f244049n;
            if (tmVar != null && zArr[8]) {
                aVar.i(8, tmVar.computeSize());
                this.f244049n.writeFields(aVar);
            }
            zm zmVar = this.f244050o;
            if (zmVar != null && zArr[9]) {
                aVar.i(9, zmVar.computeSize());
                this.f244050o.writeFields(aVar);
            }
            vm vmVar = this.f244051p;
            if (vmVar != null && zArr[10]) {
                aVar.i(10, vmVar.computeSize());
                this.f244051p.writeFields(aVar);
            }
            ym ymVar = this.f244052q;
            if (ymVar != null && zArr[14]) {
                aVar.i(14, ymVar.computeSize());
                this.f244052q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            cm cmVar2 = this.f244042d;
            if (cmVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, cmVar2.computeSize());
            }
            um umVar2 = this.f244043e;
            if (umVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, umVar2.computeSize());
            }
            wm wmVar2 = this.f244044f;
            if (wmVar2 != null && zArr[3]) {
                i17 += gl5.a.i(3, wmVar2.computeSize());
            }
            xm xmVar2 = this.f244045g;
            if (xmVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, xmVar2.computeSize());
            }
            an anVar2 = this.f244046h;
            if (anVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, anVar2.computeSize());
            }
            bn bnVar2 = this.f244047i;
            if (bnVar2 != null && zArr[6]) {
                i17 += gl5.a.i(6, bnVar2.computeSize());
            }
            sm smVar2 = this.f244048m;
            if (smVar2 != null && zArr[7]) {
                i17 += gl5.a.i(7, smVar2.computeSize());
            }
            tm tmVar2 = this.f244049n;
            if (tmVar2 != null && zArr[8]) {
                i17 += gl5.a.i(8, tmVar2.computeSize());
            }
            zm zmVar2 = this.f244050o;
            if (zmVar2 != null && zArr[9]) {
                i17 += gl5.a.i(9, zmVar2.computeSize());
            }
            vm vmVar2 = this.f244051p;
            if (vmVar2 != null && zArr[10]) {
                i17 += gl5.a.i(10, vmVar2.computeSize());
            }
            ym ymVar2 = this.f244052q;
            return (ymVar2 == null || !zArr[14]) ? i17 : i17 + gl5.a.i(14, ymVar2.computeSize());
        }
        if (i16 == 2) {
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
        if (iIntValue == 14) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ym ymVar3 = new ym();
                if (bArr != null && bArr.length > 0) {
                    ymVar3.parseFrom(bArr);
                }
                this.f244052q = ymVar3;
            }
            zArr[14] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    cm cmVar3 = new cm();
                    if (bArr2 != null && bArr2.length > 0) {
                        cmVar3.parseFrom(bArr2);
                    }
                    this.f244042d = cmVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    um umVar3 = new um();
                    if (bArr3 != null && bArr3.length > 0) {
                        umVar3.parseFrom(bArr3);
                    }
                    this.f244043e = umVar3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    wm wmVar3 = new wm();
                    if (bArr4 != null && bArr4.length > 0) {
                        wmVar3.parseFrom(bArr4);
                    }
                    this.f244044f = wmVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    xm xmVar3 = new xm();
                    if (bArr5 != null && bArr5.length > 0) {
                        xmVar3.parseFrom(bArr5);
                    }
                    this.f244045g = xmVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    an anVar3 = new an();
                    if (bArr6 != null && bArr6.length > 0) {
                        anVar3.parseFrom(bArr6);
                    }
                    this.f244046h = anVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    bn bnVar3 = new bn();
                    if (bArr7 != null && bArr7.length > 0) {
                        bnVar3.parseFrom(bArr7);
                    }
                    this.f244047i = bnVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    sm smVar3 = new sm();
                    if (bArr8 != null && bArr8.length > 0) {
                        smVar3.parseFrom(bArr8);
                    }
                    this.f244048m = smVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    tm tmVar3 = new tm();
                    if (bArr9 != null && bArr9.length > 0) {
                        tmVar3.parseFrom(bArr9);
                    }
                    this.f244049n = tmVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    zm zmVar3 = new zm();
                    if (bArr10 != null && bArr10.length > 0) {
                        zmVar3.parseFrom(bArr10);
                    }
                    this.f244050o = zmVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    vm vmVar3 = new vm();
                    if (bArr11 != null && bArr11.length > 0) {
                        vmVar3.parseFrom(bArr11);
                    }
                    this.f244051p = vmVar3;
                }
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
