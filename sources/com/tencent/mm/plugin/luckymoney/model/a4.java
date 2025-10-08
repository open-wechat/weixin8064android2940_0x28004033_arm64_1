package com.tencent.mm.plugin.luckymoney.model;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f136502d;

    /* renamed from: e */
    public long f136503e;

    /* renamed from: f */
    public int f136504f;

    /* renamed from: g */
    public long f136505g;

    /* renamed from: h */
    public int f136506h;

    /* renamed from: i */
    public int f136507i;

    /* renamed from: m */
    public LinkedList f136508m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) fVar;
        return oy0.f.a(Integer.valueOf(this.f136502d), Integer.valueOf(a4Var.f136502d)) && oy0.f.a(Long.valueOf(this.f136503e), Long.valueOf(a4Var.f136503e)) && oy0.f.a(Integer.valueOf(this.f136504f), Integer.valueOf(a4Var.f136504f)) && oy0.f.a(Long.valueOf(this.f136505g), Long.valueOf(a4Var.f136505g)) && oy0.f.a(Integer.valueOf(this.f136506h), Integer.valueOf(a4Var.f136506h)) && oy0.f.a(Integer.valueOf(this.f136507i), Integer.valueOf(a4Var.f136507i)) && oy0.f.a(this.f136508m, a4Var.f136508m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f136502d);
            aVar.h(2, this.f136503e);
            aVar.e(3, this.f136504f);
            aVar.h(4, this.f136505g);
            aVar.e(5, this.f136506h);
            aVar.e(6, this.f136507i);
            aVar.g(7, 8, this.f136508m);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f136502d) + 0 + gl5.a.h(2, this.f136503e) + gl5.a.e(3, this.f136504f) + gl5.a.h(4, this.f136505g) + gl5.a.e(5, this.f136506h) + gl5.a.e(6, this.f136507i) + gl5.a.g(7, 8, this.f136508m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f136508m.clear();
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
        a4 a4Var = (a4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                a4Var.f136502d = aVar3.g(iIntValue);
                return 0;
            case 2:
                a4Var.f136503e = aVar3.i(iIntValue);
                return 0;
            case 3:
                a4Var.f136504f = aVar3.g(iIntValue);
                return 0;
            case 4:
                a4Var.f136505g = aVar3.i(iIntValue);
                return 0;
            case 5:
                a4Var.f136506h = aVar3.g(iIntValue);
                return 0;
            case 6:
                a4Var.f136507i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    b4 b4Var = new b4();
                    if (bArr2 != null && bArr2.length > 0) {
                        b4Var.parseFrom(bArr2);
                    }
                    a4Var.f136508m.add(b4Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
