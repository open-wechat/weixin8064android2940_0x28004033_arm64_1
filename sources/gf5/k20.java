package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class k20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241498d;

    /* renamed from: e, reason: collision with root package name */
    public String f241499e;

    /* renamed from: f, reason: collision with root package name */
    public String f241500f;

    /* renamed from: g, reason: collision with root package name */
    public String f241501g;

    /* renamed from: h, reason: collision with root package name */
    public String f241502h;

    /* renamed from: i, reason: collision with root package name */
    public e30 f241503i;

    /* renamed from: m, reason: collision with root package name */
    public e30 f241504m;

    /* renamed from: n, reason: collision with root package name */
    public String f241505n;

    /* renamed from: o, reason: collision with root package name */
    public fz f241506o;

    /* renamed from: p, reason: collision with root package name */
    public int f241507p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f241508q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f241509r = new boolean[12];

    static {
        new k20();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k20)) {
            return false;
        }
        k20 k20Var = (k20) fVar;
        return oy0.f.a(Integer.valueOf(this.f241498d), Integer.valueOf(k20Var.f241498d)) && oy0.f.a(this.f241499e, k20Var.f241499e) && oy0.f.a(this.f241500f, k20Var.f241500f) && oy0.f.a(this.f241501g, k20Var.f241501g) && oy0.f.a(this.f241502h, k20Var.f241502h) && oy0.f.a(this.f241503i, k20Var.f241503i) && oy0.f.a(this.f241504m, k20Var.f241504m) && oy0.f.a(this.f241505n, k20Var.f241505n) && oy0.f.a(this.f241506o, k20Var.f241506o) && oy0.f.a(Integer.valueOf(this.f241507p), Integer.valueOf(k20Var.f241507p)) && oy0.f.a(Boolean.valueOf(this.f241508q), Boolean.valueOf(k20Var.f241508q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241509r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241498d);
            }
            String str = this.f241499e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f241500f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f241501g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f241502h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            e30 e30Var = this.f241503i;
            if (e30Var != null && zArr[6]) {
                aVar.i(6, e30Var.computeSize());
                this.f241503i.writeFields(aVar);
            }
            e30 e30Var2 = this.f241504m;
            if (e30Var2 != null && zArr[7]) {
                aVar.i(7, e30Var2.computeSize());
                this.f241504m.writeFields(aVar);
            }
            String str5 = this.f241505n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            fz fzVar = this.f241506o;
            if (fzVar != null && zArr[9]) {
                aVar.i(9, fzVar.computeSize());
                this.f241506o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.e(10, this.f241507p);
            }
            if (zArr[11]) {
                aVar.a(11, this.f241508q);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241498d) : 0;
            String str6 = this.f241499e;
            if (str6 != null && zArr[2]) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f241500f;
            if (str7 != null && zArr[3]) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f241501g;
            if (str8 != null && zArr[4]) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f241502h;
            if (str9 != null && zArr[5]) {
                iE += gl5.a.j(5, str9);
            }
            e30 e30Var3 = this.f241503i;
            if (e30Var3 != null && zArr[6]) {
                iE += gl5.a.i(6, e30Var3.computeSize());
            }
            e30 e30Var4 = this.f241504m;
            if (e30Var4 != null && zArr[7]) {
                iE += gl5.a.i(7, e30Var4.computeSize());
            }
            String str10 = this.f241505n;
            if (str10 != null && zArr[8]) {
                iE += gl5.a.j(8, str10);
            }
            fz fzVar2 = this.f241506o;
            if (fzVar2 != null && zArr[9]) {
                iE += gl5.a.i(9, fzVar2.computeSize());
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f241507p);
            }
            return zArr[11] ? iE + gl5.a.a(11, this.f241508q) : iE;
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
                this.f241498d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241499e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241500f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241501g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241502h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e30 e30Var5 = new e30();
                    if (bArr != null && bArr.length > 0) {
                        e30Var5.parseFrom(bArr);
                    }
                    this.f241503i = e30Var5;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    e30 e30Var6 = new e30();
                    if (bArr2 != null && bArr2.length > 0) {
                        e30Var6.parseFrom(bArr2);
                    }
                    this.f241504m = e30Var6;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f241505n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    fz fzVar3 = new fz();
                    if (bArr3 != null && bArr3.length > 0) {
                        fzVar3.parseFrom(bArr3);
                    }
                    this.f241506o = fzVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f241507p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241508q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (k20) super.parseFrom(bArr);
    }
}
