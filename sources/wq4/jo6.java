package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class jo6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402589d;

    /* renamed from: e, reason: collision with root package name */
    public long f402590e;

    /* renamed from: f, reason: collision with root package name */
    public int f402591f;

    /* renamed from: g, reason: collision with root package name */
    public bq6 f402592g;

    /* renamed from: h, reason: collision with root package name */
    public int f402593h;

    /* renamed from: i, reason: collision with root package name */
    public int f402594i;

    /* renamed from: m, reason: collision with root package name */
    public int f402595m;

    /* renamed from: n, reason: collision with root package name */
    public int f402596n;

    /* renamed from: o, reason: collision with root package name */
    public int f402597o;

    /* renamed from: p, reason: collision with root package name */
    public nh5 f402598p;

    /* renamed from: q, reason: collision with root package name */
    public long f402599q;

    /* renamed from: r, reason: collision with root package name */
    public nh5 f402600r;

    /* renamed from: s, reason: collision with root package name */
    public int f402601s;

    /* renamed from: t, reason: collision with root package name */
    public int f402602t;

    /* renamed from: u, reason: collision with root package name */
    public int f402603u;

    /* renamed from: v, reason: collision with root package name */
    public int f402604v;

    /* renamed from: w, reason: collision with root package name */
    public int f402605w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jo6)) {
            return false;
        }
        jo6 jo6Var = (jo6) fVar;
        return oy0.f.a(this.BaseResponse, jo6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402589d), Integer.valueOf(jo6Var.f402589d)) && oy0.f.a(Long.valueOf(this.f402590e), Long.valueOf(jo6Var.f402590e)) && oy0.f.a(Integer.valueOf(this.f402591f), Integer.valueOf(jo6Var.f402591f)) && oy0.f.a(this.f402592g, jo6Var.f402592g) && oy0.f.a(Integer.valueOf(this.f402593h), Integer.valueOf(jo6Var.f402593h)) && oy0.f.a(Integer.valueOf(this.f402594i), Integer.valueOf(jo6Var.f402594i)) && oy0.f.a(Integer.valueOf(this.f402595m), Integer.valueOf(jo6Var.f402595m)) && oy0.f.a(Integer.valueOf(this.f402596n), Integer.valueOf(jo6Var.f402596n)) && oy0.f.a(Integer.valueOf(this.f402597o), Integer.valueOf(jo6Var.f402597o)) && oy0.f.a(this.f402598p, jo6Var.f402598p) && oy0.f.a(Long.valueOf(this.f402599q), Long.valueOf(jo6Var.f402599q)) && oy0.f.a(this.f402600r, jo6Var.f402600r) && oy0.f.a(Integer.valueOf(this.f402601s), Integer.valueOf(jo6Var.f402601s)) && oy0.f.a(Integer.valueOf(this.f402602t), Integer.valueOf(jo6Var.f402602t)) && oy0.f.a(Integer.valueOf(this.f402603u), Integer.valueOf(jo6Var.f402603u)) && oy0.f.a(Integer.valueOf(this.f402604v), Integer.valueOf(jo6Var.f402604v)) && oy0.f.a(Integer.valueOf(this.f402605w), Integer.valueOf(jo6Var.f402605w));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f402589d);
            aVar.h(3, this.f402590e);
            aVar.e(4, this.f402591f);
            bq6 bq6Var = this.f402592g;
            if (bq6Var != null) {
                aVar.i(5, bq6Var.computeSize());
                this.f402592g.writeFields(aVar);
            }
            aVar.e(6, this.f402593h);
            aVar.e(7, this.f402594i);
            aVar.e(8, this.f402595m);
            aVar.e(9, this.f402596n);
            aVar.e(10, this.f402597o);
            nh5 nh5Var = this.f402598p;
            if (nh5Var != null) {
                aVar.i(11, nh5Var.computeSize());
                this.f402598p.writeFields(aVar);
            }
            aVar.h(12, this.f402599q);
            nh5 nh5Var2 = this.f402600r;
            if (nh5Var2 != null) {
                aVar.i(13, nh5Var2.computeSize());
                this.f402600r.writeFields(aVar);
            }
            aVar.e(14, this.f402601s);
            aVar.e(15, this.f402602t);
            aVar.e(16, this.f402603u);
            aVar.e(17, this.f402604v);
            aVar.e(18, this.f402605w);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f402589d) + gl5.a.h(3, this.f402590e) + gl5.a.e(4, this.f402591f);
            bq6 bq6Var2 = this.f402592g;
            if (bq6Var2 != null) {
                i17 += gl5.a.i(5, bq6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f402593h) + gl5.a.e(7, this.f402594i) + gl5.a.e(8, this.f402595m) + gl5.a.e(9, this.f402596n) + gl5.a.e(10, this.f402597o);
            nh5 nh5Var3 = this.f402598p;
            if (nh5Var3 != null) {
                iE += gl5.a.i(11, nh5Var3.computeSize());
            }
            int iH = iE + gl5.a.h(12, this.f402599q);
            nh5 nh5Var4 = this.f402600r;
            if (nh5Var4 != null) {
                iH += gl5.a.i(13, nh5Var4.computeSize());
            }
            return iH + gl5.a.e(14, this.f402601s) + gl5.a.e(15, this.f402602t) + gl5.a.e(16, this.f402603u) + gl5.a.e(17, this.f402604v) + gl5.a.e(18, this.f402605w);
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
        jo6 jo6Var = (jo6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    jo6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                jo6Var.f402589d = aVar3.g(iIntValue);
                return 0;
            case 3:
                jo6Var.f402590e = aVar3.i(iIntValue);
                return 0;
            case 4:
                jo6Var.f402591f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    bq6 bq6Var3 = new bq6();
                    if (bArr2 != null && bArr2.length > 0) {
                        bq6Var3.parseFrom(bArr2);
                    }
                    jo6Var.f402592g = bq6Var3;
                }
                return 0;
            case 6:
                jo6Var.f402593h = aVar3.g(iIntValue);
                return 0;
            case 7:
                jo6Var.f402594i = aVar3.g(iIntValue);
                return 0;
            case 8:
                jo6Var.f402595m = aVar3.g(iIntValue);
                return 0;
            case 9:
                jo6Var.f402596n = aVar3.g(iIntValue);
                return 0;
            case 10:
                jo6Var.f402597o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var5 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var5.b(bArr3);
                    }
                    jo6Var.f402598p = nh5Var5;
                }
                return 0;
            case 12:
                jo6Var.f402599q = aVar3.i(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var6 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var6.b(bArr4);
                    }
                    jo6Var.f402600r = nh5Var6;
                }
                return 0;
            case 14:
                jo6Var.f402601s = aVar3.g(iIntValue);
                return 0;
            case 15:
                jo6Var.f402602t = aVar3.g(iIntValue);
                return 0;
            case 16:
                jo6Var.f402603u = aVar3.g(iIntValue);
                return 0;
            case 17:
                jo6Var.f402604v = aVar3.g(iIntValue);
                return 0;
            case 18:
                jo6Var.f402605w = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
