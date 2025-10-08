package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class to5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410901d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f410902e = false;

    /* renamed from: f, reason: collision with root package name */
    public String f410903f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f410904g = -1;

    /* renamed from: h, reason: collision with root package name */
    public String f410905h = "";

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f410906i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f410907m = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof to5)) {
            return false;
        }
        to5 to5Var = (to5) fVar;
        return oy0.f.a(Integer.valueOf(this.f410901d), Integer.valueOf(to5Var.f410901d)) && oy0.f.a(Boolean.valueOf(this.f410902e), Boolean.valueOf(to5Var.f410902e)) && oy0.f.a(this.f410903f, to5Var.f410903f) && oy0.f.a(Long.valueOf(this.f410904g), Long.valueOf(to5Var.f410904g)) && oy0.f.a(this.f410905h, to5Var.f410905h) && oy0.f.a(this.f410906i, to5Var.f410906i) && oy0.f.a(Boolean.valueOf(this.f410907m), Boolean.valueOf(to5Var.f410907m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410906i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410901d);
            aVar.a(2, this.f410902e);
            String str = this.f410903f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f410904g);
            String str2 = this.f410905h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.g(6, 8, linkedList);
            aVar.a(7, this.f410907m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410901d) + 0 + gl5.a.a(2, this.f410902e);
            String str3 = this.f410903f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            int iH = iE + gl5.a.h(4, this.f410904g);
            String str4 = this.f410905h;
            if (str4 != null) {
                iH += gl5.a.j(5, str4);
            }
            return iH + gl5.a.g(6, 8, linkedList) + gl5.a.a(7, this.f410907m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        to5 to5Var = (to5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                to5Var.f410901d = aVar3.g(iIntValue);
                return 0;
            case 2:
                to5Var.f410902e = aVar3.c(iIntValue);
                return 0;
            case 3:
                to5Var.f410903f = aVar3.k(iIntValue);
                return 0;
            case 4:
                to5Var.f410904g = aVar3.i(iIntValue);
                return 0;
            case 5:
                to5Var.f410905h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    sm3 sm3Var = new sm3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sm3Var.parseFrom(bArr2);
                    }
                    to5Var.f410906i.add(sm3Var);
                }
                return 0;
            case 7:
                to5Var.f410907m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
