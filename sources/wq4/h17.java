package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400460d;

    /* renamed from: e, reason: collision with root package name */
    public String f400461e;

    /* renamed from: f, reason: collision with root package name */
    public String f400462f;

    /* renamed from: g, reason: collision with root package name */
    public i17 f400463g;

    /* renamed from: h, reason: collision with root package name */
    public int f400464h;

    /* renamed from: i, reason: collision with root package name */
    public int f400465i;

    /* renamed from: m, reason: collision with root package name */
    public int f400466m;

    /* renamed from: n, reason: collision with root package name */
    public sb4 f400467n;

    /* renamed from: o, reason: collision with root package name */
    public es5 f400468o;

    /* renamed from: p, reason: collision with root package name */
    public int f400469p;

    /* renamed from: q, reason: collision with root package name */
    public long f400470q;

    /* renamed from: r, reason: collision with root package name */
    public String f400471r;

    /* renamed from: s, reason: collision with root package name */
    public String f400472s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h17)) {
            return false;
        }
        h17 h17Var = (h17) fVar;
        return oy0.f.a(Integer.valueOf(this.f400460d), Integer.valueOf(h17Var.f400460d)) && oy0.f.a(this.f400461e, h17Var.f400461e) && oy0.f.a(this.f400462f, h17Var.f400462f) && oy0.f.a(this.f400463g, h17Var.f400463g) && oy0.f.a(Integer.valueOf(this.f400464h), Integer.valueOf(h17Var.f400464h)) && oy0.f.a(Integer.valueOf(this.f400465i), Integer.valueOf(h17Var.f400465i)) && oy0.f.a(Integer.valueOf(this.f400466m), Integer.valueOf(h17Var.f400466m)) && oy0.f.a(this.f400467n, h17Var.f400467n) && oy0.f.a(this.f400468o, h17Var.f400468o) && oy0.f.a(Integer.valueOf(this.f400469p), Integer.valueOf(h17Var.f400469p)) && oy0.f.a(Long.valueOf(this.f400470q), Long.valueOf(h17Var.f400470q)) && oy0.f.a(this.f400471r, h17Var.f400471r) && oy0.f.a(this.f400472s, h17Var.f400472s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400460d);
            String str = this.f400461e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400462f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            i17 i17Var = this.f400463g;
            if (i17Var != null) {
                aVar.i(4, i17Var.computeSize());
                this.f400463g.writeFields(aVar);
            }
            aVar.e(5, this.f400464h);
            aVar.e(6, this.f400465i);
            aVar.e(7, this.f400466m);
            sb4 sb4Var = this.f400467n;
            if (sb4Var != null) {
                aVar.i(8, sb4Var.computeSize());
                this.f400467n.writeFields(aVar);
            }
            es5 es5Var = this.f400468o;
            if (es5Var != null) {
                aVar.i(9, es5Var.computeSize());
                this.f400468o.writeFields(aVar);
            }
            aVar.e(10, this.f400469p);
            aVar.h(11, this.f400470q);
            String str3 = this.f400471r;
            if (str3 != null) {
                aVar.j(12, str3);
            }
            String str4 = this.f400472s;
            if (str4 == null) {
                return 0;
            }
            aVar.j(13, str4);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400460d) + 0;
            String str5 = this.f400461e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f400462f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            i17 i17Var2 = this.f400463g;
            if (i17Var2 != null) {
                iE += gl5.a.i(4, i17Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f400464h) + gl5.a.e(6, this.f400465i) + gl5.a.e(7, this.f400466m);
            sb4 sb4Var2 = this.f400467n;
            if (sb4Var2 != null) {
                iE2 += gl5.a.i(8, sb4Var2.computeSize());
            }
            es5 es5Var2 = this.f400468o;
            if (es5Var2 != null) {
                iE2 += gl5.a.i(9, es5Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(10, this.f400469p) + gl5.a.h(11, this.f400470q);
            String str7 = this.f400471r;
            if (str7 != null) {
                iE3 += gl5.a.j(12, str7);
            }
            String str8 = this.f400472s;
            return str8 != null ? iE3 + gl5.a.j(13, str8) : iE3;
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
        h17 h17Var = (h17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                h17Var.f400460d = aVar3.g(iIntValue);
                return 0;
            case 2:
                h17Var.f400461e = aVar3.k(iIntValue);
                return 0;
            case 3:
                h17Var.f400462f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    i17 i17Var3 = new i17();
                    if (bArr != null && bArr.length > 0) {
                        i17Var3.parseFrom(bArr);
                    }
                    h17Var.f400463g = i17Var3;
                }
                return 0;
            case 5:
                h17Var.f400464h = aVar3.g(iIntValue);
                return 0;
            case 6:
                h17Var.f400465i = aVar3.g(iIntValue);
                return 0;
            case 7:
                h17Var.f400466m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    sb4 sb4Var3 = new sb4();
                    if (bArr2 != null && bArr2.length > 0) {
                        sb4Var3.parseFrom(bArr2);
                    }
                    h17Var.f400467n = sb4Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    es5 es5Var3 = new es5();
                    if (bArr3 != null && bArr3.length > 0) {
                        es5Var3.parseFrom(bArr3);
                    }
                    h17Var.f400468o = es5Var3;
                }
                return 0;
            case 10:
                h17Var.f400469p = aVar3.g(iIntValue);
                return 0;
            case 11:
                h17Var.f400470q = aVar3.i(iIntValue);
                return 0;
            case 12:
                h17Var.f400471r = aVar3.k(iIntValue);
                return 0;
            case 13:
                h17Var.f400472s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
