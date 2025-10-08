package gf5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class k90 extends com.tencent.mm.protobuf.f {

    /* renamed from: u */
    public static final k90 f241571u = new k90();

    /* renamed from: d */
    public String f241572d;

    /* renamed from: e */
    public String f241573e;

    /* renamed from: f */
    public String f241574f;

    /* renamed from: g */
    public long f241575g;

    /* renamed from: h */
    public String f241576h;

    /* renamed from: i */
    public int f241577i;

    /* renamed from: m */
    public int f241578m;

    /* renamed from: n */
    public boolean f241579n;

    /* renamed from: o */
    public int f241580o;

    /* renamed from: p */
    public ha0 f241581p;

    /* renamed from: q */
    public g80 f241582q;

    /* renamed from: r */
    public n90 f241583r;

    /* renamed from: s */
    public x60 f241584s;

    /* renamed from: t */
    public final boolean[] f241585t = new boolean[14];

    public n90 b() {
        return this.f241585t[12] ? this.f241583r : new n90();
    }

    public x60 c() {
        return this.f241585t[13] ? this.f241584s : new x60();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k90)) {
            return false;
        }
        k90 k90Var = (k90) fVar;
        return oy0.f.a(this.f241572d, k90Var.f241572d) && oy0.f.a(this.f241573e, k90Var.f241573e) && oy0.f.a(this.f241574f, k90Var.f241574f) && oy0.f.a(Long.valueOf(this.f241575g), Long.valueOf(k90Var.f241575g)) && oy0.f.a(this.f241576h, k90Var.f241576h) && oy0.f.a(Integer.valueOf(this.f241577i), Integer.valueOf(k90Var.f241577i)) && oy0.f.a(Integer.valueOf(this.f241578m), Integer.valueOf(k90Var.f241578m)) && oy0.f.a(Boolean.valueOf(this.f241579n), Boolean.valueOf(k90Var.f241579n)) && oy0.f.a(Integer.valueOf(this.f241580o), Integer.valueOf(k90Var.f241580o)) && oy0.f.a(this.f241581p, k90Var.f241581p) && oy0.f.a(this.f241582q, k90Var.f241582q) && oy0.f.a(this.f241583r, k90Var.f241583r) && oy0.f.a(this.f241584s, k90Var.f241584s);
    }

    public ha0 d() {
        return this.f241585t[10] ? this.f241581p : new ha0();
    }

    public String e() {
        return this.f241585t[1] ? this.f241572d : "";
    }

    public String f() {
        return this.f241585t[2] ? this.f241573e : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: g */
    public k90 parseFrom(byte[] bArr) {
        return (k90) super.parseFrom(bArr);
    }

    public String getIconId() {
        return this.f241585t[5] ? this.f241576h : "";
    }

    public String getTopicId() {
        return this.f241585t[3] ? this.f241574f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241585t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241572d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241573e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f241574f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.h(4, this.f241575g);
            }
            String str4 = this.f241576h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            if (zArr[6]) {
                aVar.e(6, this.f241577i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f241578m);
            }
            if (zArr[8]) {
                aVar.a(8, this.f241579n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f241580o);
            }
            ha0 ha0Var = this.f241581p;
            if (ha0Var != null && zArr[10]) {
                aVar.i(10, ha0Var.computeSize());
                this.f241581p.writeFields(aVar);
            }
            g80 g80Var = this.f241582q;
            if (g80Var != null && zArr[11]) {
                aVar.i(11, g80Var.computeSize());
                this.f241582q.writeFields(aVar);
            }
            n90 n90Var = this.f241583r;
            if (n90Var != null && zArr[12]) {
                aVar.i(12, n90Var.computeSize());
                this.f241583r.writeFields(aVar);
            }
            x60 x60Var = this.f241584s;
            if (x60Var == null || !zArr[13]) {
                return 0;
            }
            aVar.i(13, x60Var.computeSize());
            this.f241584s.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f241572d;
            int iJ = (str5 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str5);
            String str6 = this.f241573e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f241574f;
            if (str7 != null && zArr[3]) {
                iJ += gl5.a.j(3, str7);
            }
            if (zArr[4]) {
                iJ += gl5.a.h(4, this.f241575g);
            }
            String str8 = this.f241576h;
            if (str8 != null && zArr[5]) {
                iJ += gl5.a.j(5, str8);
            }
            if (zArr[6]) {
                iJ += gl5.a.e(6, this.f241577i);
            }
            if (zArr[7]) {
                iJ += gl5.a.e(7, this.f241578m);
            }
            if (zArr[8]) {
                iJ += gl5.a.a(8, this.f241579n);
            }
            if (zArr[9]) {
                iJ += gl5.a.e(9, this.f241580o);
            }
            ha0 ha0Var2 = this.f241581p;
            if (ha0Var2 != null && zArr[10]) {
                iJ += gl5.a.i(10, ha0Var2.computeSize());
            }
            g80 g80Var2 = this.f241582q;
            if (g80Var2 != null && zArr[11]) {
                iJ += gl5.a.i(11, g80Var2.computeSize());
            }
            n90 n90Var2 = this.f241583r;
            if (n90Var2 != null && zArr[12]) {
                iJ += gl5.a.i(12, n90Var2.computeSize());
            }
            x60 x60Var2 = this.f241584s;
            return (x60Var2 == null || !zArr[13]) ? iJ : iJ + gl5.a.i(13, x60Var2.computeSize());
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
                this.f241572d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241573e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241574f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241575g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241576h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241577i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241578m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241579n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241580o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ha0 ha0Var3 = new ha0();
                    if (bArr != null && bArr.length > 0) {
                        ha0Var3.parseFrom(bArr);
                    }
                    this.f241581p = ha0Var3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    g80 g80Var3 = new g80();
                    if (bArr2 != null && bArr2.length > 0) {
                        g80Var3.parseFrom(bArr2);
                    }
                    this.f241582q = g80Var3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    n90 n90Var3 = new n90();
                    if (bArr3 != null && bArr3.length > 0) {
                        n90Var3.parseFrom(bArr3);
                    }
                    this.f241583r = n90Var3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    x60 x60Var3 = new x60();
                    if (bArr4 != null && bArr4.length > 0) {
                        x60Var3.parseFrom(bArr4);
                    }
                    this.f241584s = x60Var3;
                }
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
