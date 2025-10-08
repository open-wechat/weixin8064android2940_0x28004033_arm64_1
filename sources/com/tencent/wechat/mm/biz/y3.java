package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class y3 extends com.tencent.mm.protobuf.f {

    /* renamed from: p, reason: collision with root package name */
    public static final y3 f203661p = new y3();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.wechat.iam.biz.g f203662d = new com.tencent.wechat.iam.biz.g();

    /* renamed from: e, reason: collision with root package name */
    public String f203663e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203664f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203665g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f203666h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f203667i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f203668m = "";

    /* renamed from: n, reason: collision with root package name */
    public boolean f203669n = false;

    /* renamed from: o, reason: collision with root package name */
    public z3 f203670o = new z3();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y3)) {
            return false;
        }
        y3 y3Var = (y3) fVar;
        return oy0.f.a(this.f203662d, y3Var.f203662d) && oy0.f.a(this.f203663e, y3Var.f203663e) && oy0.f.a(this.f203664f, y3Var.f203664f) && oy0.f.a(this.f203665g, y3Var.f203665g) && oy0.f.a(Integer.valueOf(this.f203666h), Integer.valueOf(y3Var.f203666h)) && oy0.f.a(this.f203667i, y3Var.f203667i) && oy0.f.a(this.f203668m, y3Var.f203668m) && oy0.f.a(Boolean.valueOf(this.f203669n), Boolean.valueOf(y3Var.f203669n)) && oy0.f.a(this.f203670o, y3Var.f203670o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.wechat.iam.biz.g gVar = this.f203662d;
            if (gVar != null) {
                aVar.i(1, gVar.computeSize());
                this.f203662d.writeFields(aVar);
            }
            String str = this.f203663e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203664f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f203665g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f203666h);
            String str4 = this.f203667i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f203668m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.a(8, this.f203669n);
            z3 z3Var = this.f203670o;
            if (z3Var != null) {
                aVar.i(9, z3Var.computeSize());
                this.f203670o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.wechat.iam.biz.g gVar2 = this.f203662d;
            int i17 = gVar2 != null ? 0 + gl5.a.i(1, gVar2.computeSize()) : 0;
            String str6 = this.f203663e;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f203664f;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f203665g;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            int iE = i17 + gl5.a.e(5, this.f203666h);
            String str9 = this.f203667i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f203668m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iA = iE + gl5.a.a(8, this.f203669n);
            z3 z3Var2 = this.f203670o;
            return z3Var2 != null ? iA + gl5.a.i(9, z3Var2.computeSize()) : iA;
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    com.tencent.wechat.iam.biz.g gVar3 = new com.tencent.wechat.iam.biz.g();
                    if (bArr != null && bArr.length > 0) {
                        gVar3.parseFrom(bArr);
                    }
                    this.f203662d = gVar3;
                }
                return 0;
            case 2:
                this.f203663e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203664f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203665g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203666h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203667i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203668m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203669n = aVar3.c(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    z3 z3Var3 = new z3();
                    if (bArr2 != null && bArr2.length > 0) {
                        z3Var3.parseFrom(bArr2);
                    }
                    this.f203670o = z3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (y3) super.parseFrom(bArr);
    }
}
