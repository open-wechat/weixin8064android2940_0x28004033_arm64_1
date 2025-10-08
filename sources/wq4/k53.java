package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class k53 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public af5 f402899d;

    /* renamed from: e, reason: collision with root package name */
    public o14 f402900e;

    /* renamed from: f, reason: collision with root package name */
    public int f402901f;

    /* renamed from: g, reason: collision with root package name */
    public int f402902g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f402903h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f402904i;

    /* renamed from: m, reason: collision with root package name */
    public int f402905m;

    /* renamed from: n, reason: collision with root package name */
    public String f402906n;

    /* renamed from: o, reason: collision with root package name */
    public String f402907o;

    /* renamed from: p, reason: collision with root package name */
    public String f402908p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k53)) {
            return false;
        }
        k53 k53Var = (k53) fVar;
        return oy0.f.a(this.f402899d, k53Var.f402899d) && oy0.f.a(this.f402900e, k53Var.f402900e) && oy0.f.a(Integer.valueOf(this.f402901f), Integer.valueOf(k53Var.f402901f)) && oy0.f.a(Integer.valueOf(this.f402902g), Integer.valueOf(k53Var.f402902g)) && oy0.f.a(Boolean.valueOf(this.f402903h), Boolean.valueOf(k53Var.f402903h)) && oy0.f.a(Boolean.valueOf(this.f402904i), Boolean.valueOf(k53Var.f402904i)) && oy0.f.a(Integer.valueOf(this.f402905m), Integer.valueOf(k53Var.f402905m)) && oy0.f.a(this.f402906n, k53Var.f402906n) && oy0.f.a(this.f402907o, k53Var.f402907o) && oy0.f.a(this.f402908p, k53Var.f402908p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            af5 af5Var = this.f402899d;
            if (af5Var != null) {
                aVar.i(1, af5Var.computeSize());
                this.f402899d.writeFields(aVar);
            }
            o14 o14Var = this.f402900e;
            if (o14Var != null) {
                aVar.i(2, o14Var.computeSize());
                this.f402900e.writeFields(aVar);
            }
            aVar.e(3, this.f402901f);
            aVar.e(4, this.f402902g);
            aVar.a(5, this.f402903h);
            aVar.a(6, this.f402904i);
            aVar.e(7, this.f402905m);
            String str = this.f402906n;
            if (str != null) {
                aVar.j(8, str);
            }
            String str2 = this.f402907o;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            String str3 = this.f402908p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            af5 af5Var2 = this.f402899d;
            int i17 = af5Var2 != null ? 0 + gl5.a.i(1, af5Var2.computeSize()) : 0;
            o14 o14Var2 = this.f402900e;
            if (o14Var2 != null) {
                i17 += gl5.a.i(2, o14Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f402901f) + gl5.a.e(4, this.f402902g) + gl5.a.a(5, this.f402903h) + gl5.a.a(6, this.f402904i) + gl5.a.e(7, this.f402905m);
            String str4 = this.f402906n;
            if (str4 != null) {
                iE += gl5.a.j(8, str4);
            }
            String str5 = this.f402907o;
            if (str5 != null) {
                iE += gl5.a.j(9, str5);
            }
            String str6 = this.f402908p;
            return str6 != null ? iE + gl5.a.j(10, str6) : iE;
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
        k53 k53Var = (k53) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    af5 af5Var3 = new af5();
                    if (bArr != null && bArr.length > 0) {
                        af5Var3.parseFrom(bArr);
                    }
                    k53Var.f402899d = af5Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    o14 o14Var3 = new o14();
                    if (bArr2 != null && bArr2.length > 0) {
                        o14Var3.parseFrom(bArr2);
                    }
                    k53Var.f402900e = o14Var3;
                }
                return 0;
            case 3:
                k53Var.f402901f = aVar3.g(iIntValue);
                return 0;
            case 4:
                k53Var.f402902g = aVar3.g(iIntValue);
                return 0;
            case 5:
                k53Var.f402903h = aVar3.c(iIntValue);
                return 0;
            case 6:
                k53Var.f402904i = aVar3.c(iIntValue);
                return 0;
            case 7:
                k53Var.f402905m = aVar3.g(iIntValue);
                return 0;
            case 8:
                k53Var.f402906n = aVar3.k(iIntValue);
                return 0;
            case 9:
                k53Var.f402907o = aVar3.k(iIntValue);
                return 0;
            case 10:
                k53Var.f402908p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
