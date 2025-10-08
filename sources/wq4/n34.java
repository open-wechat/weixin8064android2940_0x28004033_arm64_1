package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class n34 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f405346d;

    /* renamed from: e */
    public long f405347e;

    /* renamed from: f */
    public final LinkedList f405348f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f405349g = new LinkedList();

    /* renamed from: h */
    public String f405350h;

    /* renamed from: i */
    public String f405351i;

    /* renamed from: m */
    public long f405352m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n34)) {
            return false;
        }
        n34 n34Var = (n34) fVar;
        return oy0.f.a(Long.valueOf(this.f405346d), Long.valueOf(n34Var.f405346d)) && oy0.f.a(Long.valueOf(this.f405347e), Long.valueOf(n34Var.f405347e)) && oy0.f.a(this.f405348f, n34Var.f405348f) && oy0.f.a(this.f405349g, n34Var.f405349g) && oy0.f.a(this.f405350h, n34Var.f405350h) && oy0.f.a(this.f405351i, n34Var.f405351i) && oy0.f.a(Long.valueOf(this.f405352m), Long.valueOf(n34Var.f405352m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405349g;
        LinkedList linkedList2 = this.f405348f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405346d);
            aVar.h(2, this.f405347e);
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            String str = this.f405350h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f405351i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.h(7, this.f405352m);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f405346d) + 0 + gl5.a.h(2, this.f405347e) + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
            String str3 = this.f405350h;
            if (str3 != null) {
                iH += gl5.a.j(5, str3);
            }
            String str4 = this.f405351i;
            if (str4 != null) {
                iH += gl5.a.j(6, str4);
            }
            return iH + gl5.a.h(7, this.f405352m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        n34 n34Var = (n34) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n34Var.f405346d = aVar3.i(iIntValue);
                return 0;
            case 2:
                n34Var.f405347e = aVar3.i(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    m34 m34Var = new m34();
                    if (bArr2 != null && bArr2.length > 0) {
                        m34Var.parseFrom(bArr2);
                    }
                    n34Var.f405348f.add(m34Var);
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    m34 m34Var2 = new m34();
                    if (bArr3 != null && bArr3.length > 0) {
                        m34Var2.parseFrom(bArr3);
                    }
                    n34Var.f405349g.add(m34Var2);
                }
                return 0;
            case 5:
                n34Var.f405350h = aVar3.k(iIntValue);
                return 0;
            case 6:
                n34Var.f405351i = aVar3.k(iIntValue);
                return 0;
            case 7:
                n34Var.f405352m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
