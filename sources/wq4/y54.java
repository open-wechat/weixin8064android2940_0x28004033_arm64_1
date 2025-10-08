package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f414939d;

    /* renamed from: e */
    public int f414940e;

    /* renamed from: f */
    public String f414941f;

    /* renamed from: g */
    public String f414942g;

    /* renamed from: h */
    public final LinkedList f414943h = new LinkedList();

    /* renamed from: i */
    public final LinkedList f414944i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y54)) {
            return false;
        }
        y54 y54Var = (y54) fVar;
        return oy0.f.a(this.f414939d, y54Var.f414939d) && oy0.f.a(Integer.valueOf(this.f414940e), Integer.valueOf(y54Var.f414940e)) && oy0.f.a(this.f414941f, y54Var.f414941f) && oy0.f.a(this.f414942g, y54Var.f414942g) && oy0.f.a(this.f414943h, y54Var.f414943h) && oy0.f.a(this.f414944i, y54Var.f414944i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414944i;
        LinkedList linkedList2 = this.f414943h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414939d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f414940e);
            String str2 = this.f414941f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414942g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.g(5, 8, linkedList2);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f414939d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f414940e);
            String str5 = this.f414941f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f414942g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            return iJ + gl5.a.g(5, 8, linkedList2) + gl5.a.g(6, 8, linkedList);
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
        y54 y54Var = (y54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y54Var.f414939d = aVar3.k(iIntValue);
                return 0;
            case 2:
                y54Var.f414940e = aVar3.g(iIntValue);
                return 0;
            case 3:
                y54Var.f414941f = aVar3.k(iIntValue);
                return 0;
            case 4:
                y54Var.f414942g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    c64 c64Var = new c64();
                    if (bArr2 != null && bArr2.length > 0) {
                        c64Var.parseFrom(bArr2);
                    }
                    y54Var.f414943h.add(c64Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    g54 g54Var = new g54();
                    if (bArr3 != null && bArr3.length > 0) {
                        g54Var.parseFrom(bArr3);
                    }
                    y54Var.f414944i.add(g54Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
