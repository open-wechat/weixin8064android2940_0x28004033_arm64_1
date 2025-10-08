package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245685d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245686e;

    /* renamed from: f, reason: collision with root package name */
    public long f245687f;

    /* renamed from: g, reason: collision with root package name */
    public String f245688g;

    /* renamed from: h, reason: collision with root package name */
    public e30 f245689h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f245690i;

    /* renamed from: m, reason: collision with root package name */
    public int f245691m;

    /* renamed from: n, reason: collision with root package name */
    public String f245692n;

    /* renamed from: o, reason: collision with root package name */
    public long f245693o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f245694p;

    /* renamed from: q, reason: collision with root package name */
    public int f245695q;

    /* renamed from: r, reason: collision with root package name */
    public String f245696r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f245697s = new boolean[13];

    static {
        new w10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w10 parseFrom(byte[] bArr) {
        return (w10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w10)) {
            return false;
        }
        w10 w10Var = (w10) fVar;
        return oy0.f.a(this.f245685d, w10Var.f245685d) && oy0.f.a(Boolean.valueOf(this.f245686e), Boolean.valueOf(w10Var.f245686e)) && oy0.f.a(Long.valueOf(this.f245687f), Long.valueOf(w10Var.f245687f)) && oy0.f.a(this.f245688g, w10Var.f245688g) && oy0.f.a(this.f245689h, w10Var.f245689h) && oy0.f.a(Boolean.valueOf(this.f245690i), Boolean.valueOf(w10Var.f245690i)) && oy0.f.a(Integer.valueOf(this.f245691m), Integer.valueOf(w10Var.f245691m)) && oy0.f.a(this.f245692n, w10Var.f245692n) && oy0.f.a(Long.valueOf(this.f245693o), Long.valueOf(w10Var.f245693o)) && oy0.f.a(Boolean.valueOf(this.f245694p), Boolean.valueOf(w10Var.f245694p)) && oy0.f.a(Integer.valueOf(this.f245695q), Integer.valueOf(w10Var.f245695q)) && oy0.f.a(this.f245696r, w10Var.f245696r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245697s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245685d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f245686e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245687f);
            }
            String str2 = this.f245688g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            e30 e30Var = this.f245689h;
            if (e30Var != null && zArr[5]) {
                aVar.i(5, e30Var.computeSize());
                this.f245689h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.a(6, this.f245690i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245691m);
            }
            String str3 = this.f245692n;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            if (zArr[9]) {
                aVar.h(9, this.f245693o);
            }
            if (zArr[10]) {
                aVar.a(10, this.f245694p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f245695q);
            }
            String str4 = this.f245696r;
            if (str4 == null || !zArr[12]) {
                return 0;
            }
            aVar.j(12, str4);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f245685d;
            int iJ = (str5 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str5);
            if (zArr[2]) {
                iJ += gl5.a.a(2, this.f245686e);
            }
            if (zArr[3]) {
                iJ += gl5.a.h(3, this.f245687f);
            }
            String str6 = this.f245688g;
            if (str6 != null && zArr[4]) {
                iJ += gl5.a.j(4, str6);
            }
            e30 e30Var2 = this.f245689h;
            if (e30Var2 != null && zArr[5]) {
                iJ += gl5.a.i(5, e30Var2.computeSize());
            }
            if (zArr[6]) {
                iJ += gl5.a.a(6, this.f245690i);
            }
            if (zArr[7]) {
                iJ += gl5.a.e(7, this.f245691m);
            }
            String str7 = this.f245692n;
            if (str7 != null && zArr[8]) {
                iJ += gl5.a.j(8, str7);
            }
            if (zArr[9]) {
                iJ += gl5.a.h(9, this.f245693o);
            }
            if (zArr[10]) {
                iJ += gl5.a.a(10, this.f245694p);
            }
            if (zArr[11]) {
                iJ += gl5.a.e(11, this.f245695q);
            }
            String str8 = this.f245696r;
            return (str8 == null || !zArr[12]) ? iJ : iJ + gl5.a.j(12, str8);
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
                this.f245685d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245686e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245687f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245688g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e30 e30Var3 = new e30();
                    if (bArr != null && bArr.length > 0) {
                        e30Var3.parseFrom(bArr);
                    }
                    this.f245689h = e30Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f245690i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245691m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245692n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245693o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245694p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245695q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245696r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}
