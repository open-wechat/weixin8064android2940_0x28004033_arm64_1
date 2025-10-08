package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class bb extends yf5 {
    public oa0 A;
    public ra0 B;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238548e;

    /* renamed from: f, reason: collision with root package name */
    public int f238549f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238550g;

    /* renamed from: h, reason: collision with root package name */
    public ao f238551h;

    /* renamed from: i, reason: collision with root package name */
    public String f238552i;

    /* renamed from: o, reason: collision with root package name */
    public zh f238555o;

    /* renamed from: p, reason: collision with root package name */
    public kp f238556p;

    /* renamed from: q, reason: collision with root package name */
    public x7 f238557q;

    /* renamed from: r, reason: collision with root package name */
    public String f238558r;

    /* renamed from: s, reason: collision with root package name */
    public lp f238559s;

    /* renamed from: t, reason: collision with root package name */
    public ku f238560t;

    /* renamed from: u, reason: collision with root package name */
    public String f238561u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238562v;

    /* renamed from: w, reason: collision with root package name */
    public to f238563w;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238565y;

    /* renamed from: z, reason: collision with root package name */
    public int f238566z;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f238547d = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f238553m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f238554n = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public final LinkedList f238564x = new LinkedList();
    public final boolean[] C = new boolean[51];

    static {
        new bb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bb parseFrom(byte[] bArr) {
        return (bb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bb)) {
            return false;
        }
        bb bbVar = (bb) fVar;
        return oy0.f.a(this.BaseResponse, bbVar.BaseResponse) && oy0.f.a(this.f238547d, bbVar.f238547d) && oy0.f.a(this.f238548e, bbVar.f238548e) && oy0.f.a(Integer.valueOf(this.f238549f), Integer.valueOf(bbVar.f238549f)) && oy0.f.a(this.f238550g, bbVar.f238550g) && oy0.f.a(this.f238551h, bbVar.f238551h) && oy0.f.a(this.f238552i, bbVar.f238552i) && oy0.f.a(this.f238553m, bbVar.f238553m) && oy0.f.a(this.f238554n, bbVar.f238554n) && oy0.f.a(this.f238555o, bbVar.f238555o) && oy0.f.a(this.f238556p, bbVar.f238556p) && oy0.f.a(this.f238557q, bbVar.f238557q) && oy0.f.a(this.f238558r, bbVar.f238558r) && oy0.f.a(this.f238559s, bbVar.f238559s) && oy0.f.a(this.f238560t, bbVar.f238560t) && oy0.f.a(this.f238561u, bbVar.f238561u) && oy0.f.a(this.f238562v, bbVar.f238562v) && oy0.f.a(this.f238563w, bbVar.f238563w) && oy0.f.a(this.f238564x, bbVar.f238564x) && oy0.f.a(this.f238565y, bbVar.f238565y) && oy0.f.a(Integer.valueOf(this.f238566z), Integer.valueOf(bbVar.f238566z)) && oy0.f.a(this.A, bbVar.A) && oy0.f.a(this.B, bbVar.B);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.C[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.C;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, this.f238547d);
            com.tencent.mm.protobuf.g gVar = this.f238548e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238549f);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238550g;
            if (gVar2 != null && zArr[5]) {
                aVar.b(5, gVar2);
            }
            ao aoVar = this.f238551h;
            if (aoVar != null && zArr[6]) {
                aVar.i(6, aoVar.computeSize());
                this.f238551h.writeFields(aVar);
            }
            String str = this.f238552i;
            if (str != null && zArr[7]) {
                aVar.j(7, str);
            }
            aVar.g(8, 8, this.f238553m);
            aVar.g(9, 8, this.f238554n);
            zh zhVar = this.f238555o;
            if (zhVar != null && zArr[10]) {
                aVar.i(10, zhVar.computeSize());
                this.f238555o.writeFields(aVar);
            }
            kp kpVar = this.f238556p;
            if (kpVar != null && zArr[11]) {
                aVar.i(11, kpVar.computeSize());
                this.f238556p.writeFields(aVar);
            }
            x7 x7Var = this.f238557q;
            if (x7Var != null && zArr[12]) {
                aVar.i(12, x7Var.computeSize());
                this.f238557q.writeFields(aVar);
            }
            String str2 = this.f238558r;
            if (str2 != null && zArr[13]) {
                aVar.j(13, str2);
            }
            lp lpVar = this.f238559s;
            if (lpVar != null && zArr[14]) {
                aVar.i(14, lpVar.computeSize());
                this.f238559s.writeFields(aVar);
            }
            ku kuVar = this.f238560t;
            if (kuVar != null && zArr[15]) {
                aVar.i(15, kuVar.computeSize());
                this.f238560t.writeFields(aVar);
            }
            String str3 = this.f238561u;
            if (str3 != null && zArr[16]) {
                aVar.j(16, str3);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f238562v;
            if (gVar3 != null && zArr[17]) {
                aVar.b(17, gVar3);
            }
            to toVar = this.f238563w;
            if (toVar != null && zArr[18]) {
                aVar.i(18, toVar.computeSize());
                this.f238563w.writeFields(aVar);
            }
            aVar.g(19, 8, this.f238564x);
            com.tencent.mm.protobuf.g gVar4 = this.f238565y;
            if (gVar4 != null && zArr[20]) {
                aVar.b(20, gVar4);
            }
            if (zArr[21]) {
                aVar.e(21, this.f238566z);
            }
            oa0 oa0Var = this.A;
            if (oa0Var != null && zArr[49]) {
                aVar.i(49, oa0Var.computeSize());
                this.A.writeFields(aVar);
            }
            ra0 ra0Var = this.B;
            if (ra0Var != null && zArr[50]) {
                aVar.i(50, ra0Var.computeSize());
                this.B.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = gl5.a.i(1, kdVar2.computeSize()) + 0;
            }
            int iG = i17 + gl5.a.g(2, 8, this.f238547d);
            com.tencent.mm.protobuf.g gVar5 = this.f238548e;
            if (gVar5 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar5);
            }
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f238549f);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f238550g;
            if (gVar6 != null && zArr[5]) {
                iG += gl5.a.b(5, gVar6);
            }
            ao aoVar2 = this.f238551h;
            if (aoVar2 != null && zArr[6]) {
                iG += gl5.a.i(6, aoVar2.computeSize());
            }
            String str4 = this.f238552i;
            if (str4 != null && zArr[7]) {
                iG += gl5.a.j(7, str4);
            }
            int iG2 = iG + gl5.a.g(8, 8, this.f238553m) + gl5.a.g(9, 8, this.f238554n);
            zh zhVar2 = this.f238555o;
            if (zhVar2 != null && zArr[10]) {
                iG2 += gl5.a.i(10, zhVar2.computeSize());
            }
            kp kpVar2 = this.f238556p;
            if (kpVar2 != null && zArr[11]) {
                iG2 += gl5.a.i(11, kpVar2.computeSize());
            }
            x7 x7Var2 = this.f238557q;
            if (x7Var2 != null && zArr[12]) {
                iG2 += gl5.a.i(12, x7Var2.computeSize());
            }
            String str5 = this.f238558r;
            if (str5 != null && zArr[13]) {
                iG2 += gl5.a.j(13, str5);
            }
            lp lpVar2 = this.f238559s;
            if (lpVar2 != null && zArr[14]) {
                iG2 += gl5.a.i(14, lpVar2.computeSize());
            }
            ku kuVar2 = this.f238560t;
            if (kuVar2 != null && zArr[15]) {
                iG2 += gl5.a.i(15, kuVar2.computeSize());
            }
            String str6 = this.f238561u;
            if (str6 != null && zArr[16]) {
                iG2 += gl5.a.j(16, str6);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f238562v;
            if (gVar7 != null && zArr[17]) {
                iG2 += gl5.a.b(17, gVar7);
            }
            to toVar2 = this.f238563w;
            if (toVar2 != null && zArr[18]) {
                iG2 += gl5.a.i(18, toVar2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(19, 8, this.f238564x);
            com.tencent.mm.protobuf.g gVar8 = this.f238565y;
            if (gVar8 != null && zArr[20]) {
                iG3 += gl5.a.b(20, gVar8);
            }
            if (zArr[21]) {
                iG3 += gl5.a.e(21, this.f238566z);
            }
            oa0 oa0Var2 = this.A;
            if (oa0Var2 != null && zArr[49]) {
                iG3 += gl5.a.i(49, oa0Var2.computeSize());
            }
            ra0 ra0Var2 = this.B;
            return (ra0Var2 == null || !zArr[50]) ? iG3 : iG3 + gl5.a.i(50, ra0Var2.computeSize());
        }
        if (i16 == 2) {
            this.f238547d.clear();
            this.f238553m.clear();
            this.f238554n.clear();
            this.f238564x.clear();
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
        if (iIntValue == 49) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                oa0 oa0Var3 = new oa0();
                if (bArr != null && bArr.length > 0) {
                    oa0Var3.parseFrom(bArr);
                }
                this.A = oa0Var3;
            }
            zArr[49] = true;
            return 0;
        }
        if (iIntValue == 50) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ra0 ra0Var3 = new ra0();
                if (bArr2 != null && bArr2.length > 0) {
                    ra0Var3.parseFrom(bArr2);
                }
                this.B = ra0Var3;
            }
            zArr[50] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    wq4.kd kdVar3 = new wq4.kd();
                    if (bArr3 != null && bArr3.length > 0) {
                        kdVar3.parseFrom(bArr3);
                    }
                    this.BaseResponse = kdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    sl slVar = new sl();
                    if (bArr4 != null && bArr4.length > 0) {
                        slVar.parseFrom(bArr4);
                    }
                    this.f238547d.add(slVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f238548e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238549f = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238550g = aVar3.d(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ao aoVar3 = new ao();
                    if (bArr5 != null && bArr5.length > 0) {
                        aoVar3.parseFrom(bArr5);
                    }
                    this.f238551h = aoVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f238552i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    fp fpVar = new fp();
                    if (bArr6 != null && bArr6.length > 0) {
                        fpVar.parseFrom(bArr6);
                    }
                    this.f238553m.add(fpVar);
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    wp wpVar = new wp();
                    if (bArr7 != null && bArr7.length > 0) {
                        wpVar.parseFrom(bArr7);
                    }
                    this.f238554n.add(wpVar);
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    zh zhVar3 = new zh();
                    if (bArr8 != null && bArr8.length > 0) {
                        zhVar3.parseFrom(bArr8);
                    }
                    this.f238555o = zhVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    kp kpVar3 = new kp();
                    if (bArr9 != null && bArr9.length > 0) {
                        kpVar3.parseFrom(bArr9);
                    }
                    this.f238556p = kpVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    x7 x7Var3 = new x7();
                    if (bArr10 != null && bArr10.length > 0) {
                        x7Var3.parseFrom(bArr10);
                    }
                    this.f238557q = x7Var3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f238558r = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    lp lpVar3 = new lp();
                    if (bArr11 != null && bArr11.length > 0) {
                        lpVar3.parseFrom(bArr11);
                    }
                    this.f238559s = lpVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    ku kuVar3 = new ku();
                    if (bArr12 != null && bArr12.length > 0) {
                        kuVar3.parseFrom(bArr12);
                    }
                    this.f238560t = kuVar3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                this.f238561u = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f238562v = aVar3.d(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    to toVar3 = new to();
                    if (bArr13 != null && bArr13.length > 0) {
                        toVar3.parseFrom(bArr13);
                    }
                    this.f238563w = toVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    sl slVar2 = new sl();
                    if (bArr14 != null && bArr14.length > 0) {
                        slVar2.parseFrom(bArr14);
                    }
                    this.f238564x.add(slVar2);
                }
                zArr[19] = true;
                return 0;
            case 20:
                this.f238565y = aVar3.d(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.f238566z = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.C[1] = true;
        return this;
    }
}
