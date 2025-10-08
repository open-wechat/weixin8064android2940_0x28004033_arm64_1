package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400193d;

    /* renamed from: e, reason: collision with root package name */
    public String f400194e;

    /* renamed from: f, reason: collision with root package name */
    public String f400195f;

    /* renamed from: g, reason: collision with root package name */
    public String f400196g;

    /* renamed from: h, reason: collision with root package name */
    public String f400197h;

    /* renamed from: i, reason: collision with root package name */
    public String f400198i;

    /* renamed from: m, reason: collision with root package name */
    public int f400199m;

    /* renamed from: n, reason: collision with root package name */
    public String f400200n;

    /* renamed from: o, reason: collision with root package name */
    public int f400201o;

    /* renamed from: p, reason: collision with root package name */
    public String f400202p;

    /* renamed from: q, reason: collision with root package name */
    public qr f400203q;

    /* renamed from: r, reason: collision with root package name */
    public String f400204r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gr)) {
            return false;
        }
        gr grVar = (gr) fVar;
        return oy0.f.a(this.f400193d, grVar.f400193d) && oy0.f.a(this.f400194e, grVar.f400194e) && oy0.f.a(this.f400195f, grVar.f400195f) && oy0.f.a(this.f400196g, grVar.f400196g) && oy0.f.a(this.f400197h, grVar.f400197h) && oy0.f.a(this.f400198i, grVar.f400198i) && oy0.f.a(Integer.valueOf(this.f400199m), Integer.valueOf(grVar.f400199m)) && oy0.f.a(this.f400200n, grVar.f400200n) && oy0.f.a(Integer.valueOf(this.f400201o), Integer.valueOf(grVar.f400201o)) && oy0.f.a(this.f400202p, grVar.f400202p) && oy0.f.a(this.f400203q, grVar.f400203q) && oy0.f.a(this.f400204r, grVar.f400204r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400193d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400194e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400195f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f400196g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f400197h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f400198i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f400199m);
            String str7 = this.f400200n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f400201o);
            String str8 = this.f400202p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            qr qrVar = this.f400203q;
            if (qrVar != null) {
                aVar.i(11, qrVar.computeSize());
                this.f400203q.writeFields(aVar);
            }
            String str9 = this.f400204r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f400193d;
            int iJ = str10 != null ? 0 + gl5.a.j(1, str10) : 0;
            String str11 = this.f400194e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f400195f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f400196g;
            if (str13 != null) {
                iJ += gl5.a.j(4, str13);
            }
            String str14 = this.f400197h;
            if (str14 != null) {
                iJ += gl5.a.j(5, str14);
            }
            String str15 = this.f400198i;
            if (str15 != null) {
                iJ += gl5.a.j(6, str15);
            }
            int iE = iJ + gl5.a.e(7, this.f400199m);
            String str16 = this.f400200n;
            if (str16 != null) {
                iE += gl5.a.j(8, str16);
            }
            int iE2 = iE + gl5.a.e(9, this.f400201o);
            String str17 = this.f400202p;
            if (str17 != null) {
                iE2 += gl5.a.j(10, str17);
            }
            qr qrVar2 = this.f400203q;
            if (qrVar2 != null) {
                iE2 += gl5.a.i(11, qrVar2.computeSize());
            }
            String str18 = this.f400204r;
            return str18 != null ? iE2 + gl5.a.j(12, str18) : iE2;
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
        gr grVar = (gr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                grVar.f400193d = aVar3.k(iIntValue);
                return 0;
            case 2:
                grVar.f400194e = aVar3.k(iIntValue);
                return 0;
            case 3:
                grVar.f400195f = aVar3.k(iIntValue);
                return 0;
            case 4:
                grVar.f400196g = aVar3.k(iIntValue);
                return 0;
            case 5:
                grVar.f400197h = aVar3.k(iIntValue);
                return 0;
            case 6:
                grVar.f400198i = aVar3.k(iIntValue);
                return 0;
            case 7:
                grVar.f400199m = aVar3.g(iIntValue);
                return 0;
            case 8:
                grVar.f400200n = aVar3.k(iIntValue);
                return 0;
            case 9:
                grVar.f400201o = aVar3.g(iIntValue);
                return 0;
            case 10:
                grVar.f400202p = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qr qrVar3 = new qr();
                    if (bArr != null && bArr.length > 0) {
                        qrVar3.parseFrom(bArr);
                    }
                    grVar.f400203q = qrVar3;
                }
                return 0;
            case 12:
                grVar.f400204r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
