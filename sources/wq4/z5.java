package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class z5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415740d;

    /* renamed from: e, reason: collision with root package name */
    public String f415741e;

    /* renamed from: f, reason: collision with root package name */
    public int f415742f;

    /* renamed from: g, reason: collision with root package name */
    public int f415743g;

    /* renamed from: h, reason: collision with root package name */
    public int f415744h;

    /* renamed from: i, reason: collision with root package name */
    public String f415745i;

    /* renamed from: m, reason: collision with root package name */
    public mm0 f415746m;

    /* renamed from: n, reason: collision with root package name */
    public String f415747n;

    /* renamed from: o, reason: collision with root package name */
    public String f415748o;

    /* renamed from: p, reason: collision with root package name */
    public int f415749p;

    /* renamed from: q, reason: collision with root package name */
    public LinkedList f415750q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z5)) {
            return false;
        }
        z5 z5Var = (z5) fVar;
        return oy0.f.a(this.f415740d, z5Var.f415740d) && oy0.f.a(this.f415741e, z5Var.f415741e) && oy0.f.a(Integer.valueOf(this.f415742f), Integer.valueOf(z5Var.f415742f)) && oy0.f.a(Integer.valueOf(this.f415743g), Integer.valueOf(z5Var.f415743g)) && oy0.f.a(Integer.valueOf(this.f415744h), Integer.valueOf(z5Var.f415744h)) && oy0.f.a(this.f415745i, z5Var.f415745i) && oy0.f.a(this.f415746m, z5Var.f415746m) && oy0.f.a(this.f415747n, z5Var.f415747n) && oy0.f.a(this.f415748o, z5Var.f415748o) && oy0.f.a(Integer.valueOf(this.f415749p), Integer.valueOf(z5Var.f415749p)) && oy0.f.a(this.f415750q, z5Var.f415750q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415740d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415741e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f415742f);
            aVar.e(4, this.f415743g);
            aVar.e(5, this.f415744h);
            String str3 = this.f415745i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            mm0 mm0Var = this.f415746m;
            if (mm0Var != null) {
                aVar.i(7, mm0Var.computeSize());
                this.f415746m.writeFields(aVar);
            }
            String str4 = this.f415747n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f415748o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f415749p);
            aVar.g(11, 8, this.f415750q);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f415740d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f415741e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f415742f) + gl5.a.e(4, this.f415743g) + gl5.a.e(5, this.f415744h);
            String str8 = this.f415745i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            mm0 mm0Var2 = this.f415746m;
            if (mm0Var2 != null) {
                iE += gl5.a.i(7, mm0Var2.computeSize());
            }
            String str9 = this.f415747n;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f415748o;
            if (str10 != null) {
                iE += gl5.a.j(9, str10);
            }
            return iE + gl5.a.e(10, this.f415749p) + gl5.a.g(11, 8, this.f415750q);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f415750q.clear();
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
        z5 z5Var = (z5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z5Var.f415740d = aVar3.k(iIntValue);
                return 0;
            case 2:
                z5Var.f415741e = aVar3.k(iIntValue);
                return 0;
            case 3:
                z5Var.f415742f = aVar3.g(iIntValue);
                return 0;
            case 4:
                z5Var.f415743g = aVar3.g(iIntValue);
                return 0;
            case 5:
                z5Var.f415744h = aVar3.g(iIntValue);
                return 0;
            case 6:
                z5Var.f415745i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    mm0 mm0Var3 = new mm0();
                    if (bArr2 != null && bArr2.length > 0) {
                        mm0Var3.parseFrom(bArr2);
                    }
                    z5Var.f415746m = mm0Var3;
                }
                return 0;
            case 8:
                z5Var.f415747n = aVar3.k(iIntValue);
                return 0;
            case 9:
                z5Var.f415748o = aVar3.k(iIntValue);
                return 0;
            case 10:
                z5Var.f415749p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    jj0 jj0Var = new jj0();
                    if (bArr3 != null && bArr3.length > 0) {
                        jj0Var.parseFrom(bArr3);
                    }
                    z5Var.f415750q.add(jj0Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
