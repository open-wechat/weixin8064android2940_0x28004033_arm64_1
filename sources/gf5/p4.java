package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243238d;

    /* renamed from: e, reason: collision with root package name */
    public String f243239e;

    /* renamed from: f, reason: collision with root package name */
    public String f243240f;

    /* renamed from: g, reason: collision with root package name */
    public String f243241g;

    /* renamed from: h, reason: collision with root package name */
    public String f243242h;

    /* renamed from: i, reason: collision with root package name */
    public String f243243i;

    /* renamed from: m, reason: collision with root package name */
    public int f243244m;

    /* renamed from: n, reason: collision with root package name */
    public iv f243245n;

    /* renamed from: o, reason: collision with root package name */
    public jv f243246o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f243247p;

    /* renamed from: q, reason: collision with root package name */
    public String f243248q;

    /* renamed from: r, reason: collision with root package name */
    public String f243249r;

    /* renamed from: s, reason: collision with root package name */
    public String f243250s;

    /* renamed from: t, reason: collision with root package name */
    public String f243251t;

    /* renamed from: u, reason: collision with root package name */
    public String f243252u;

    /* renamed from: v, reason: collision with root package name */
    public String f243253v;

    /* renamed from: w, reason: collision with root package name */
    public n4 f243254w;

    /* renamed from: x, reason: collision with root package name */
    public o4 f243255x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean[] f243256y = new boolean[23];

    static {
        new p4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p4 parseFrom(byte[] bArr) {
        return (p4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p4)) {
            return false;
        }
        p4 p4Var = (p4) fVar;
        return oy0.f.a(this.f243238d, p4Var.f243238d) && oy0.f.a(this.f243239e, p4Var.f243239e) && oy0.f.a(this.f243240f, p4Var.f243240f) && oy0.f.a(this.f243241g, p4Var.f243241g) && oy0.f.a(this.f243242h, p4Var.f243242h) && oy0.f.a(this.f243243i, p4Var.f243243i) && oy0.f.a(Integer.valueOf(this.f243244m), Integer.valueOf(p4Var.f243244m)) && oy0.f.a(this.f243245n, p4Var.f243245n) && oy0.f.a(this.f243246o, p4Var.f243246o) && oy0.f.a(Boolean.valueOf(this.f243247p), Boolean.valueOf(p4Var.f243247p)) && oy0.f.a(this.f243248q, p4Var.f243248q) && oy0.f.a(this.f243249r, p4Var.f243249r) && oy0.f.a(this.f243250s, p4Var.f243250s) && oy0.f.a(this.f243251t, p4Var.f243251t) && oy0.f.a(this.f243252u, p4Var.f243252u) && oy0.f.a(this.f243253v, p4Var.f243253v) && oy0.f.a(this.f243254w, p4Var.f243254w) && oy0.f.a(this.f243255x, p4Var.f243255x);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f243256y;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243238d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243239e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f243240f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f243241g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f243242h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f243243i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243244m);
            }
            iv ivVar = this.f243245n;
            if (ivVar != null && zArr[8]) {
                aVar.i(8, ivVar.computeSize());
                this.f243245n.writeFields(aVar);
            }
            jv jvVar = this.f243246o;
            if (jvVar != null && zArr[9]) {
                aVar.i(9, jvVar.computeSize());
                this.f243246o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.a(10, this.f243247p);
            }
            String str7 = this.f243248q;
            if (str7 != null && zArr[11]) {
                aVar.j(11, str7);
            }
            String str8 = this.f243249r;
            if (str8 != null && zArr[12]) {
                aVar.j(12, str8);
            }
            String str9 = this.f243250s;
            if (str9 != null && zArr[13]) {
                aVar.j(13, str9);
            }
            String str10 = this.f243251t;
            if (str10 != null && zArr[14]) {
                aVar.j(14, str10);
            }
            String str11 = this.f243252u;
            if (str11 != null && zArr[15]) {
                aVar.j(15, str11);
            }
            String str12 = this.f243253v;
            if (str12 != null && zArr[16]) {
                aVar.j(16, str12);
            }
            n4 n4Var = this.f243254w;
            if (n4Var != null && zArr[17]) {
                aVar.i(17, n4Var.computeSize());
                this.f243254w.writeFields(aVar);
            }
            o4 o4Var = this.f243255x;
            if (o4Var != null && zArr[22]) {
                aVar.i(22, o4Var.computeSize());
                this.f243255x.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f243238d;
            if (str13 != null && zArr[1]) {
                i17 = gl5.a.j(1, str13) + 0;
            }
            String str14 = this.f243239e;
            if (str14 != null && zArr[2]) {
                i17 += gl5.a.j(2, str14);
            }
            String str15 = this.f243240f;
            if (str15 != null && zArr[3]) {
                i17 += gl5.a.j(3, str15);
            }
            String str16 = this.f243241g;
            if (str16 != null && zArr[4]) {
                i17 += gl5.a.j(4, str16);
            }
            String str17 = this.f243242h;
            if (str17 != null && zArr[5]) {
                i17 += gl5.a.j(5, str17);
            }
            String str18 = this.f243243i;
            if (str18 != null && zArr[6]) {
                i17 += gl5.a.j(6, str18);
            }
            if (zArr[7]) {
                i17 += gl5.a.e(7, this.f243244m);
            }
            iv ivVar2 = this.f243245n;
            if (ivVar2 != null && zArr[8]) {
                i17 += gl5.a.i(8, ivVar2.computeSize());
            }
            jv jvVar2 = this.f243246o;
            if (jvVar2 != null && zArr[9]) {
                i17 += gl5.a.i(9, jvVar2.computeSize());
            }
            if (zArr[10]) {
                i17 += gl5.a.a(10, this.f243247p);
            }
            String str19 = this.f243248q;
            if (str19 != null && zArr[11]) {
                i17 += gl5.a.j(11, str19);
            }
            String str20 = this.f243249r;
            if (str20 != null && zArr[12]) {
                i17 += gl5.a.j(12, str20);
            }
            String str21 = this.f243250s;
            if (str21 != null && zArr[13]) {
                i17 += gl5.a.j(13, str21);
            }
            String str22 = this.f243251t;
            if (str22 != null && zArr[14]) {
                i17 += gl5.a.j(14, str22);
            }
            String str23 = this.f243252u;
            if (str23 != null && zArr[15]) {
                i17 += gl5.a.j(15, str23);
            }
            String str24 = this.f243253v;
            if (str24 != null && zArr[16]) {
                i17 += gl5.a.j(16, str24);
            }
            n4 n4Var2 = this.f243254w;
            if (n4Var2 != null && zArr[17]) {
                i17 += gl5.a.i(17, n4Var2.computeSize());
            }
            o4 o4Var2 = this.f243255x;
            return (o4Var2 == null || !zArr[22]) ? i17 : i17 + gl5.a.i(22, o4Var2.computeSize());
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
        if (iIntValue == 22) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                o4 o4Var3 = new o4();
                if (bArr != null && bArr.length > 0) {
                    o4Var3.parseFrom(bArr);
                }
                this.f243255x = o4Var3;
            }
            zArr[22] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f243238d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243239e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243240f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243241g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243242h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243243i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243244m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    iv ivVar3 = new iv();
                    if (bArr2 != null && bArr2.length > 0) {
                        ivVar3.parseFrom(bArr2);
                    }
                    this.f243245n = ivVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    jv jvVar3 = new jv();
                    if (bArr3 != null && bArr3.length > 0) {
                        jvVar3.parseFrom(bArr3);
                    }
                    this.f243246o = jvVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f243247p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243248q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243249r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243250s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243251t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f243252u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f243253v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    n4 n4Var3 = new n4();
                    if (bArr4 != null && bArr4.length > 0) {
                        n4Var3.parseFrom(bArr4);
                    }
                    this.f243254w = n4Var3;
                }
                zArr[17] = true;
                return 0;
            default:
                return -1;
        }
    }
}
