package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f245755d;

    /* renamed from: e, reason: collision with root package name */
    public String f245756e;

    /* renamed from: f, reason: collision with root package name */
    public String f245757f;

    /* renamed from: g, reason: collision with root package name */
    public String f245758g;

    /* renamed from: h, reason: collision with root package name */
    public int f245759h;

    /* renamed from: i, reason: collision with root package name */
    public int f245760i;

    /* renamed from: m, reason: collision with root package name */
    public int f245761m;

    /* renamed from: n, reason: collision with root package name */
    public int f245762n;

    /* renamed from: o, reason: collision with root package name */
    public long f245763o;

    /* renamed from: p, reason: collision with root package name */
    public int f245764p;

    /* renamed from: q, reason: collision with root package name */
    public int f245765q;

    /* renamed from: r, reason: collision with root package name */
    public f9 f245766r;

    /* renamed from: s, reason: collision with root package name */
    public int f245767s;

    /* renamed from: t, reason: collision with root package name */
    public int f245768t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f245769u = new boolean[15];

    static {
        new w9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w9 parseFrom(byte[] bArr) {
        return (w9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w9)) {
            return false;
        }
        w9 w9Var = (w9) fVar;
        return oy0.f.a(Long.valueOf(this.f245755d), Long.valueOf(w9Var.f245755d)) && oy0.f.a(this.f245756e, w9Var.f245756e) && oy0.f.a(this.f245757f, w9Var.f245757f) && oy0.f.a(this.f245758g, w9Var.f245758g) && oy0.f.a(Integer.valueOf(this.f245759h), Integer.valueOf(w9Var.f245759h)) && oy0.f.a(Integer.valueOf(this.f245760i), Integer.valueOf(w9Var.f245760i)) && oy0.f.a(Integer.valueOf(this.f245761m), Integer.valueOf(w9Var.f245761m)) && oy0.f.a(Integer.valueOf(this.f245762n), Integer.valueOf(w9Var.f245762n)) && oy0.f.a(Long.valueOf(this.f245763o), Long.valueOf(w9Var.f245763o)) && oy0.f.a(Integer.valueOf(this.f245764p), Integer.valueOf(w9Var.f245764p)) && oy0.f.a(Integer.valueOf(this.f245765q), Integer.valueOf(w9Var.f245765q)) && oy0.f.a(this.f245766r, w9Var.f245766r) && oy0.f.a(Integer.valueOf(this.f245767s), Integer.valueOf(w9Var.f245767s)) && oy0.f.a(Integer.valueOf(this.f245768t), Integer.valueOf(w9Var.f245768t));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245769u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245755d);
            }
            String str = this.f245756e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f245757f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f245758g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245759h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245760i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245761m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f245762n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f245763o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f245764p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f245765q);
            }
            f9 f9Var = this.f245766r;
            if (f9Var != null && zArr[12]) {
                aVar.i(12, f9Var.computeSize());
                this.f245766r.writeFields(aVar);
            }
            if (zArr[13]) {
                aVar.e(13, this.f245767s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f245768t);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f245755d) : 0;
            String str4 = this.f245756e;
            if (str4 != null && zArr[2]) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.f245757f;
            if (str5 != null && zArr[3]) {
                iH += gl5.a.j(3, str5);
            }
            String str6 = this.f245758g;
            if (str6 != null && zArr[4]) {
                iH += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f245759h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f245760i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f245761m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f245762n);
            }
            if (zArr[9]) {
                iH += gl5.a.h(9, this.f245763o);
            }
            if (zArr[10]) {
                iH += gl5.a.e(10, this.f245764p);
            }
            if (zArr[11]) {
                iH += gl5.a.e(11, this.f245765q);
            }
            f9 f9Var2 = this.f245766r;
            if (f9Var2 != null && zArr[12]) {
                iH += gl5.a.i(12, f9Var2.computeSize());
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f245767s);
            }
            return zArr[14] ? iH + gl5.a.e(14, this.f245768t) : iH;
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
                this.f245755d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245756e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245757f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245758g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245759h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245760i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245761m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245762n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245763o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245764p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245765q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f9 f9Var3 = new f9();
                    if (bArr != null && bArr.length > 0) {
                        f9Var3.parseFrom(bArr);
                    }
                    this.f245766r = f9Var3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f245767s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f245768t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                return -1;
        }
    }
}
