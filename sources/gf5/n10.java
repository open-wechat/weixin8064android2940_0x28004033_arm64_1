package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class n10 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f242581d;

    /* renamed from: e, reason: collision with root package name */
    public int f242582e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f242583f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f242584g;

    /* renamed from: i, reason: collision with root package name */
    public String f242586i;

    /* renamed from: m, reason: collision with root package name */
    public m10 f242587m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f242588n;

    /* renamed from: o, reason: collision with root package name */
    public k10 f242589o;

    /* renamed from: p, reason: collision with root package name */
    public String f242590p;

    /* renamed from: r, reason: collision with root package name */
    public String f242592r;

    /* renamed from: s, reason: collision with root package name */
    public i10 f242593s;

    /* renamed from: t, reason: collision with root package name */
    public String f242594t;

    /* renamed from: u, reason: collision with root package name */
    public l10 f242595u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f242596v;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f242585h = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f242591q = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public final boolean[] f242597w = new boolean[18];

    static {
        new n10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n10 parseFrom(byte[] bArr) {
        return (n10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n10)) {
            return false;
        }
        n10 n10Var = (n10) fVar;
        return oy0.f.a(this.BaseResponse, n10Var.BaseResponse) && oy0.f.a(this.f242581d, n10Var.f242581d) && oy0.f.a(Integer.valueOf(this.f242582e), Integer.valueOf(n10Var.f242582e)) && oy0.f.a(Boolean.valueOf(this.f242583f), Boolean.valueOf(n10Var.f242583f)) && oy0.f.a(Boolean.valueOf(this.f242584g), Boolean.valueOf(n10Var.f242584g)) && oy0.f.a(this.f242585h, n10Var.f242585h) && oy0.f.a(this.f242586i, n10Var.f242586i) && oy0.f.a(this.f242587m, n10Var.f242587m) && oy0.f.a(Boolean.valueOf(this.f242588n), Boolean.valueOf(n10Var.f242588n)) && oy0.f.a(this.f242589o, n10Var.f242589o) && oy0.f.a(this.f242590p, n10Var.f242590p) && oy0.f.a(this.f242591q, n10Var.f242591q) && oy0.f.a(this.f242592r, n10Var.f242592r) && oy0.f.a(this.f242593s, n10Var.f242593s) && oy0.f.a(this.f242594t, n10Var.f242594t) && oy0.f.a(this.f242595u, n10Var.f242595u) && oy0.f.a(Boolean.valueOf(this.f242596v), Boolean.valueOf(n10Var.f242596v));
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f242597w[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242591q;
        LinkedList linkedList2 = this.f242585h;
        int iA = 0;
        boolean[] zArr = this.f242597w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f242581d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242582e);
            }
            if (zArr[4]) {
                aVar.a(4, this.f242583f);
            }
            if (zArr[5]) {
                aVar.a(5, this.f242584g);
            }
            aVar.g(6, 8, linkedList2);
            String str2 = this.f242586i;
            if (str2 != null && zArr[7]) {
                aVar.j(7, str2);
            }
            m10 m10Var = this.f242587m;
            if (m10Var != null && zArr[8]) {
                aVar.i(8, m10Var.computeSize());
                this.f242587m.writeFields(aVar);
            }
            if (zArr[9]) {
                aVar.a(9, this.f242588n);
            }
            k10 k10Var = this.f242589o;
            if (k10Var != null && zArr[10]) {
                aVar.i(10, k10Var.computeSize());
                this.f242589o.writeFields(aVar);
            }
            String str3 = this.f242590p;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            aVar.g(12, 8, linkedList);
            String str4 = this.f242592r;
            if (str4 != null && zArr[13]) {
                aVar.j(13, str4);
            }
            i10 i10Var = this.f242593s;
            if (i10Var != null && zArr[14]) {
                aVar.i(14, i10Var.computeSize());
                this.f242593s.writeFields(aVar);
            }
            String str5 = this.f242594t;
            if (str5 != null && zArr[15]) {
                aVar.j(15, str5);
            }
            l10 l10Var = this.f242595u;
            if (l10Var != null && zArr[16]) {
                aVar.i(16, l10Var.computeSize());
                this.f242595u.writeFields(aVar);
            }
            if (zArr[17]) {
                aVar.a(17, this.f242596v);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iA = gl5.a.i(1, kdVar2.computeSize()) + 0;
            }
            String str6 = this.f242581d;
            if (str6 != null && zArr[2]) {
                iA += gl5.a.j(2, str6);
            }
            if (zArr[3]) {
                iA += gl5.a.e(3, this.f242582e);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f242583f);
            }
            if (zArr[5]) {
                iA += gl5.a.a(5, this.f242584g);
            }
            int iG = iA + gl5.a.g(6, 8, linkedList2);
            String str7 = this.f242586i;
            if (str7 != null && zArr[7]) {
                iG += gl5.a.j(7, str7);
            }
            m10 m10Var2 = this.f242587m;
            if (m10Var2 != null && zArr[8]) {
                iG += gl5.a.i(8, m10Var2.computeSize());
            }
            if (zArr[9]) {
                iG += gl5.a.a(9, this.f242588n);
            }
            k10 k10Var2 = this.f242589o;
            if (k10Var2 != null && zArr[10]) {
                iG += gl5.a.i(10, k10Var2.computeSize());
            }
            String str8 = this.f242590p;
            if (str8 != null && zArr[11]) {
                iG += gl5.a.j(11, str8);
            }
            int iG2 = iG + gl5.a.g(12, 8, linkedList);
            String str9 = this.f242592r;
            if (str9 != null && zArr[13]) {
                iG2 += gl5.a.j(13, str9);
            }
            i10 i10Var2 = this.f242593s;
            if (i10Var2 != null && zArr[14]) {
                iG2 += gl5.a.i(14, i10Var2.computeSize());
            }
            String str10 = this.f242594t;
            if (str10 != null && zArr[15]) {
                iG2 += gl5.a.j(15, str10);
            }
            l10 l10Var2 = this.f242595u;
            if (l10Var2 != null && zArr[16]) {
                iG2 += gl5.a.i(16, l10Var2.computeSize());
            }
            return zArr[17] ? iG2 + gl5.a.a(17, this.f242596v) : iG2;
        }
        if (i16 == 2) {
            linkedList2.clear();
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
                    wq4.kd kdVar3 = new wq4.kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f242581d = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242582e = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242583f = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242584g = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    i10 i10Var3 = new i10();
                    if (bArr2 != null && bArr2.length > 0) {
                        i10Var3.parseFrom(bArr2);
                    }
                    linkedList2.add(i10Var3);
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f242586i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    m10 m10Var3 = new m10();
                    if (bArr3 != null && bArr3.length > 0) {
                        m10Var3.parseFrom(bArr3);
                    }
                    this.f242587m = m10Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f242588n = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    k10 k10Var3 = new k10();
                    if (bArr4 != null && bArr4.length > 0) {
                        k10Var3.parseFrom(bArr4);
                    }
                    this.f242589o = k10Var3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f242590p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    j10 j10Var = new j10();
                    if (bArr5 != null && bArr5.length > 0) {
                        j10Var.parseFrom(bArr5);
                    }
                    linkedList.add(j10Var);
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f242592r = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    i10 i10Var4 = new i10();
                    if (bArr6 != null && bArr6.length > 0) {
                        i10Var4.parseFrom(bArr6);
                    }
                    this.f242593s = i10Var4;
                }
                zArr[14] = true;
                return 0;
            case 15:
                this.f242594t = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    l10 l10Var3 = new l10();
                    if (bArr7 != null && bArr7.length > 0) {
                        l10Var3.parseFrom(bArr7);
                    }
                    this.f242595u = l10Var3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                this.f242596v = aVar3.c(iIntValue);
                zArr[17] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f242597w[1] = true;
        return this;
    }
}
