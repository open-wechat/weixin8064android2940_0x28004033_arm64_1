package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.nh5;
import wq4.yf5;

/* loaded from: classes13.dex */
public class du extends yf5 {

    /* renamed from: d */
    public String f239399d;

    /* renamed from: e */
    public nh5 f239400e;

    /* renamed from: f */
    public String f239401f;

    /* renamed from: g */
    public String f239402g;

    /* renamed from: h */
    public int f239403h;

    /* renamed from: i */
    public int f239404i;

    /* renamed from: n */
    public String f239406n;

    /* renamed from: o */
    public String f239407o;

    /* renamed from: p */
    public String f239408p;

    /* renamed from: q */
    public int f239409q;

    /* renamed from: r */
    public int f239410r;

    /* renamed from: s */
    public long f239411s;

    /* renamed from: t */
    public String f239412t;

    /* renamed from: m */
    public final LinkedList f239405m = new LinkedList();

    /* renamed from: u */
    public final boolean[] f239413u = new boolean[16];

    static {
        new du();
    }

    public String b() {
        return this.f239413u[4] ? this.f239401f : "";
    }

    public String c() {
        return this.f239413u[2] ? this.f239399d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof du)) {
            return false;
        }
        du duVar = (du) fVar;
        return oy0.f.a(this.BaseResponse, duVar.BaseResponse) && oy0.f.a(this.f239399d, duVar.f239399d) && oy0.f.a(this.f239400e, duVar.f239400e) && oy0.f.a(this.f239401f, duVar.f239401f) && oy0.f.a(this.f239402g, duVar.f239402g) && oy0.f.a(Integer.valueOf(this.f239403h), Integer.valueOf(duVar.f239403h)) && oy0.f.a(Integer.valueOf(this.f239404i), Integer.valueOf(duVar.f239404i)) && oy0.f.a(this.f239405m, duVar.f239405m) && oy0.f.a(this.f239406n, duVar.f239406n) && oy0.f.a(this.f239407o, duVar.f239407o) && oy0.f.a(this.f239408p, duVar.f239408p) && oy0.f.a(Integer.valueOf(this.f239409q), Integer.valueOf(duVar.f239409q)) && oy0.f.a(Integer.valueOf(this.f239410r), Integer.valueOf(duVar.f239410r)) && oy0.f.a(Long.valueOf(this.f239411s), Long.valueOf(duVar.f239411s)) && oy0.f.a(this.f239412t, duVar.f239412t);
    }

    public nh5 d() {
        return this.f239413u[3] ? this.f239400e : new nh5();
    }

    public String e() {
        return this.f239413u[5] ? this.f239402g : "";
    }

    public String f() {
        return this.f239413u[11] ? this.f239408p : "";
    }

    public String g() {
        return this.f239413u[10] ? this.f239407o : "";
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f239413u[1] ? this.BaseResponse : new wq4.kd();
    }

    public String i() {
        return this.f239413u[15] ? this.f239412t : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new du();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239405m;
        int iE = 0;
        boolean[] zArr = this.f239413u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f239399d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            nh5 nh5Var = this.f239400e;
            if (nh5Var != null && zArr[3]) {
                aVar.i(3, nh5Var.computeSize());
                this.f239400e.writeFields(aVar);
            }
            String str2 = this.f239401f;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f239402g;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239403h);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239404i);
            }
            aVar.g(8, 8, linkedList);
            String str4 = this.f239406n;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            String str5 = this.f239407o;
            if (str5 != null && zArr[10]) {
                aVar.j(10, str5);
            }
            String str6 = this.f239408p;
            if (str6 != null && zArr[11]) {
                aVar.j(11, str6);
            }
            if (zArr[12]) {
                aVar.e(12, this.f239409q);
            }
            if (zArr[13]) {
                aVar.e(13, this.f239410r);
            }
            if (zArr[14]) {
                aVar.h(14, this.f239411s);
            }
            String str7 = this.f239412t;
            if (str7 != null && zArr[15]) {
                aVar.j(15, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iE = gl5.a.i(1, kdVar2.computeSize()) + 0;
            }
            String str8 = this.f239399d;
            if (str8 != null && zArr[2]) {
                iE += gl5.a.j(2, str8);
            }
            nh5 nh5Var2 = this.f239400e;
            if (nh5Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, nh5Var2.computeSize());
            }
            String str9 = this.f239401f;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f239402g;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239403h);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f239404i);
            }
            int iG = iE + gl5.a.g(8, 8, linkedList);
            String str11 = this.f239406n;
            if (str11 != null && zArr[9]) {
                iG += gl5.a.j(9, str11);
            }
            String str12 = this.f239407o;
            if (str12 != null && zArr[10]) {
                iG += gl5.a.j(10, str12);
            }
            String str13 = this.f239408p;
            if (str13 != null && zArr[11]) {
                iG += gl5.a.j(11, str13);
            }
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f239409q);
            }
            if (zArr[13]) {
                iG += gl5.a.e(13, this.f239410r);
            }
            if (zArr[14]) {
                iG += gl5.a.h(14, this.f239411s);
            }
            String str14 = this.f239412t;
            return (str14 == null || !zArr[15]) ? iG : iG + gl5.a.j(15, str14);
        }
        if (i16 == 2) {
            linkedList.clear();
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wq4.kd kdVar3 = new wq4.kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f239399d = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    this.f239400e = nh5Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f239401f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239402g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239403h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239404i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    k3 k3Var = new k3();
                    if (bArr3 != null && bArr3.length > 0) {
                        k3Var.parseFrom(bArr3);
                    }
                    linkedList.add(k3Var);
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f239406n = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239407o = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239408p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239409q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239410r = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f239411s = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f239412t = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (du) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f239413u[1] = true;
        return this;
    }
}
