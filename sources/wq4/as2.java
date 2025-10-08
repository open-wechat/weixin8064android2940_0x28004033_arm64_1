package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class as2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f395059d;

    /* renamed from: e, reason: collision with root package name */
    public String f395060e;

    /* renamed from: f, reason: collision with root package name */
    public String f395061f;

    /* renamed from: g, reason: collision with root package name */
    public String f395062g;

    /* renamed from: h, reason: collision with root package name */
    public String f395063h;

    /* renamed from: i, reason: collision with root package name */
    public long f395064i;

    /* renamed from: m, reason: collision with root package name */
    public String f395065m;

    /* renamed from: n, reason: collision with root package name */
    public long f395066n;

    /* renamed from: o, reason: collision with root package name */
    public long f395067o;

    /* renamed from: p, reason: collision with root package name */
    public int f395068p;

    /* renamed from: q, reason: collision with root package name */
    public int f395069q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f395070r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public int f395071s;

    /* renamed from: t, reason: collision with root package name */
    public z20 f395072t;

    /* renamed from: u, reason: collision with root package name */
    public long f395073u;

    /* renamed from: v, reason: collision with root package name */
    public String f395074v;

    /* renamed from: w, reason: collision with root package name */
    public String f395075w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395076x;

    /* renamed from: y, reason: collision with root package name */
    public int f395077y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof as2)) {
            return false;
        }
        as2 as2Var = (as2) fVar;
        return oy0.f.a(this.BaseRequest, as2Var.BaseRequest) && oy0.f.a(this.f395059d, as2Var.f395059d) && oy0.f.a(this.f395060e, as2Var.f395060e) && oy0.f.a(this.f395061f, as2Var.f395061f) && oy0.f.a(this.f395062g, as2Var.f395062g) && oy0.f.a(this.f395063h, as2Var.f395063h) && oy0.f.a(Long.valueOf(this.f395064i), Long.valueOf(as2Var.f395064i)) && oy0.f.a(this.f395065m, as2Var.f395065m) && oy0.f.a(Long.valueOf(this.f395066n), Long.valueOf(as2Var.f395066n)) && oy0.f.a(Long.valueOf(this.f395067o), Long.valueOf(as2Var.f395067o)) && oy0.f.a(Integer.valueOf(this.f395068p), Integer.valueOf(as2Var.f395068p)) && oy0.f.a(Integer.valueOf(this.f395069q), Integer.valueOf(as2Var.f395069q)) && oy0.f.a(this.f395070r, as2Var.f395070r) && oy0.f.a(Integer.valueOf(this.f395071s), Integer.valueOf(as2Var.f395071s)) && oy0.f.a(this.f395072t, as2Var.f395072t) && oy0.f.a(Long.valueOf(this.f395073u), Long.valueOf(as2Var.f395073u)) && oy0.f.a(this.f395074v, as2Var.f395074v) && oy0.f.a(this.f395075w, as2Var.f395075w) && oy0.f.a(this.f395076x, as2Var.f395076x) && oy0.f.a(Integer.valueOf(this.f395077y), Integer.valueOf(as2Var.f395077y));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395070r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            rq0 rq0Var = this.f395059d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f395059d.writeFields(aVar);
            }
            String str = this.f395060e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f395061f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f395062g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f395063h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.h(7, this.f395064i);
            String str5 = this.f395065m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.h(9, this.f395066n);
            aVar.h(10, this.f395067o);
            aVar.e(11, this.f395068p);
            aVar.e(12, this.f395069q);
            aVar.g(13, 8, linkedList);
            aVar.e(14, this.f395071s);
            z20 z20Var = this.f395072t;
            if (z20Var != null) {
                aVar.i(15, z20Var.computeSize());
                this.f395072t.writeFields(aVar);
            }
            aVar.h(16, this.f395073u);
            String str6 = this.f395074v;
            if (str6 != null) {
                aVar.j(17, str6);
            }
            String str7 = this.f395075w;
            if (str7 != null) {
                aVar.j(18, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f395076x;
            if (gVar != null) {
                aVar.b(100, gVar);
            }
            aVar.e(101, this.f395077y);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            rq0 rq0Var2 = this.f395059d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str8 = this.f395060e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f395061f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f395062g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f395063h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            int iH = i17 + gl5.a.h(7, this.f395064i);
            String str12 = this.f395065m;
            if (str12 != null) {
                iH += gl5.a.j(8, str12);
            }
            int iH2 = iH + gl5.a.h(9, this.f395066n) + gl5.a.h(10, this.f395067o) + gl5.a.e(11, this.f395068p) + gl5.a.e(12, this.f395069q) + gl5.a.g(13, 8, linkedList) + gl5.a.e(14, this.f395071s);
            z20 z20Var2 = this.f395072t;
            if (z20Var2 != null) {
                iH2 += gl5.a.i(15, z20Var2.computeSize());
            }
            int iH3 = iH2 + gl5.a.h(16, this.f395073u);
            String str13 = this.f395074v;
            if (str13 != null) {
                iH3 += gl5.a.j(17, str13);
            }
            String str14 = this.f395075w;
            if (str14 != null) {
                iH3 += gl5.a.j(18, str14);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f395076x;
            if (gVar2 != null) {
                iH3 += gl5.a.b(100, gVar2);
            }
            return iH3 + gl5.a.e(101, this.f395077y);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        as2 as2Var = (as2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            as2Var.f395076x = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 101) {
            as2Var.f395077y = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    as2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr3 != null && bArr3.length > 0) {
                        rq0Var3.parseFrom(bArr3);
                    }
                    as2Var.f395059d = rq0Var3;
                }
                return 0;
            case 3:
                as2Var.f395060e = aVar3.k(iIntValue);
                return 0;
            case 4:
                as2Var.f395061f = aVar3.k(iIntValue);
                return 0;
            case 5:
                as2Var.f395062g = aVar3.k(iIntValue);
                return 0;
            case 6:
                as2Var.f395063h = aVar3.k(iIntValue);
                return 0;
            case 7:
                as2Var.f395064i = aVar3.i(iIntValue);
                return 0;
            case 8:
                as2Var.f395065m = aVar3.k(iIntValue);
                return 0;
            case 9:
                as2Var.f395066n = aVar3.i(iIntValue);
                return 0;
            case 10:
                as2Var.f395067o = aVar3.i(iIntValue);
                return 0;
            case 11:
                as2Var.f395068p = aVar3.g(iIntValue);
                return 0;
            case 12:
                as2Var.f395069q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ht0 ht0Var = new ht0();
                    if (bArr4 != null && bArr4.length > 0) {
                        ht0Var.parseFrom(bArr4);
                    }
                    as2Var.f395070r.add(ht0Var);
                }
                return 0;
            case 14:
                as2Var.f395071s = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    z20 z20Var3 = new z20();
                    if (bArr5 != null && bArr5.length > 0) {
                        z20Var3.parseFrom(bArr5);
                    }
                    as2Var.f395072t = z20Var3;
                }
                return 0;
            case 16:
                as2Var.f395073u = aVar3.i(iIntValue);
                return 0;
            case 17:
                as2Var.f395074v = aVar3.k(iIntValue);
                return 0;
            case 18:
                as2Var.f395075w = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
