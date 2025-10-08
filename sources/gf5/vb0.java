package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public wb0 f245351d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245352e;

    /* renamed from: f, reason: collision with root package name */
    public long f245353f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f245354g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f245355h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f245356i;

    /* renamed from: m, reason: collision with root package name */
    public int f245357m;

    /* renamed from: n, reason: collision with root package name */
    public String f245358n;

    /* renamed from: o, reason: collision with root package name */
    public ky f245359o;

    /* renamed from: p, reason: collision with root package name */
    public String f245360p;

    /* renamed from: q, reason: collision with root package name */
    public String f245361q;

    /* renamed from: r, reason: collision with root package name */
    public int f245362r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f245363s;

    /* renamed from: t, reason: collision with root package name */
    public xb0 f245364t;

    /* renamed from: u, reason: collision with root package name */
    public int f245365u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean[] f245366v = new boolean[16];

    static {
        new vb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vb0)) {
            return false;
        }
        vb0 vb0Var = (vb0) fVar;
        return oy0.f.a(this.f245351d, vb0Var.f245351d) && oy0.f.a(Boolean.valueOf(this.f245352e), Boolean.valueOf(vb0Var.f245352e)) && oy0.f.a(Long.valueOf(this.f245353f), Long.valueOf(vb0Var.f245353f)) && oy0.f.a(Boolean.valueOf(this.f245354g), Boolean.valueOf(vb0Var.f245354g)) && oy0.f.a(Boolean.valueOf(this.f245355h), Boolean.valueOf(vb0Var.f245355h)) && oy0.f.a(Boolean.valueOf(this.f245356i), Boolean.valueOf(vb0Var.f245356i)) && oy0.f.a(Integer.valueOf(this.f245357m), Integer.valueOf(vb0Var.f245357m)) && oy0.f.a(this.f245358n, vb0Var.f245358n) && oy0.f.a(this.f245359o, vb0Var.f245359o) && oy0.f.a(this.f245360p, vb0Var.f245360p) && oy0.f.a(this.f245361q, vb0Var.f245361q) && oy0.f.a(Integer.valueOf(this.f245362r), Integer.valueOf(vb0Var.f245362r)) && oy0.f.a(Boolean.valueOf(this.f245363s), Boolean.valueOf(vb0Var.f245363s)) && oy0.f.a(this.f245364t, vb0Var.f245364t) && oy0.f.a(Integer.valueOf(this.f245365u), Integer.valueOf(vb0Var.f245365u));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f245366v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wb0 wb0Var = this.f245351d;
            if (wb0Var != null && zArr[1]) {
                aVar.e(1, wb0Var.f245797d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f245352e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245353f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f245354g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f245355h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f245356i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245357m);
            }
            String str = this.f245358n;
            if (str != null && zArr[8]) {
                aVar.j(8, str);
            }
            ky kyVar = this.f245359o;
            if (kyVar != null && zArr[9]) {
                aVar.i(9, kyVar.computeSize());
                this.f245359o.writeFields(aVar);
            }
            String str2 = this.f245360p;
            if (str2 != null && zArr[10]) {
                aVar.j(10, str2);
            }
            String str3 = this.f245361q;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            if (zArr[12]) {
                aVar.e(12, this.f245362r);
            }
            if (zArr[13]) {
                aVar.a(13, this.f245363s);
            }
            xb0 xb0Var = this.f245364t;
            if (xb0Var != null && zArr[14]) {
                aVar.i(14, xb0Var.computeSize());
                this.f245364t.writeFields(aVar);
            }
            if (zArr[15]) {
                aVar.e(15, this.f245365u);
            }
            return 0;
        }
        if (i16 == 1) {
            wb0 wb0Var2 = this.f245351d;
            if (wb0Var2 != null && zArr[1]) {
                i17 = gl5.a.e(1, wb0Var2.f245797d) + 0;
            }
            if (zArr[2]) {
                i17 += gl5.a.a(2, this.f245352e);
            }
            if (zArr[3]) {
                i17 += gl5.a.h(3, this.f245353f);
            }
            if (zArr[4]) {
                i17 += gl5.a.a(4, this.f245354g);
            }
            if (zArr[5]) {
                i17 += gl5.a.a(5, this.f245355h);
            }
            if (zArr[6]) {
                i17 += gl5.a.a(6, this.f245356i);
            }
            if (zArr[7]) {
                i17 += gl5.a.e(7, this.f245357m);
            }
            String str4 = this.f245358n;
            if (str4 != null && zArr[8]) {
                i17 += gl5.a.j(8, str4);
            }
            ky kyVar2 = this.f245359o;
            if (kyVar2 != null && zArr[9]) {
                i17 += gl5.a.i(9, kyVar2.computeSize());
            }
            String str5 = this.f245360p;
            if (str5 != null && zArr[10]) {
                i17 += gl5.a.j(10, str5);
            }
            String str6 = this.f245361q;
            if (str6 != null && zArr[11]) {
                i17 += gl5.a.j(11, str6);
            }
            if (zArr[12]) {
                i17 += gl5.a.e(12, this.f245362r);
            }
            if (zArr[13]) {
                i17 += gl5.a.a(13, this.f245363s);
            }
            xb0 xb0Var2 = this.f245364t;
            if (xb0Var2 != null && zArr[14]) {
                i17 += gl5.a.i(14, xb0Var2.computeSize());
            }
            return zArr[15] ? i17 + gl5.a.e(15, this.f245365u) : i17;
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
        switch (iIntValue) {
            case 1:
                int iG = aVar3.g(iIntValue);
                this.f245351d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? null : wb0.TingMusicSquareFetchDataReason_ClickErrorTips : wb0.TingMusicSquareFetchDataReason_PullDown : wb0.TingMusicSquareFetchDataReason_Reddot : wb0.TingMusicSquareFetchDataReason_Init : wb0.TingMusicSquareFetchDataReason_None;
                zArr[1] = true;
                return 0;
            case 2:
                this.f245352e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245353f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245354g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245355h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245356i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245357m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245358n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    ky kyVar3 = new ky();
                    if (bArr != null && bArr.length > 0) {
                        kyVar3.parseFrom(bArr);
                    }
                    this.f245359o = kyVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f245360p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245361q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245362r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f245363s = aVar3.c(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    xb0 xb0Var3 = new xb0();
                    if (bArr2 != null && bArr2.length > 0) {
                        xb0Var3.parseFrom(bArr2);
                    }
                    this.f245364t = xb0Var3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                this.f245365u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (vb0) super.parseFrom(bArr);
    }
}
