package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245940d;

    /* renamed from: e, reason: collision with root package name */
    public String f245941e;

    /* renamed from: f, reason: collision with root package name */
    public String f245942f;

    /* renamed from: g, reason: collision with root package name */
    public String f245943g;

    /* renamed from: h, reason: collision with root package name */
    public String f245944h;

    /* renamed from: i, reason: collision with root package name */
    public String f245945i;

    /* renamed from: m, reason: collision with root package name */
    public int f245946m;

    /* renamed from: n, reason: collision with root package name */
    public String f245947n;

    /* renamed from: o, reason: collision with root package name */
    public String f245948o;

    /* renamed from: p, reason: collision with root package name */
    public String f245949p;

    /* renamed from: q, reason: collision with root package name */
    public String f245950q;

    /* renamed from: r, reason: collision with root package name */
    public e30 f245951r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f245952s = new boolean[13];

    static {
        new wz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wz parseFrom(byte[] bArr) {
        return (wz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wz)) {
            return false;
        }
        wz wzVar = (wz) fVar;
        return oy0.f.a(this.f245940d, wzVar.f245940d) && oy0.f.a(this.f245941e, wzVar.f245941e) && oy0.f.a(this.f245942f, wzVar.f245942f) && oy0.f.a(this.f245943g, wzVar.f245943g) && oy0.f.a(this.f245944h, wzVar.f245944h) && oy0.f.a(this.f245945i, wzVar.f245945i) && oy0.f.a(Integer.valueOf(this.f245946m), Integer.valueOf(wzVar.f245946m)) && oy0.f.a(this.f245947n, wzVar.f245947n) && oy0.f.a(this.f245948o, wzVar.f245948o) && oy0.f.a(this.f245949p, wzVar.f245949p) && oy0.f.a(this.f245950q, wzVar.f245950q) && oy0.f.a(this.f245951r, wzVar.f245951r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245952s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245940d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245941e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f245942f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f245943g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f245944h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f245945i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            if (zArr[10]) {
                aVar.e(10, this.f245946m);
            }
            String str7 = this.f245947n;
            if (str7 != null && zArr[11]) {
                aVar.j(11, str7);
            }
            String str8 = this.f245948o;
            if (str8 != null && zArr[7]) {
                aVar.j(7, str8);
            }
            String str9 = this.f245949p;
            if (str9 != null && zArr[8]) {
                aVar.j(8, str9);
            }
            String str10 = this.f245950q;
            if (str10 != null && zArr[9]) {
                aVar.j(9, str10);
            }
            e30 e30Var = this.f245951r;
            if (e30Var == null || !zArr[12]) {
                return 0;
            }
            aVar.i(12, e30Var.computeSize());
            this.f245951r.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f245940d;
            int iJ = (str11 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str11);
            String str12 = this.f245941e;
            if (str12 != null && zArr[2]) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f245942f;
            if (str13 != null && zArr[3]) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f245943g;
            if (str14 != null && zArr[4]) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f245944h;
            if (str15 != null && zArr[5]) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f245945i;
            if (str16 != null && zArr[6]) {
                iJ += gl5.a.j(6, str16);
            }
            if (zArr[10]) {
                iJ += gl5.a.e(10, this.f245946m);
            }
            String str17 = this.f245947n;
            if (str17 != null && zArr[11]) {
                iJ += gl5.a.j(11, str17);
            }
            String str18 = this.f245948o;
            if (str18 != null && zArr[7]) {
                iJ += gl5.a.j(7, str18);
            }
            String str19 = this.f245949p;
            if (str19 != null && zArr[8]) {
                iJ += gl5.a.j(8, str19);
            }
            String str20 = this.f245950q;
            if (str20 != null && zArr[9]) {
                iJ += gl5.a.j(9, str20);
            }
            e30 e30Var2 = this.f245951r;
            return (e30Var2 == null || !zArr[12]) ? iJ : iJ + gl5.a.i(12, e30Var2.computeSize());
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
                this.f245940d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245941e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245942f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245943g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245944h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245945i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245948o = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245949p = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245950q = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245946m = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245947n = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e30 e30Var3 = new e30();
                    if (bArr != null && bArr.length > 0) {
                        e30Var3.parseFrom(bArr);
                    }
                    this.f245951r = e30Var3;
                }
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}
