package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class r44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408730d;

    /* renamed from: e, reason: collision with root package name */
    public String f408731e;

    /* renamed from: f, reason: collision with root package name */
    public int f408732f;

    /* renamed from: g, reason: collision with root package name */
    public String f408733g;

    /* renamed from: h, reason: collision with root package name */
    public String f408734h;

    /* renamed from: i, reason: collision with root package name */
    public String f408735i;

    /* renamed from: m, reason: collision with root package name */
    public String f408736m;

    /* renamed from: n, reason: collision with root package name */
    public int f408737n;

    /* renamed from: o, reason: collision with root package name */
    public int f408738o;

    /* renamed from: p, reason: collision with root package name */
    public xn3 f408739p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r44)) {
            return false;
        }
        r44 r44Var = (r44) fVar;
        return oy0.f.a(this.f408730d, r44Var.f408730d) && oy0.f.a(this.f408731e, r44Var.f408731e) && oy0.f.a(Integer.valueOf(this.f408732f), Integer.valueOf(r44Var.f408732f)) && oy0.f.a(this.f408733g, r44Var.f408733g) && oy0.f.a(this.f408734h, r44Var.f408734h) && oy0.f.a(this.f408735i, r44Var.f408735i) && oy0.f.a(this.f408736m, r44Var.f408736m) && oy0.f.a(Integer.valueOf(this.f408737n), Integer.valueOf(r44Var.f408737n)) && oy0.f.a(Integer.valueOf(this.f408738o), Integer.valueOf(r44Var.f408738o)) && oy0.f.a(this.f408739p, r44Var.f408739p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408730d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408731e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f408732f);
            String str3 = this.f408733g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f408734h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f408735i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f408736m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f408737n);
            aVar.e(9, this.f408738o);
            xn3 xn3Var = this.f408739p;
            if (xn3Var != null) {
                aVar.i(10, xn3Var.computeSize());
                this.f408739p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f408730d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f408731e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iE = iJ + gl5.a.e(3, this.f408732f);
            String str9 = this.f408733g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f408734h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f408735i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f408736m;
            if (str12 != null) {
                iE += gl5.a.j(7, str12);
            }
            int iE2 = iE + gl5.a.e(8, this.f408737n) + gl5.a.e(9, this.f408738o);
            xn3 xn3Var2 = this.f408739p;
            return xn3Var2 != null ? iE2 + gl5.a.i(10, xn3Var2.computeSize()) : iE2;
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
        r44 r44Var = (r44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r44Var.f408730d = aVar3.k(iIntValue);
                return 0;
            case 2:
                r44Var.f408731e = aVar3.k(iIntValue);
                return 0;
            case 3:
                r44Var.f408732f = aVar3.g(iIntValue);
                return 0;
            case 4:
                r44Var.f408733g = aVar3.k(iIntValue);
                return 0;
            case 5:
                r44Var.f408734h = aVar3.k(iIntValue);
                return 0;
            case 6:
                r44Var.f408735i = aVar3.k(iIntValue);
                return 0;
            case 7:
                r44Var.f408736m = aVar3.k(iIntValue);
                return 0;
            case 8:
                r44Var.f408737n = aVar3.g(iIntValue);
                return 0;
            case 9:
                r44Var.f408738o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xn3 xn3Var3 = new xn3();
                    if (bArr != null && bArr.length > 0) {
                        xn3Var3.parseFrom(bArr);
                    }
                    r44Var.f408739p = xn3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
