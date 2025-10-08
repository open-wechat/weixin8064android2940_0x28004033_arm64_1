package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a4 extends com.tencent.mm.protobuf.f {

    /* renamed from: u */
    public static final a4 f203032u = new a4();

    /* renamed from: d */
    public int f203033d = 0;

    /* renamed from: e */
    public long f203034e = 0;

    /* renamed from: f */
    public int f203035f = 0;

    /* renamed from: g */
    public String f203036g = "";

    /* renamed from: h */
    public int f203037h = 0;

    /* renamed from: i */
    public String f203038i = "";

    /* renamed from: m */
    public com.tencent.mm.protobuf.g f203039m;

    /* renamed from: n */
    public boolean f203040n;

    /* renamed from: o */
    public com.tencent.mm.protobuf.g f203041o;

    /* renamed from: p */
    public int f203042p;

    /* renamed from: q */
    public v2 f203043q;

    /* renamed from: r */
    public e3 f203044r;

    /* renamed from: s */
    public f2 f203045s;

    /* renamed from: t */
    public w2 f203046t;

    public a4() {
        com.tencent.mm.protobuf.g gVar = com.tencent.mm.protobuf.g.f181695b;
        this.f203039m = gVar;
        this.f203040n = false;
        this.f203041o = gVar;
        this.f203042p = 0;
        this.f203043q = v2.f203585f;
        this.f203044r = e3.f203144e;
        this.f203045s = f2.f203157e;
        this.f203046t = w2.f203607f;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public a4 parseFrom(byte[] bArr) {
        return (a4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) fVar;
        return oy0.f.a(Integer.valueOf(this.f203033d), Integer.valueOf(a4Var.f203033d)) && oy0.f.a(Long.valueOf(this.f203034e), Long.valueOf(a4Var.f203034e)) && oy0.f.a(Integer.valueOf(this.f203035f), Integer.valueOf(a4Var.f203035f)) && oy0.f.a(this.f203036g, a4Var.f203036g) && oy0.f.a(Integer.valueOf(this.f203037h), Integer.valueOf(a4Var.f203037h)) && oy0.f.a(this.f203038i, a4Var.f203038i) && oy0.f.a(this.f203039m, a4Var.f203039m) && oy0.f.a(Boolean.valueOf(this.f203040n), Boolean.valueOf(a4Var.f203040n)) && oy0.f.a(this.f203041o, a4Var.f203041o) && oy0.f.a(Integer.valueOf(this.f203042p), Integer.valueOf(a4Var.f203042p)) && oy0.f.a(this.f203043q, a4Var.f203043q) && oy0.f.a(this.f203044r, a4Var.f203044r) && oy0.f.a(this.f203045s, a4Var.f203045s) && oy0.f.a(this.f203046t, a4Var.f203046t);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203033d);
            aVar.h(2, this.f203034e);
            aVar.e(3, this.f203035f);
            String str = this.f203036g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f203037h);
            String str2 = this.f203038i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f203039m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.a(8, this.f203040n);
            com.tencent.mm.protobuf.g gVar2 = this.f203041o;
            if (gVar2 != null) {
                aVar.b(9, gVar2);
            }
            aVar.e(31, this.f203042p);
            v2 v2Var = this.f203043q;
            if (v2Var != null) {
                aVar.i(32, v2Var.computeSize());
                this.f203043q.writeFields(aVar);
            }
            e3 e3Var = this.f203044r;
            if (e3Var != null) {
                aVar.i(61, e3Var.computeSize());
                this.f203044r.writeFields(aVar);
            }
            f2 f2Var = this.f203045s;
            if (f2Var != null) {
                aVar.i(62, f2Var.computeSize());
                this.f203045s.writeFields(aVar);
            }
            w2 w2Var = this.f203046t;
            if (w2Var != null) {
                aVar.i(91, w2Var.computeSize());
                this.f203046t.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203033d) + 0 + gl5.a.h(2, this.f203034e) + gl5.a.e(3, this.f203035f);
            String str3 = this.f203036g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            int iE2 = iE + gl5.a.e(5, this.f203037h);
            String str4 = this.f203038i;
            if (str4 != null) {
                iE2 += gl5.a.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f203039m;
            if (gVar3 != null) {
                iE2 += gl5.a.b(7, gVar3);
            }
            int iA = iE2 + gl5.a.a(8, this.f203040n);
            com.tencent.mm.protobuf.g gVar4 = this.f203041o;
            if (gVar4 != null) {
                iA += gl5.a.b(9, gVar4);
            }
            int iE3 = iA + gl5.a.e(31, this.f203042p);
            v2 v2Var2 = this.f203043q;
            if (v2Var2 != null) {
                iE3 += gl5.a.i(32, v2Var2.computeSize());
            }
            e3 e3Var2 = this.f203044r;
            if (e3Var2 != null) {
                iE3 += gl5.a.i(61, e3Var2.computeSize());
            }
            f2 f2Var2 = this.f203045s;
            if (f2Var2 != null) {
                iE3 += gl5.a.i(62, f2Var2.computeSize());
            }
            w2 w2Var2 = this.f203046t;
            return w2Var2 != null ? iE3 + gl5.a.i(91, w2Var2.computeSize()) : iE3;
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
            this.f203042p = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 32) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                v2 v2Var3 = new v2();
                if (bArr != null && bArr.length > 0) {
                    v2Var3.parseFrom(bArr);
                }
                this.f203043q = v2Var3;
            }
            return 0;
        }
        if (iIntValue == 61) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                e3 e3Var3 = new e3();
                if (bArr2 != null && bArr2.length > 0) {
                    e3Var3.parseFrom(bArr2);
                }
                this.f203044r = e3Var3;
            }
            return 0;
        }
        if (iIntValue == 62) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                f2 f2Var3 = new f2();
                if (bArr3 != null && bArr3.length > 0) {
                    f2Var3.parseFrom(bArr3);
                }
                this.f203045s = f2Var3;
            }
            return 0;
        }
        if (iIntValue == 91) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i26 = 0; i26 < size4; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                w2 w2Var3 = new w2();
                if (bArr4 != null && bArr4.length > 0) {
                    w2Var3.parseFrom(bArr4);
                }
                this.f203046t = w2Var3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f203033d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203034e = aVar3.i(iIntValue);
                return 0;
            case 3:
                this.f203035f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203036g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203037h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203038i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203039m = aVar3.d(iIntValue);
                return 0;
            case 8:
                this.f203040n = aVar3.c(iIntValue);
                return 0;
            case 9:
                this.f203041o = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
