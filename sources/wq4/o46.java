package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class o46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f406275d;

    /* renamed from: e */
    public int f406276e;

    /* renamed from: f */
    public int f406277f;

    /* renamed from: g */
    public String f406278g;

    /* renamed from: h */
    public final LinkedList f406279h = new LinkedList();

    /* renamed from: i */
    public int f406280i;

    /* renamed from: m */
    public String f406281m;

    /* renamed from: n */
    public int f406282n;

    /* renamed from: o */
    public int f406283o;

    /* renamed from: p */
    public String f406284p;

    /* renamed from: q */
    public String f406285q;

    /* renamed from: r */
    public int f406286r;

    /* renamed from: s */
    public int f406287s;

    /* renamed from: t */
    public int f406288t;

    /* renamed from: u */
    public String f406289u;

    /* renamed from: v */
    public int f406290v;

    /* renamed from: w */
    public int f406291w;

    /* renamed from: x */
    public int f406292x;

    /* renamed from: y */
    public int f406293y;

    /* renamed from: z */
    public int f406294z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o46)) {
            return false;
        }
        o46 o46Var = (o46) fVar;
        return oy0.f.a(this.f406275d, o46Var.f406275d) && oy0.f.a(Integer.valueOf(this.f406276e), Integer.valueOf(o46Var.f406276e)) && oy0.f.a(Integer.valueOf(this.f406277f), Integer.valueOf(o46Var.f406277f)) && oy0.f.a(this.f406278g, o46Var.f406278g) && oy0.f.a(this.f406279h, o46Var.f406279h) && oy0.f.a(Integer.valueOf(this.f406280i), Integer.valueOf(o46Var.f406280i)) && oy0.f.a(this.f406281m, o46Var.f406281m) && oy0.f.a(Integer.valueOf(this.f406282n), Integer.valueOf(o46Var.f406282n)) && oy0.f.a(Integer.valueOf(this.f406283o), Integer.valueOf(o46Var.f406283o)) && oy0.f.a(this.f406284p, o46Var.f406284p) && oy0.f.a(this.f406285q, o46Var.f406285q) && oy0.f.a(Integer.valueOf(this.f406286r), Integer.valueOf(o46Var.f406286r)) && oy0.f.a(Integer.valueOf(this.f406287s), Integer.valueOf(o46Var.f406287s)) && oy0.f.a(Integer.valueOf(this.f406288t), Integer.valueOf(o46Var.f406288t)) && oy0.f.a(this.f406289u, o46Var.f406289u) && oy0.f.a(Integer.valueOf(this.f406290v), Integer.valueOf(o46Var.f406290v)) && oy0.f.a(Integer.valueOf(this.f406291w), Integer.valueOf(o46Var.f406291w)) && oy0.f.a(Integer.valueOf(this.f406292x), Integer.valueOf(o46Var.f406292x)) && oy0.f.a(Integer.valueOf(this.f406293y), Integer.valueOf(o46Var.f406293y)) && oy0.f.a(Integer.valueOf(this.f406294z), Integer.valueOf(o46Var.f406294z));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406279h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406275d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f406276e);
            aVar.e(5, this.f406277f);
            String str2 = this.f406278g;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f406280i);
            String str3 = this.f406281m;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f406282n);
            aVar.e(11, this.f406283o);
            String str4 = this.f406284p;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f406285q;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            aVar.e(14, this.f406286r);
            aVar.e(16, this.f406287s);
            aVar.e(17, this.f406288t);
            String str6 = this.f406289u;
            if (str6 != null) {
                aVar.j(18, str6);
            }
            aVar.e(19, this.f406290v);
            aVar.e(20, this.f406291w);
            aVar.e(21, this.f406292x);
            aVar.e(23, this.f406293y);
            aVar.e(24, this.f406294z);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f406275d;
            int iJ = (str7 != null ? gl5.a.j(1, str7) + 0 : 0) + gl5.a.e(2, this.f406276e) + gl5.a.e(5, this.f406277f);
            String str8 = this.f406278g;
            if (str8 != null) {
                iJ += gl5.a.j(6, str8);
            }
            int iG = iJ + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f406280i);
            String str9 = this.f406281m;
            if (str9 != null) {
                iG += gl5.a.j(9, str9);
            }
            int iE = iG + gl5.a.e(10, this.f406282n) + gl5.a.e(11, this.f406283o);
            String str10 = this.f406284p;
            if (str10 != null) {
                iE += gl5.a.j(12, str10);
            }
            String str11 = this.f406285q;
            if (str11 != null) {
                iE += gl5.a.j(13, str11);
            }
            int iE2 = iE + gl5.a.e(14, this.f406286r) + gl5.a.e(16, this.f406287s) + gl5.a.e(17, this.f406288t);
            String str12 = this.f406289u;
            if (str12 != null) {
                iE2 += gl5.a.j(18, str12);
            }
            return iE2 + gl5.a.e(19, this.f406290v) + gl5.a.e(20, this.f406291w) + gl5.a.e(21, this.f406292x) + gl5.a.e(23, this.f406293y) + gl5.a.e(24, this.f406294z);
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
        o46 o46Var = (o46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                o46Var.f406275d = aVar3.k(iIntValue);
                return 0;
            case 2:
                o46Var.f406276e = aVar3.g(iIntValue);
                return 0;
            case 3:
            case 4:
            case 15:
            case 22:
            default:
                return -1;
            case 5:
                o46Var.f406277f = aVar3.g(iIntValue);
                return 0;
            case 6:
                o46Var.f406278g = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    nu3 nu3Var = new nu3();
                    if (bArr2 != null && bArr2.length > 0) {
                        nu3Var.parseFrom(bArr2);
                    }
                    o46Var.f406279h.add(nu3Var);
                }
                return 0;
            case 8:
                o46Var.f406280i = aVar3.g(iIntValue);
                return 0;
            case 9:
                o46Var.f406281m = aVar3.k(iIntValue);
                return 0;
            case 10:
                o46Var.f406282n = aVar3.g(iIntValue);
                return 0;
            case 11:
                o46Var.f406283o = aVar3.g(iIntValue);
                return 0;
            case 12:
                o46Var.f406284p = aVar3.k(iIntValue);
                return 0;
            case 13:
                o46Var.f406285q = aVar3.k(iIntValue);
                return 0;
            case 14:
                o46Var.f406286r = aVar3.g(iIntValue);
                return 0;
            case 16:
                o46Var.f406287s = aVar3.g(iIntValue);
                return 0;
            case 17:
                o46Var.f406288t = aVar3.g(iIntValue);
                return 0;
            case 18:
                o46Var.f406289u = aVar3.k(iIntValue);
                return 0;
            case 19:
                o46Var.f406290v = aVar3.g(iIntValue);
                return 0;
            case 20:
                o46Var.f406291w = aVar3.g(iIntValue);
                return 0;
            case 21:
                o46Var.f406292x = aVar3.g(iIntValue);
                return 0;
            case 23:
                o46Var.f406293y = aVar3.g(iIntValue);
                return 0;
            case 24:
                o46Var.f406294z = aVar3.g(iIntValue);
                return 0;
        }
    }
}
