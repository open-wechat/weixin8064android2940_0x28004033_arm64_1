package gf5;

import java.util.LinkedList;
import wq4.nh5;

/* loaded from: classes8.dex */
public class o1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242865d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f242866e;

    /* renamed from: f, reason: collision with root package name */
    public String f242867f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f242868g;

    /* renamed from: h, reason: collision with root package name */
    public String f242869h;

    /* renamed from: i, reason: collision with root package name */
    public String f242870i;

    /* renamed from: m, reason: collision with root package name */
    public int f242871m;

    /* renamed from: n, reason: collision with root package name */
    public String f242872n;

    /* renamed from: o, reason: collision with root package name */
    public String f242873o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f242874p = new boolean[10];

    static {
        new o1();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) fVar;
        return oy0.f.a(Integer.valueOf(this.f242865d), Integer.valueOf(o1Var.f242865d)) && oy0.f.a(this.f242866e, o1Var.f242866e) && oy0.f.a(this.f242867f, o1Var.f242867f) && oy0.f.a(this.f242868g, o1Var.f242868g) && oy0.f.a(this.f242869h, o1Var.f242869h) && oy0.f.a(this.f242870i, o1Var.f242870i) && oy0.f.a(Integer.valueOf(this.f242871m), Integer.valueOf(o1Var.f242871m)) && oy0.f.a(this.f242872n, o1Var.f242872n) && oy0.f.a(this.f242873o, o1Var.f242873o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242874p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242865d);
            }
            nh5 nh5Var = this.f242866e;
            if (nh5Var != null && zArr[2]) {
                aVar.i(2, nh5Var.computeSize());
                this.f242866e.writeFields(aVar);
            }
            String str = this.f242867f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            nh5 nh5Var2 = this.f242868g;
            if (nh5Var2 != null && zArr[4]) {
                aVar.i(4, nh5Var2.computeSize());
                this.f242868g.writeFields(aVar);
            }
            String str2 = this.f242869h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f242870i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            if (zArr[7]) {
                aVar.e(7, this.f242871m);
            }
            String str4 = this.f242872n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            String str5 = this.f242873o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242865d) : 0;
            nh5 nh5Var3 = this.f242866e;
            if (nh5Var3 != null && zArr[2]) {
                iE += gl5.a.i(2, nh5Var3.computeSize());
            }
            String str6 = this.f242867f;
            if (str6 != null && zArr[3]) {
                iE += gl5.a.j(3, str6);
            }
            nh5 nh5Var4 = this.f242868g;
            if (nh5Var4 != null && zArr[4]) {
                iE += gl5.a.i(4, nh5Var4.computeSize());
            }
            String str7 = this.f242869h;
            if (str7 != null && zArr[5]) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f242870i;
            if (str8 != null && zArr[6]) {
                iE += gl5.a.j(6, str8);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f242871m);
            }
            String str9 = this.f242872n;
            if (str9 != null && zArr[8]) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f242873o;
            return (str10 == null || !zArr[9]) ? iE : iE + gl5.a.j(9, str10);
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
                this.f242865d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var5 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var5.b(bArr);
                    }
                    this.f242866e = nh5Var5;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f242867f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var6 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var6.b(bArr2);
                    }
                    this.f242868g = nh5Var6;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f242869h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242870i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242871m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242872n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242873o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (o1) super.parseFrom(bArr);
    }
}
