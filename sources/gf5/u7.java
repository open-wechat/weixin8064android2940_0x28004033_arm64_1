package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class u7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244931d;

    /* renamed from: e, reason: collision with root package name */
    public int f244932e;

    /* renamed from: f, reason: collision with root package name */
    public String f244933f;

    /* renamed from: g, reason: collision with root package name */
    public f9 f244934g;

    /* renamed from: h, reason: collision with root package name */
    public String f244935h;

    /* renamed from: i, reason: collision with root package name */
    public String f244936i;

    /* renamed from: m, reason: collision with root package name */
    public String f244937m;

    /* renamed from: n, reason: collision with root package name */
    public int f244938n;

    /* renamed from: o, reason: collision with root package name */
    public int f244939o;

    /* renamed from: p, reason: collision with root package name */
    public int f244940p;

    /* renamed from: q, reason: collision with root package name */
    public String f244941q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f244942r = new boolean[12];

    static {
        new u7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u7 parseFrom(byte[] bArr) {
        return (u7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u7)) {
            return false;
        }
        u7 u7Var = (u7) fVar;
        return oy0.f.a(this.f244931d, u7Var.f244931d) && oy0.f.a(Integer.valueOf(this.f244932e), Integer.valueOf(u7Var.f244932e)) && oy0.f.a(this.f244933f, u7Var.f244933f) && oy0.f.a(this.f244934g, u7Var.f244934g) && oy0.f.a(this.f244935h, u7Var.f244935h) && oy0.f.a(this.f244936i, u7Var.f244936i) && oy0.f.a(this.f244937m, u7Var.f244937m) && oy0.f.a(Integer.valueOf(this.f244938n), Integer.valueOf(u7Var.f244938n)) && oy0.f.a(Integer.valueOf(this.f244939o), Integer.valueOf(u7Var.f244939o)) && oy0.f.a(Integer.valueOf(this.f244940p), Integer.valueOf(u7Var.f244940p)) && oy0.f.a(this.f244941q, u7Var.f244941q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f244942r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244931d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244932e);
            }
            String str2 = this.f244933f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            f9 f9Var = this.f244934g;
            if (f9Var != null && zArr[4]) {
                aVar.i(4, f9Var.computeSize());
                this.f244934g.writeFields(aVar);
            }
            String str3 = this.f244935h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f244936i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f244937m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            if (zArr[8]) {
                aVar.e(8, this.f244938n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f244939o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f244940p);
            }
            String str6 = this.f244941q;
            if (str6 != null && zArr[11]) {
                aVar.j(11, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f244931d;
            if (str7 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str7);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f244932e);
            }
            String str8 = this.f244933f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            f9 f9Var2 = this.f244934g;
            if (f9Var2 != null && zArr[4]) {
                iE += gl5.a.i(4, f9Var2.computeSize());
            }
            String str9 = this.f244935h;
            if (str9 != null && zArr[5]) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f244936i;
            if (str10 != null && zArr[6]) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f244937m;
            if (str11 != null && zArr[7]) {
                iE += gl5.a.j(7, str11);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f244938n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f244939o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f244940p);
            }
            String str12 = this.f244941q;
            return (str12 == null || !zArr[11]) ? iE : iE + gl5.a.j(11, str12);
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
                this.f244931d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244932e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244933f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f9 f9Var3 = new f9();
                    if (bArr != null && bArr.length > 0) {
                        f9Var3.parseFrom(bArr);
                    }
                    this.f244934g = f9Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f244935h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244936i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244937m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244938n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244939o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f244940p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f244941q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
