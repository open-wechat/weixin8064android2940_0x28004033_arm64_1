package com.tencent.mm.storage;

import java.util.LinkedList;
import wq4.e24;

/* loaded from: classes7.dex */
public class l8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f183604d;

    /* renamed from: e, reason: collision with root package name */
    public String f183605e;

    /* renamed from: f, reason: collision with root package name */
    public String f183606f;

    /* renamed from: g, reason: collision with root package name */
    public e24 f183607g;

    /* renamed from: h, reason: collision with root package name */
    public int f183608h;

    /* renamed from: i, reason: collision with root package name */
    public y7 f183609i;

    /* renamed from: m, reason: collision with root package name */
    public long f183610m;

    /* renamed from: n, reason: collision with root package name */
    public String f183611n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l8)) {
            return false;
        }
        l8 l8Var = (l8) fVar;
        return oy0.f.a(Integer.valueOf(this.f183604d), Integer.valueOf(l8Var.f183604d)) && oy0.f.a(this.f183605e, l8Var.f183605e) && oy0.f.a(this.f183606f, l8Var.f183606f) && oy0.f.a(this.f183607g, l8Var.f183607g) && oy0.f.a(Integer.valueOf(this.f183608h), Integer.valueOf(l8Var.f183608h)) && oy0.f.a(this.f183609i, l8Var.f183609i) && oy0.f.a(Long.valueOf(this.f183610m), Long.valueOf(l8Var.f183610m)) && oy0.f.a(this.f183611n, l8Var.f183611n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f183604d);
            String str = this.f183605e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f183606f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            e24 e24Var = this.f183607g;
            if (e24Var != null) {
                aVar.i(4, e24Var.computeSize());
                this.f183607g.writeFields(aVar);
            }
            aVar.e(5, this.f183608h);
            y7 y7Var = this.f183609i;
            if (y7Var != null) {
                aVar.i(6, y7Var.computeSize());
                this.f183609i.writeFields(aVar);
            }
            aVar.h(7, this.f183610m);
            String str3 = this.f183611n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f183604d) + 0;
            String str4 = this.f183605e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f183606f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            e24 e24Var2 = this.f183607g;
            if (e24Var2 != null) {
                iE += gl5.a.i(4, e24Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f183608h);
            y7 y7Var2 = this.f183609i;
            if (y7Var2 != null) {
                iE2 += gl5.a.i(6, y7Var2.computeSize());
            }
            int iH = iE2 + gl5.a.h(7, this.f183610m);
            String str6 = this.f183611n;
            return str6 != null ? iH + gl5.a.j(8, str6) : iH;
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
        l8 l8Var = (l8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l8Var.f183604d = aVar3.g(iIntValue);
                return 0;
            case 2:
                l8Var.f183605e = aVar3.k(iIntValue);
                return 0;
            case 3:
                l8Var.f183606f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e24 e24Var3 = new e24();
                    if (bArr != null && bArr.length > 0) {
                        e24Var3.parseFrom(bArr);
                    }
                    l8Var.f183607g = e24Var3;
                }
                return 0;
            case 5:
                l8Var.f183608h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    y7 y7Var3 = new y7();
                    if (bArr2 != null && bArr2.length > 0) {
                        y7Var3.parseFrom(bArr2);
                    }
                    l8Var.f183609i = y7Var3;
                }
                return 0;
            case 7:
                l8Var.f183610m = aVar3.i(iIntValue);
                return 0;
            case 8:
                l8Var.f183611n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
