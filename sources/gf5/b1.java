package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238436d;

    /* renamed from: e, reason: collision with root package name */
    public c1 f238437e;

    /* renamed from: f, reason: collision with root package name */
    public String f238438f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238439g;

    /* renamed from: h, reason: collision with root package name */
    public a20 f238440h;

    /* renamed from: m, reason: collision with root package name */
    public zx f238442m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f238443n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238444o;

    /* renamed from: p, reason: collision with root package name */
    public int f238445p;

    /* renamed from: q, reason: collision with root package name */
    public h1 f238446q;

    /* renamed from: r, reason: collision with root package name */
    public ey f238447r;

    /* renamed from: s, reason: collision with root package name */
    public int f238448s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f238449t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f238450u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f238451v;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f238441i = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public final boolean[] f238452w = new boolean[17];

    static {
        new b1();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) fVar;
        return oy0.f.a(this.f238436d, b1Var.f238436d) && oy0.f.a(this.f238437e, b1Var.f238437e) && oy0.f.a(this.f238438f, b1Var.f238438f) && oy0.f.a(this.f238439g, b1Var.f238439g) && oy0.f.a(this.f238440h, b1Var.f238440h) && oy0.f.a(this.f238441i, b1Var.f238441i) && oy0.f.a(this.f238442m, b1Var.f238442m) && oy0.f.a(Boolean.valueOf(this.f238443n), Boolean.valueOf(b1Var.f238443n)) && oy0.f.a(this.f238444o, b1Var.f238444o) && oy0.f.a(Integer.valueOf(this.f238445p), Integer.valueOf(b1Var.f238445p)) && oy0.f.a(this.f238446q, b1Var.f238446q) && oy0.f.a(this.f238447r, b1Var.f238447r) && oy0.f.a(Integer.valueOf(this.f238448s), Integer.valueOf(b1Var.f238448s)) && oy0.f.a(Boolean.valueOf(this.f238449t), Boolean.valueOf(b1Var.f238449t)) && oy0.f.a(Boolean.valueOf(this.f238450u), Boolean.valueOf(b1Var.f238450u)) && oy0.f.a(Boolean.valueOf(this.f238451v), Boolean.valueOf(b1Var.f238451v));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238441i;
        int i17 = 0;
        boolean[] zArr = this.f238452w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238436d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            c1 c1Var = this.f238437e;
            if (c1Var != null && zArr[2]) {
                aVar.e(2, c1Var.f238753d);
            }
            String str2 = this.f238438f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f238439g;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            a20 a20Var = this.f238440h;
            if (a20Var != null && zArr[5]) {
                aVar.i(5, a20Var.computeSize());
                this.f238440h.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            zx zxVar = this.f238442m;
            if (zxVar != null && zArr[7]) {
                aVar.i(7, zxVar.computeSize());
                this.f238442m.writeFields(aVar);
            }
            if (zArr[8]) {
                aVar.a(8, this.f238443n);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238444o;
            if (gVar2 != null && zArr[9]) {
                aVar.b(9, gVar2);
            }
            if (zArr[10]) {
                aVar.e(10, this.f238445p);
            }
            h1 h1Var = this.f238446q;
            if (h1Var != null && zArr[11]) {
                aVar.e(11, h1Var.f240499d);
            }
            ey eyVar = this.f238447r;
            if (eyVar != null && zArr[12]) {
                aVar.i(12, eyVar.computeSize());
                this.f238447r.writeFields(aVar);
            }
            if (zArr[13]) {
                aVar.e(13, this.f238448s);
            }
            if (zArr[14]) {
                aVar.a(14, this.f238449t);
            }
            if (zArr[15]) {
                aVar.a(15, this.f238450u);
            }
            if (zArr[16]) {
                aVar.a(16, this.f238451v);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f238436d;
            if (str3 != null && zArr[1]) {
                i17 = gl5.a.j(1, str3) + 0;
            }
            c1 c1Var2 = this.f238437e;
            if (c1Var2 != null && zArr[2]) {
                i17 += gl5.a.e(2, c1Var2.f238753d);
            }
            String str4 = this.f238438f;
            if (str4 != null && zArr[3]) {
                i17 += gl5.a.j(3, str4);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f238439g;
            if (gVar3 != null && zArr[4]) {
                i17 += gl5.a.b(4, gVar3);
            }
            a20 a20Var2 = this.f238440h;
            if (a20Var2 != null && zArr[5]) {
                i17 += gl5.a.i(5, a20Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(6, 8, linkedList);
            zx zxVar2 = this.f238442m;
            if (zxVar2 != null && zArr[7]) {
                iG += gl5.a.i(7, zxVar2.computeSize());
            }
            if (zArr[8]) {
                iG += gl5.a.a(8, this.f238443n);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f238444o;
            if (gVar4 != null && zArr[9]) {
                iG += gl5.a.b(9, gVar4);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f238445p);
            }
            h1 h1Var2 = this.f238446q;
            if (h1Var2 != null && zArr[11]) {
                iG += gl5.a.e(11, h1Var2.f240499d);
            }
            ey eyVar2 = this.f238447r;
            if (eyVar2 != null && zArr[12]) {
                iG += gl5.a.i(12, eyVar2.computeSize());
            }
            if (zArr[13]) {
                iG += gl5.a.e(13, this.f238448s);
            }
            if (zArr[14]) {
                iG += gl5.a.a(14, this.f238449t);
            }
            if (zArr[15]) {
                iG += gl5.a.a(15, this.f238450u);
            }
            return zArr[16] ? iG + gl5.a.a(16, this.f238451v) : iG;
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
        c1 c1Var3 = null;
        h1 h1Var3 = null;
        switch (iIntValue) {
            case 1:
                this.f238436d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                int iG2 = aVar3.g(iIntValue);
                if (iG2 == 0) {
                    c1Var3 = c1.AudioMixReqInfoAction_None;
                } else if (iG2 == 21) {
                    c1Var3 = c1.AudioMixReqInfoAction_LoadMore;
                } else if (iG2 == 31) {
                    c1Var3 = c1.AudioMixReqInfoAction_PullRefresh;
                } else if (iG2 == 41) {
                    c1Var3 = c1.AudioMixReqInfoAction_RedDotPreload;
                } else if (iG2 == 11) {
                    c1Var3 = c1.AudioMixReqInfoAction_FirstScreen;
                } else if (iG2 == 12) {
                    c1Var3 = c1.AudioMixReqInfoAction_FirstScreen_Force;
                }
                this.f238437e = c1Var3;
                zArr[2] = true;
                return 0;
            case 3:
                this.f238438f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238439g = aVar3.d(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    a20 a20Var3 = new a20();
                    if (bArr != null && bArr.length > 0) {
                        a20Var3.parseFrom(bArr);
                    }
                    this.f238440h = a20Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fz fzVar = new fz();
                    if (bArr2 != null && bArr2.length > 0) {
                        fzVar.parseFrom(bArr2);
                    }
                    linkedList.add(fzVar);
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    zx zxVar3 = new zx();
                    if (bArr3 != null && bArr3.length > 0) {
                        zxVar3.parseFrom(bArr3);
                    }
                    this.f238442m = zxVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f238443n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238444o = aVar3.d(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238445p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                int iG3 = aVar3.g(iIntValue);
                if (iG3 == 0) {
                    h1Var3 = h1.UnKnown;
                } else if (iG3 == 1) {
                    h1Var3 = h1.RedDotLoad;
                } else if (iG3 == 2) {
                    h1Var3 = h1.ReLoad;
                } else if (iG3 == 3) {
                    h1Var3 = h1.NormalInitLoad;
                }
                this.f238446q = h1Var3;
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ey eyVar3 = new ey();
                    if (bArr4 != null && bArr4.length > 0) {
                        eyVar3.parseFrom(bArr4);
                    }
                    this.f238447r = eyVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f238448s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238449t = aVar3.c(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f238450u = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f238451v = aVar3.c(iIntValue);
                zArr[16] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (b1) super.parseFrom(bArr);
    }
}
