package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ti6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f410791d;

    /* renamed from: e */
    public int f410792e;

    /* renamed from: f */
    public String f410793f;

    /* renamed from: g */
    public String f410794g;

    /* renamed from: h */
    public String f410795h;

    /* renamed from: i */
    public String f410796i;

    /* renamed from: m */
    public final LinkedList f410797m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ti6)) {
            return false;
        }
        ti6 ti6Var = (ti6) fVar;
        return oy0.f.a(Integer.valueOf(this.f410791d), Integer.valueOf(ti6Var.f410791d)) && oy0.f.a(Integer.valueOf(this.f410792e), Integer.valueOf(ti6Var.f410792e)) && oy0.f.a(this.f410793f, ti6Var.f410793f) && oy0.f.a(this.f410794g, ti6Var.f410794g) && oy0.f.a(this.f410795h, ti6Var.f410795h) && oy0.f.a(this.f410796i, ti6Var.f410796i) && oy0.f.a(this.f410797m, ti6Var.f410797m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410797m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410791d);
            aVar.e(2, this.f410792e);
            String str = this.f410793f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f410794g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f410795h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f410796i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410791d) + 0 + gl5.a.e(2, this.f410792e);
            String str5 = this.f410793f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f410794g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f410795h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f410796i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            return iE + gl5.a.g(7, 8, linkedList);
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
        ti6 ti6Var = (ti6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ti6Var.f410791d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ti6Var.f410792e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ti6Var.f410793f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ti6Var.f410794g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ti6Var.f410795h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ti6Var.f410796i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    us usVar = new us();
                    if (bArr2 != null && bArr2.length > 0) {
                        usVar.parseFrom(bArr2);
                    }
                    ti6Var.f410797m.add(usVar);
                }
                return 0;
            default:
                return -1;
        }
    }
}
