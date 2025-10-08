package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vf extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public f9 f245488d;

    /* renamed from: e */
    public int f245489e;

    /* renamed from: f */
    public int f245490f;

    /* renamed from: g */
    public int f245491g;

    /* renamed from: h */
    public int f245492h;

    /* renamed from: i */
    public df f245493i;

    /* renamed from: m */
    public String f245494m;

    /* renamed from: n */
    public int f245495n;

    /* renamed from: o */
    public String f245496o;

    /* renamed from: p */
    public com.tencent.mm.protobuf.g f245497p;

    /* renamed from: q */
    public boolean f245498q;

    /* renamed from: s */
    public long f245500s;

    /* renamed from: t */
    public long f245501t;

    /* renamed from: u */
    public aw f245502u;

    /* renamed from: v */
    public bf f245503v;

    /* renamed from: w */
    public wf f245504w;

    /* renamed from: x */
    public sg f245505x;

    /* renamed from: r */
    public final LinkedList f245499r = new LinkedList();

    /* renamed from: y */
    public final boolean[] f245506y = new boolean[24];

    static {
        new vf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public vf parseFrom(byte[] bArr) {
        return (vf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vf)) {
            return false;
        }
        vf vfVar = (vf) fVar;
        return oy0.f.a(this.f245488d, vfVar.f245488d) && oy0.f.a(Integer.valueOf(this.f245489e), Integer.valueOf(vfVar.f245489e)) && oy0.f.a(Integer.valueOf(this.f245490f), Integer.valueOf(vfVar.f245490f)) && oy0.f.a(Integer.valueOf(this.f245491g), Integer.valueOf(vfVar.f245491g)) && oy0.f.a(Integer.valueOf(this.f245492h), Integer.valueOf(vfVar.f245492h)) && oy0.f.a(this.f245493i, vfVar.f245493i) && oy0.f.a(this.f245494m, vfVar.f245494m) && oy0.f.a(Integer.valueOf(this.f245495n), Integer.valueOf(vfVar.f245495n)) && oy0.f.a(this.f245496o, vfVar.f245496o) && oy0.f.a(this.f245497p, vfVar.f245497p) && oy0.f.a(Boolean.valueOf(this.f245498q), Boolean.valueOf(vfVar.f245498q)) && oy0.f.a(this.f245499r, vfVar.f245499r) && oy0.f.a(Long.valueOf(this.f245500s), Long.valueOf(vfVar.f245500s)) && oy0.f.a(Long.valueOf(this.f245501t), Long.valueOf(vfVar.f245501t)) && oy0.f.a(this.f245502u, vfVar.f245502u) && oy0.f.a(this.f245503v, vfVar.f245503v) && oy0.f.a(this.f245504w, vfVar.f245504w) && oy0.f.a(this.f245505x, vfVar.f245505x);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245499r;
        int iA = 0;
        boolean[] zArr = this.f245506y;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f9 f9Var = this.f245488d;
            if (f9Var != null && zArr[1]) {
                aVar.i(1, f9Var.computeSize());
                this.f245488d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245489e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245490f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245491g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245492h);
            }
            df dfVar = this.f245493i;
            if (dfVar != null && zArr[6]) {
                aVar.i(6, dfVar.computeSize());
                this.f245493i.writeFields(aVar);
            }
            String str = this.f245494m;
            if (str != null && zArr[9]) {
                aVar.j(9, str);
            }
            if (zArr[10]) {
                aVar.e(10, this.f245495n);
            }
            String str2 = this.f245496o;
            if (str2 != null && zArr[11]) {
                aVar.j(11, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f245497p;
            if (gVar != null && zArr[12]) {
                aVar.b(12, gVar);
            }
            if (zArr[13]) {
                aVar.a(13, this.f245498q);
            }
            aVar.g(14, 8, linkedList);
            if (zArr[16]) {
                aVar.h(16, this.f245500s);
            }
            if (zArr[18]) {
                aVar.h(18, this.f245501t);
            }
            aw awVar = this.f245502u;
            if (awVar != null && zArr[19]) {
                aVar.i(19, awVar.computeSize());
                this.f245502u.writeFields(aVar);
            }
            bf bfVar = this.f245503v;
            if (bfVar != null && zArr[21]) {
                aVar.i(21, bfVar.computeSize());
                this.f245503v.writeFields(aVar);
            }
            wf wfVar = this.f245504w;
            if (wfVar != null && zArr[22]) {
                aVar.i(22, wfVar.computeSize());
                this.f245504w.writeFields(aVar);
            }
            sg sgVar = this.f245505x;
            if (sgVar != null && zArr[23]) {
                aVar.i(23, sgVar.computeSize());
                this.f245505x.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            f9 f9Var2 = this.f245488d;
            if (f9Var2 != null && zArr[1]) {
                iA = gl5.a.i(1, f9Var2.computeSize()) + 0;
            }
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f245489e);
            }
            if (zArr[3]) {
                iA += gl5.a.e(3, this.f245490f);
            }
            if (zArr[4]) {
                iA += gl5.a.e(4, this.f245491g);
            }
            if (zArr[5]) {
                iA += gl5.a.e(5, this.f245492h);
            }
            df dfVar2 = this.f245493i;
            if (dfVar2 != null && zArr[6]) {
                iA += gl5.a.i(6, dfVar2.computeSize());
            }
            String str3 = this.f245494m;
            if (str3 != null && zArr[9]) {
                iA += gl5.a.j(9, str3);
            }
            if (zArr[10]) {
                iA += gl5.a.e(10, this.f245495n);
            }
            String str4 = this.f245496o;
            if (str4 != null && zArr[11]) {
                iA += gl5.a.j(11, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245497p;
            if (gVar2 != null && zArr[12]) {
                iA += gl5.a.b(12, gVar2);
            }
            if (zArr[13]) {
                iA += gl5.a.a(13, this.f245498q);
            }
            int iG = iA + gl5.a.g(14, 8, linkedList);
            if (zArr[16]) {
                iG += gl5.a.h(16, this.f245500s);
            }
            if (zArr[18]) {
                iG += gl5.a.h(18, this.f245501t);
            }
            aw awVar2 = this.f245502u;
            if (awVar2 != null && zArr[19]) {
                iG += gl5.a.i(19, awVar2.computeSize());
            }
            bf bfVar2 = this.f245503v;
            if (bfVar2 != null && zArr[21]) {
                iG += gl5.a.i(21, bfVar2.computeSize());
            }
            wf wfVar2 = this.f245504w;
            if (wfVar2 != null && zArr[22]) {
                iG += gl5.a.i(22, wfVar2.computeSize());
            }
            sg sgVar2 = this.f245505x;
            return (sgVar2 == null || !zArr[23]) ? iG : iG + gl5.a.i(23, sgVar2.computeSize());
        }
        if (i16 == 2) {
            linkedList.clear();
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f9 f9Var3 = new f9();
                    if (bArr != null && bArr.length > 0) {
                        f9Var3.parseFrom(bArr);
                    }
                    this.f245488d = f9Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f245489e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245490f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245491g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245492h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    df dfVar3 = new df();
                    if (bArr2 != null && bArr2.length > 0) {
                        dfVar3.parseFrom(bArr2);
                    }
                    this.f245493i = dfVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
            case 8:
            case 15:
            case 17:
            case 20:
            default:
                return -1;
            case 9:
                this.f245494m = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245495n = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245496o = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245497p = aVar3.d(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f245498q = aVar3.c(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    df dfVar4 = new df();
                    if (bArr3 != null && bArr3.length > 0) {
                        dfVar4.parseFrom(bArr3);
                    }
                    linkedList.add(dfVar4);
                }
                zArr[14] = true;
                return 0;
            case 16:
                this.f245500s = aVar3.i(iIntValue);
                zArr[16] = true;
                return 0;
            case 18:
                this.f245501t = aVar3.i(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    aw awVar3 = new aw();
                    if (bArr4 != null && bArr4.length > 0) {
                        awVar3.parseFrom(bArr4);
                    }
                    this.f245502u = awVar3;
                }
                zArr[19] = true;
                return 0;
            case 21:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    bf bfVar3 = new bf();
                    if (bArr5 != null && bArr5.length > 0) {
                        bfVar3.parseFrom(bArr5);
                    }
                    this.f245503v = bfVar3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    wf wfVar3 = new wf();
                    if (bArr6 != null && bArr6.length > 0) {
                        wfVar3.parseFrom(bArr6);
                    }
                    this.f245504w = wfVar3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    sg sgVar3 = new sg();
                    if (bArr7 != null && bArr7.length > 0) {
                        sgVar3.parseFrom(bArr7);
                    }
                    this.f245505x = sgVar3;
                }
                zArr[23] = true;
                return 0;
        }
    }
}
