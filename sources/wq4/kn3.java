package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kn3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403270d;

    /* renamed from: e, reason: collision with root package name */
    public String f403271e;

    /* renamed from: f, reason: collision with root package name */
    public long f403272f;

    /* renamed from: g, reason: collision with root package name */
    public int f403273g;

    /* renamed from: h, reason: collision with root package name */
    public String f403274h;

    /* renamed from: i, reason: collision with root package name */
    public int f403275i;

    /* renamed from: m, reason: collision with root package name */
    public sv4 f403276m;

    /* renamed from: n, reason: collision with root package name */
    public int f403277n;

    /* renamed from: o, reason: collision with root package name */
    public int f403278o;

    /* renamed from: p, reason: collision with root package name */
    public int f403279p;

    /* renamed from: q, reason: collision with root package name */
    public int f403280q;

    /* renamed from: r, reason: collision with root package name */
    public String f403281r;

    /* renamed from: s, reason: collision with root package name */
    public String f403282s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kn3)) {
            return false;
        }
        kn3 kn3Var = (kn3) fVar;
        return oy0.f.a(this.f403270d, kn3Var.f403270d) && oy0.f.a(this.f403271e, kn3Var.f403271e) && oy0.f.a(Long.valueOf(this.f403272f), Long.valueOf(kn3Var.f403272f)) && oy0.f.a(Integer.valueOf(this.f403273g), Integer.valueOf(kn3Var.f403273g)) && oy0.f.a(this.f403274h, kn3Var.f403274h) && oy0.f.a(Integer.valueOf(this.f403275i), Integer.valueOf(kn3Var.f403275i)) && oy0.f.a(this.f403276m, kn3Var.f403276m) && oy0.f.a(Integer.valueOf(this.f403277n), Integer.valueOf(kn3Var.f403277n)) && oy0.f.a(Integer.valueOf(this.f403278o), Integer.valueOf(kn3Var.f403278o)) && oy0.f.a(Integer.valueOf(this.f403279p), Integer.valueOf(kn3Var.f403279p)) && oy0.f.a(Integer.valueOf(this.f403280q), Integer.valueOf(kn3Var.f403280q)) && oy0.f.a(this.f403281r, kn3Var.f403281r) && oy0.f.a(this.f403282s, kn3Var.f403282s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403270d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403271e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f403272f);
            aVar.e(4, this.f403273g);
            String str3 = this.f403274h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f403275i);
            sv4 sv4Var = this.f403276m;
            if (sv4Var != null) {
                aVar.i(7, sv4Var.computeSize());
                this.f403276m.writeFields(aVar);
            }
            aVar.e(8, this.f403277n);
            aVar.e(9, this.f403278o);
            aVar.e(10, this.f403279p);
            aVar.e(11, this.f403280q);
            String str4 = this.f403281r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f403282s;
            if (str5 == null) {
                return 0;
            }
            aVar.j(13, str5);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f403270d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f403271e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iH = iJ + gl5.a.h(3, this.f403272f) + gl5.a.e(4, this.f403273g);
            String str8 = this.f403274h;
            if (str8 != null) {
                iH += gl5.a.j(5, str8);
            }
            int iE = iH + gl5.a.e(6, this.f403275i);
            sv4 sv4Var2 = this.f403276m;
            if (sv4Var2 != null) {
                iE += gl5.a.i(7, sv4Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f403277n) + gl5.a.e(9, this.f403278o) + gl5.a.e(10, this.f403279p) + gl5.a.e(11, this.f403280q);
            String str9 = this.f403281r;
            if (str9 != null) {
                iE2 += gl5.a.j(12, str9);
            }
            String str10 = this.f403282s;
            return str10 != null ? iE2 + gl5.a.j(13, str10) : iE2;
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
        kn3 kn3Var = (kn3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kn3Var.f403270d = aVar3.k(iIntValue);
                return 0;
            case 2:
                kn3Var.f403271e = aVar3.k(iIntValue);
                return 0;
            case 3:
                kn3Var.f403272f = aVar3.i(iIntValue);
                return 0;
            case 4:
                kn3Var.f403273g = aVar3.g(iIntValue);
                return 0;
            case 5:
                kn3Var.f403274h = aVar3.k(iIntValue);
                return 0;
            case 6:
                kn3Var.f403275i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sv4 sv4Var3 = new sv4();
                    if (bArr != null && bArr.length > 0) {
                        sv4Var3.parseFrom(bArr);
                    }
                    kn3Var.f403276m = sv4Var3;
                }
                return 0;
            case 8:
                kn3Var.f403277n = aVar3.g(iIntValue);
                return 0;
            case 9:
                kn3Var.f403278o = aVar3.g(iIntValue);
                return 0;
            case 10:
                kn3Var.f403279p = aVar3.g(iIntValue);
                return 0;
            case 11:
                kn3Var.f403280q = aVar3.g(iIntValue);
                return 0;
            case 12:
                kn3Var.f403281r = aVar3.k(iIntValue);
                return 0;
            case 13:
                kn3Var.f403282s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
