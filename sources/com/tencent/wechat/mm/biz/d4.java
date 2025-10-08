package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d4 extends com.tencent.mm.protobuf.f {

    /* renamed from: o, reason: collision with root package name */
    public static final d4 f203119o = new d4();

    /* renamed from: d, reason: collision with root package name */
    public int f203120d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f203121e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203122f = "";

    /* renamed from: g, reason: collision with root package name */
    public c4 f203123g = c4.f203102g;

    /* renamed from: h, reason: collision with root package name */
    public int f203124h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f203125i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f203126m = 0;

    /* renamed from: n, reason: collision with root package name */
    public b4 f203127n = b4.f203081h;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d4 parseFrom(byte[] bArr) {
        return (d4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) fVar;
        return oy0.f.a(Integer.valueOf(this.f203120d), Integer.valueOf(d4Var.f203120d)) && oy0.f.a(this.f203121e, d4Var.f203121e) && oy0.f.a(this.f203122f, d4Var.f203122f) && oy0.f.a(this.f203123g, d4Var.f203123g) && oy0.f.a(Integer.valueOf(this.f203124h), Integer.valueOf(d4Var.f203124h)) && oy0.f.a(Integer.valueOf(this.f203125i), Integer.valueOf(d4Var.f203125i)) && oy0.f.a(Integer.valueOf(this.f203126m), Integer.valueOf(d4Var.f203126m)) && oy0.f.a(this.f203127n, d4Var.f203127n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203120d);
            String str = this.f203121e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203122f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            c4 c4Var = this.f203123g;
            if (c4Var != null) {
                aVar.i(4, c4Var.computeSize());
                this.f203123g.writeFields(aVar);
            }
            aVar.e(5, this.f203124h);
            aVar.e(6, this.f203125i);
            aVar.e(7, this.f203126m);
            b4 b4Var = this.f203127n;
            if (b4Var != null) {
                aVar.i(8, b4Var.computeSize());
                this.f203127n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203120d) + 0;
            String str3 = this.f203121e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f203122f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            c4 c4Var2 = this.f203123g;
            if (c4Var2 != null) {
                iE += gl5.a.i(4, c4Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f203124h) + gl5.a.e(6, this.f203125i) + gl5.a.e(7, this.f203126m);
            b4 b4Var2 = this.f203127n;
            return b4Var2 != null ? iE2 + gl5.a.i(8, b4Var2.computeSize()) : iE2;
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
                this.f203120d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203121e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203122f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c4 c4Var3 = new c4();
                    if (bArr != null && bArr.length > 0) {
                        c4Var3.parseFrom(bArr);
                    }
                    this.f203123g = c4Var3;
                }
                return 0;
            case 5:
                this.f203124h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203125i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203126m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    b4 b4Var3 = new b4();
                    if (bArr2 != null && bArr2.length > 0) {
                        b4Var3.parseFrom(bArr2);
                    }
                    this.f203127n = b4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
