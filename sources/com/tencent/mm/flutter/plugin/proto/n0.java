package com.tencent.mm.flutter.plugin.proto;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f64057d;

    /* renamed from: e, reason: collision with root package name */
    public String f64058e;

    /* renamed from: f, reason: collision with root package name */
    public int f64059f;

    /* renamed from: g, reason: collision with root package name */
    public String f64060g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f64061h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public String f64062i;

    /* renamed from: m, reason: collision with root package name */
    public String f64063m;

    /* renamed from: n, reason: collision with root package name */
    public String f64064n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) fVar;
        return oy0.f.a(Long.valueOf(this.f64057d), Long.valueOf(n0Var.f64057d)) && oy0.f.a(this.f64058e, n0Var.f64058e) && oy0.f.a(Integer.valueOf(this.f64059f), Integer.valueOf(n0Var.f64059f)) && oy0.f.a(this.f64060g, n0Var.f64060g) && oy0.f.a(this.f64061h, n0Var.f64061h) && oy0.f.a(this.f64062i, n0Var.f64062i) && oy0.f.a(this.f64063m, n0Var.f64063m) && oy0.f.a(this.f64064n, n0Var.f64064n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f64057d);
            String str = this.f64058e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f64059f);
            String str2 = this.f64060g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, this.f64061h);
            String str3 = this.f64062i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f64063m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f64064n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f64057d) + 0;
            String str6 = this.f64058e;
            if (str6 != null) {
                iH += gl5.a.j(2, str6);
            }
            int iE = iH + gl5.a.e(3, this.f64059f);
            String str7 = this.f64060g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            int iG = iE + gl5.a.g(5, 8, this.f64061h);
            String str8 = this.f64062i;
            if (str8 != null) {
                iG += gl5.a.j(6, str8);
            }
            String str9 = this.f64063m;
            if (str9 != null) {
                iG += gl5.a.j(7, str9);
            }
            String str10 = this.f64064n;
            return str10 != null ? iG + gl5.a.j(8, str10) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f64061h.clear();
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
        n0 n0Var = (n0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n0Var.f64057d = aVar3.i(iIntValue);
                return 0;
            case 2:
                n0Var.f64058e = aVar3.k(iIntValue);
                return 0;
            case 3:
                n0Var.f64059f = aVar3.g(iIntValue);
                return 0;
            case 4:
                n0Var.f64060g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    o0 o0Var = new o0();
                    if (bArr2 != null && bArr2.length > 0) {
                        o0Var.parseFrom(bArr2);
                    }
                    n0Var.f64061h.add(o0Var);
                }
                return 0;
            case 6:
                n0Var.f64062i = aVar3.k(iIntValue);
                return 0;
            case 7:
                n0Var.f64063m = aVar3.k(iIntValue);
                return 0;
            case 8:
                n0Var.f64064n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
