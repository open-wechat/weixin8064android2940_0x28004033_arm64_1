package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f246262d;

    /* renamed from: e, reason: collision with root package name */
    public String f246263e;

    /* renamed from: f, reason: collision with root package name */
    public String f246264f;

    /* renamed from: g, reason: collision with root package name */
    public String f246265g;

    /* renamed from: h, reason: collision with root package name */
    public long f246266h;

    /* renamed from: i, reason: collision with root package name */
    public e30 f246267i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f246268m;

    /* renamed from: n, reason: collision with root package name */
    public String f246269n;

    /* renamed from: o, reason: collision with root package name */
    public String f246270o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f246271p;

    /* renamed from: q, reason: collision with root package name */
    public String f246272q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f246273r = new boolean[12];

    static {
        new y10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y10 parseFrom(byte[] bArr) {
        return (y10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y10)) {
            return false;
        }
        y10 y10Var = (y10) fVar;
        return oy0.f.a(Long.valueOf(this.f246262d), Long.valueOf(y10Var.f246262d)) && oy0.f.a(this.f246263e, y10Var.f246263e) && oy0.f.a(this.f246264f, y10Var.f246264f) && oy0.f.a(this.f246265g, y10Var.f246265g) && oy0.f.a(Long.valueOf(this.f246266h), Long.valueOf(y10Var.f246266h)) && oy0.f.a(this.f246267i, y10Var.f246267i) && oy0.f.a(Boolean.valueOf(this.f246268m), Boolean.valueOf(y10Var.f246268m)) && oy0.f.a(this.f246269n, y10Var.f246269n) && oy0.f.a(this.f246270o, y10Var.f246270o) && oy0.f.a(Boolean.valueOf(this.f246271p), Boolean.valueOf(y10Var.f246271p)) && oy0.f.a(this.f246272q, y10Var.f246272q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246273r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f246262d);
            }
            String str = this.f246263e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f246264f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f246265g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.h(5, this.f246266h);
            }
            e30 e30Var = this.f246267i;
            if (e30Var != null && zArr[6]) {
                aVar.i(6, e30Var.computeSize());
                this.f246267i.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.a(7, this.f246268m);
            }
            String str4 = this.f246269n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            String str5 = this.f246270o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            if (zArr[10]) {
                aVar.a(10, this.f246271p);
            }
            String str6 = this.f246272q;
            if (str6 != null && zArr[11]) {
                aVar.j(11, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f246262d) : 0;
            String str7 = this.f246263e;
            if (str7 != null && zArr[2]) {
                iH += gl5.a.j(2, str7);
            }
            String str8 = this.f246264f;
            if (str8 != null && zArr[3]) {
                iH += gl5.a.j(3, str8);
            }
            String str9 = this.f246265g;
            if (str9 != null && zArr[4]) {
                iH += gl5.a.j(4, str9);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f246266h);
            }
            e30 e30Var2 = this.f246267i;
            if (e30Var2 != null && zArr[6]) {
                iH += gl5.a.i(6, e30Var2.computeSize());
            }
            if (zArr[7]) {
                iH += gl5.a.a(7, this.f246268m);
            }
            String str10 = this.f246269n;
            if (str10 != null && zArr[8]) {
                iH += gl5.a.j(8, str10);
            }
            String str11 = this.f246270o;
            if (str11 != null && zArr[9]) {
                iH += gl5.a.j(9, str11);
            }
            if (zArr[10]) {
                iH += gl5.a.a(10, this.f246271p);
            }
            String str12 = this.f246272q;
            return (str12 == null || !zArr[11]) ? iH : iH + gl5.a.j(11, str12);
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
                this.f246262d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246263e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246264f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246265g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246266h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e30 e30Var3 = new e30();
                    if (bArr != null && bArr.length > 0) {
                        e30Var3.parseFrom(bArr);
                    }
                    this.f246267i = e30Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f246268m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246269n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246270o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246271p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f246272q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
