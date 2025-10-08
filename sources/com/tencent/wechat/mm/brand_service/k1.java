package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f203873d;

    /* renamed from: e */
    public long f203874e;

    /* renamed from: f */
    public int f203875f;

    /* renamed from: g */
    public String f203876g;

    /* renamed from: h */
    public int f203877h;

    /* renamed from: i */
    public String f203878i;

    /* renamed from: m */
    public com.tencent.mm.protobuf.g f203879m;

    /* renamed from: n */
    public int f203880n;

    /* renamed from: o */
    public w0 f203881o;

    /* renamed from: p */
    public b1 f203882p;

    /* renamed from: q */
    public f0 f203883q;

    /* renamed from: r */
    public x0 f203884r;

    static {
        new k1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public k1 parseFrom(byte[] bArr) {
        return (k1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203873d), Integer.valueOf(k1Var.f203873d)) && oy0.f.a(Long.valueOf(this.f203874e), Long.valueOf(k1Var.f203874e)) && oy0.f.a(Integer.valueOf(this.f203875f), Integer.valueOf(k1Var.f203875f)) && oy0.f.a(this.f203876g, k1Var.f203876g) && oy0.f.a(Integer.valueOf(this.f203877h), Integer.valueOf(k1Var.f203877h)) && oy0.f.a(this.f203878i, k1Var.f203878i) && oy0.f.a(this.f203879m, k1Var.f203879m) && oy0.f.a(Integer.valueOf(this.f203880n), Integer.valueOf(k1Var.f203880n)) && oy0.f.a(this.f203881o, k1Var.f203881o) && oy0.f.a(this.f203882p, k1Var.f203882p) && oy0.f.a(this.f203883q, k1Var.f203883q) && oy0.f.a(this.f203884r, k1Var.f203884r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203873d);
            aVar.h(2, this.f203874e);
            aVar.e(3, this.f203875f);
            String str = this.f203876g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f203877h);
            String str2 = this.f203878i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f203879m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.e(31, this.f203880n);
            w0 w0Var = this.f203881o;
            if (w0Var != null) {
                aVar.i(32, w0Var.computeSize());
                this.f203881o.writeFields(aVar);
            }
            b1 b1Var = this.f203882p;
            if (b1Var != null) {
                aVar.i(61, b1Var.computeSize());
                this.f203882p.writeFields(aVar);
            }
            f0 f0Var = this.f203883q;
            if (f0Var != null) {
                aVar.i(62, f0Var.computeSize());
                this.f203883q.writeFields(aVar);
            }
            x0 x0Var = this.f203884r;
            if (x0Var == null) {
                return 0;
            }
            aVar.i(91, x0Var.computeSize());
            this.f203884r.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203873d) + 0 + gl5.a.h(2, this.f203874e) + gl5.a.e(3, this.f203875f);
            String str3 = this.f203876g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            int iE2 = iE + gl5.a.e(5, this.f203877h);
            String str4 = this.f203878i;
            if (str4 != null) {
                iE2 += gl5.a.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f203879m;
            if (gVar2 != null) {
                iE2 += gl5.a.b(7, gVar2);
            }
            int iE3 = iE2 + gl5.a.e(31, this.f203880n);
            w0 w0Var2 = this.f203881o;
            if (w0Var2 != null) {
                iE3 += gl5.a.i(32, w0Var2.computeSize());
            }
            b1 b1Var2 = this.f203882p;
            if (b1Var2 != null) {
                iE3 += gl5.a.i(61, b1Var2.computeSize());
            }
            f0 f0Var2 = this.f203883q;
            if (f0Var2 != null) {
                iE3 += gl5.a.i(62, f0Var2.computeSize());
            }
            x0 x0Var2 = this.f203884r;
            return x0Var2 != null ? iE3 + gl5.a.i(91, x0Var2.computeSize()) : iE3;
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
        if (iIntValue == 31) {
            this.f203880n = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 32) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                w0 w0Var3 = new w0();
                if (bArr != null && bArr.length > 0) {
                    w0Var3.parseFrom(bArr);
                }
                this.f203881o = w0Var3;
            }
            return 0;
        }
        if (iIntValue == 61) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                b1 b1Var3 = new b1();
                if (bArr2 != null && bArr2.length > 0) {
                    b1Var3.parseFrom(bArr2);
                }
                this.f203882p = b1Var3;
            }
            return 0;
        }
        if (iIntValue == 62) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                f0 f0Var3 = new f0();
                if (bArr3 != null && bArr3.length > 0) {
                    f0Var3.parseFrom(bArr3);
                }
                this.f203883q = f0Var3;
            }
            return 0;
        }
        if (iIntValue == 91) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i26 = 0; i26 < size4; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                x0 x0Var3 = new x0();
                if (bArr4 != null && bArr4.length > 0) {
                    x0Var3.parseFrom(bArr4);
                }
                this.f203884r = x0Var3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f203873d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203874e = aVar3.i(iIntValue);
                return 0;
            case 3:
                this.f203875f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203876g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203877h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203878i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203879m = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
