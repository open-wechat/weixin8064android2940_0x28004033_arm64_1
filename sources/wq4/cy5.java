package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class cy5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f396873d;

    /* renamed from: e, reason: collision with root package name */
    public int f396874e;

    /* renamed from: f, reason: collision with root package name */
    public int f396875f;

    /* renamed from: g, reason: collision with root package name */
    public int f396876g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f396877h;

    /* renamed from: i, reason: collision with root package name */
    public String f396878i;

    /* renamed from: m, reason: collision with root package name */
    public int f396879m;

    /* renamed from: n, reason: collision with root package name */
    public int f396880n;

    /* renamed from: o, reason: collision with root package name */
    public String f396881o;

    /* renamed from: p, reason: collision with root package name */
    public int f396882p;

    /* renamed from: q, reason: collision with root package name */
    public int f396883q;

    /* renamed from: r, reason: collision with root package name */
    public wc6 f396884r;

    /* renamed from: s, reason: collision with root package name */
    public String f396885s;

    /* renamed from: t, reason: collision with root package name */
    public int f396886t;

    /* renamed from: u, reason: collision with root package name */
    public String f396887u;

    /* renamed from: v, reason: collision with root package name */
    public int f396888v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cy5)) {
            return false;
        }
        cy5 cy5Var = (cy5) fVar;
        return oy0.f.a(this.BaseRequest, cy5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f396873d), Integer.valueOf(cy5Var.f396873d)) && oy0.f.a(Integer.valueOf(this.f396874e), Integer.valueOf(cy5Var.f396874e)) && oy0.f.a(Integer.valueOf(this.f396875f), Integer.valueOf(cy5Var.f396875f)) && oy0.f.a(Integer.valueOf(this.f396876g), Integer.valueOf(cy5Var.f396876g)) && oy0.f.a(this.f396877h, cy5Var.f396877h) && oy0.f.a(this.f396878i, cy5Var.f396878i) && oy0.f.a(Integer.valueOf(this.f396879m), Integer.valueOf(cy5Var.f396879m)) && oy0.f.a(Integer.valueOf(this.f396880n), Integer.valueOf(cy5Var.f396880n)) && oy0.f.a(this.f396881o, cy5Var.f396881o) && oy0.f.a(Integer.valueOf(this.f396882p), Integer.valueOf(cy5Var.f396882p)) && oy0.f.a(Integer.valueOf(this.f396883q), Integer.valueOf(cy5Var.f396883q)) && oy0.f.a(this.f396884r, cy5Var.f396884r) && oy0.f.a(this.f396885s, cy5Var.f396885s) && oy0.f.a(Integer.valueOf(this.f396886t), Integer.valueOf(cy5Var.f396886t)) && oy0.f.a(this.f396887u, cy5Var.f396887u) && oy0.f.a(Integer.valueOf(this.f396888v), Integer.valueOf(cy5Var.f396888v));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f396873d);
            aVar.e(3, this.f396874e);
            aVar.e(17, this.f396875f);
            aVar.e(4, this.f396876g);
            nh5 nh5Var = this.f396877h;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f396877h.writeFields(aVar);
            }
            String str = this.f396878i;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f396879m);
            aVar.e(8, this.f396880n);
            String str2 = this.f396881o;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            aVar.e(10, this.f396882p);
            aVar.e(11, this.f396883q);
            wc6 wc6Var = this.f396884r;
            if (wc6Var != null) {
                aVar.i(12, wc6Var.computeSize());
                this.f396884r.writeFields(aVar);
            }
            String str3 = this.f396885s;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            aVar.e(14, this.f396886t);
            String str4 = this.f396887u;
            if (str4 != null) {
                aVar.j(15, str4);
            }
            aVar.e(16, this.f396888v);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f396873d) + gl5.a.e(3, this.f396874e) + gl5.a.e(17, this.f396875f) + gl5.a.e(4, this.f396876g);
            nh5 nh5Var2 = this.f396877h;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(5, nh5Var2.computeSize());
            }
            String str5 = this.f396878i;
            if (str5 != null) {
                i17 += gl5.a.j(6, str5);
            }
            int iE = i17 + gl5.a.e(7, this.f396879m) + gl5.a.e(8, this.f396880n);
            String str6 = this.f396881o;
            if (str6 != null) {
                iE += gl5.a.j(9, str6);
            }
            int iE2 = iE + gl5.a.e(10, this.f396882p) + gl5.a.e(11, this.f396883q);
            wc6 wc6Var2 = this.f396884r;
            if (wc6Var2 != null) {
                iE2 += gl5.a.i(12, wc6Var2.computeSize());
            }
            String str7 = this.f396885s;
            if (str7 != null) {
                iE2 += gl5.a.j(13, str7);
            }
            int iE3 = iE2 + gl5.a.e(14, this.f396886t);
            String str8 = this.f396887u;
            if (str8 != null) {
                iE3 += gl5.a.j(15, str8);
            }
            return iE3 + gl5.a.e(16, this.f396888v);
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
        cy5 cy5Var = (cy5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    cy5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                cy5Var.f396873d = aVar3.g(iIntValue);
                return 0;
            case 3:
                cy5Var.f396874e = aVar3.g(iIntValue);
                return 0;
            case 4:
                cy5Var.f396876g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    cy5Var.f396877h = nh5Var3;
                }
                return 0;
            case 6:
                cy5Var.f396878i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cy5Var.f396879m = aVar3.g(iIntValue);
                return 0;
            case 8:
                cy5Var.f396880n = aVar3.g(iIntValue);
                return 0;
            case 9:
                cy5Var.f396881o = aVar3.k(iIntValue);
                return 0;
            case 10:
                cy5Var.f396882p = aVar3.g(iIntValue);
                return 0;
            case 11:
                cy5Var.f396883q = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    wc6 wc6Var3 = new wc6();
                    if (bArr3 != null && bArr3.length > 0) {
                        wc6Var3.parseFrom(bArr3);
                    }
                    cy5Var.f396884r = wc6Var3;
                }
                return 0;
            case 13:
                cy5Var.f396885s = aVar3.k(iIntValue);
                return 0;
            case 14:
                cy5Var.f396886t = aVar3.g(iIntValue);
                return 0;
            case 15:
                cy5Var.f396887u = aVar3.k(iIntValue);
                return 0;
            case 16:
                cy5Var.f396888v = aVar3.g(iIntValue);
                return 0;
            case 17:
                cy5Var.f396875f = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
