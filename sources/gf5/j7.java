package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j7 extends com.tencent.mm.protobuf.f {

    /* renamed from: w, reason: collision with root package name */
    public static final j7 f241228w = new j7();

    /* renamed from: d, reason: collision with root package name */
    public int f241229d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f241230e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f241231f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f241232g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f241233h = 0;

    /* renamed from: i, reason: collision with root package name */
    public u6 f241234i = new u6();

    /* renamed from: m, reason: collision with root package name */
    public String f241235m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f241236n = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f241237o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f241238p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f241239q = false;

    /* renamed from: r, reason: collision with root package name */
    public String f241240r = "";

    /* renamed from: s, reason: collision with root package name */
    public boolean f241241s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f241242t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f241243u = false;

    /* renamed from: v, reason: collision with root package name */
    public String f241244v = "";

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) fVar;
        return oy0.f.a(Integer.valueOf(this.f241229d), Integer.valueOf(j7Var.f241229d)) && oy0.f.a(this.f241230e, j7Var.f241230e) && oy0.f.a(this.f241231f, j7Var.f241231f) && oy0.f.a(Integer.valueOf(this.f241232g), Integer.valueOf(j7Var.f241232g)) && oy0.f.a(Integer.valueOf(this.f241233h), Integer.valueOf(j7Var.f241233h)) && oy0.f.a(this.f241234i, j7Var.f241234i) && oy0.f.a(this.f241235m, j7Var.f241235m) && oy0.f.a(Integer.valueOf(this.f241236n), Integer.valueOf(j7Var.f241236n)) && oy0.f.a(Boolean.valueOf(this.f241237o), Boolean.valueOf(j7Var.f241237o)) && oy0.f.a(Boolean.valueOf(this.f241238p), Boolean.valueOf(j7Var.f241238p)) && oy0.f.a(Boolean.valueOf(this.f241239q), Boolean.valueOf(j7Var.f241239q)) && oy0.f.a(this.f241240r, j7Var.f241240r) && oy0.f.a(Boolean.valueOf(this.f241241s), Boolean.valueOf(j7Var.f241241s)) && oy0.f.a(Boolean.valueOf(this.f241242t), Boolean.valueOf(j7Var.f241242t)) && oy0.f.a(Boolean.valueOf(this.f241243u), Boolean.valueOf(j7Var.f241243u)) && oy0.f.a(this.f241244v, j7Var.f241244v);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f241229d);
            String str = this.f241230e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f241231f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f241232g);
            aVar.e(5, this.f241233h);
            u6 u6Var = this.f241234i;
            if (u6Var != null) {
                aVar.i(6, u6Var.computeSize());
                this.f241234i.writeFields(aVar);
            }
            String str3 = this.f241235m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f241236n);
            aVar.a(9, this.f241237o);
            aVar.a(10, this.f241238p);
            aVar.a(11, this.f241239q);
            String str4 = this.f241240r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.a(13, this.f241241s);
            aVar.a(14, this.f241242t);
            aVar.a(15, this.f241243u);
            String str5 = this.f241244v;
            if (str5 != null) {
                aVar.j(16, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f241229d) + 0;
            String str6 = this.f241230e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f241231f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            int iE2 = iE + gl5.a.e(4, this.f241232g) + gl5.a.e(5, this.f241233h);
            u6 u6Var2 = this.f241234i;
            if (u6Var2 != null) {
                iE2 += gl5.a.i(6, u6Var2.computeSize());
            }
            String str8 = this.f241235m;
            if (str8 != null) {
                iE2 += gl5.a.j(7, str8);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f241236n) + gl5.a.a(9, this.f241237o) + gl5.a.a(10, this.f241238p) + gl5.a.a(11, this.f241239q);
            String str9 = this.f241240r;
            if (str9 != null) {
                iE3 += gl5.a.j(12, str9);
            }
            int iA = iE3 + gl5.a.a(13, this.f241241s) + gl5.a.a(14, this.f241242t) + gl5.a.a(15, this.f241243u);
            String str10 = this.f241244v;
            return str10 != null ? iA + gl5.a.j(16, str10) : iA;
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
                this.f241229d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f241230e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f241231f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f241232g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f241233h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    u6 u6Var3 = new u6();
                    if (bArr != null && bArr.length > 0) {
                        u6Var3.parseFrom(bArr);
                    }
                    this.f241234i = u6Var3;
                }
                return 0;
            case 7:
                this.f241235m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f241236n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f241237o = aVar3.c(iIntValue);
                return 0;
            case 10:
                this.f241238p = aVar3.c(iIntValue);
                return 0;
            case 11:
                this.f241239q = aVar3.c(iIntValue);
                return 0;
            case 12:
                this.f241240r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f241241s = aVar3.c(iIntValue);
                return 0;
            case 14:
                this.f241242t = aVar3.c(iIntValue);
                return 0;
            case 15:
                this.f241243u = aVar3.c(iIntValue);
                return 0;
            case 16:
                this.f241244v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (j7) super.parseFrom(bArr);
    }
}
