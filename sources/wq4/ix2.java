package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ix2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f401949d;

    /* renamed from: e */
    public int f401950e;

    /* renamed from: h */
    public String f401953h;

    /* renamed from: i */
    public String f401954i;

    /* renamed from: n */
    public int f401956n;

    /* renamed from: o */
    public boolean f401957o;

    /* renamed from: f */
    public final LinkedList f401951f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f401952g = new LinkedList();

    /* renamed from: m */
    public final LinkedList f401955m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ix2)) {
            return false;
        }
        ix2 ix2Var = (ix2) fVar;
        return oy0.f.a(this.f401949d, ix2Var.f401949d) && oy0.f.a(Integer.valueOf(this.f401950e), Integer.valueOf(ix2Var.f401950e)) && oy0.f.a(this.f401951f, ix2Var.f401951f) && oy0.f.a(this.f401952g, ix2Var.f401952g) && oy0.f.a(this.f401953h, ix2Var.f401953h) && oy0.f.a(this.f401954i, ix2Var.f401954i) && oy0.f.a(this.f401955m, ix2Var.f401955m) && oy0.f.a(Integer.valueOf(this.f401956n), Integer.valueOf(ix2Var.f401956n)) && oy0.f.a(Boolean.valueOf(this.f401957o), Boolean.valueOf(ix2Var.f401957o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401955m;
        LinkedList linkedList2 = this.f401952g;
        LinkedList linkedList3 = this.f401951f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401949d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401950e);
            aVar.g(3, 8, linkedList3);
            aVar.g(4, 8, linkedList2);
            String str2 = this.f401953h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f401954i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f401956n);
            aVar.a(9, this.f401957o);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f401949d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f401950e) + gl5.a.g(3, 8, linkedList3) + gl5.a.g(4, 8, linkedList2);
            String str5 = this.f401953h;
            if (str5 != null) {
                iJ += gl5.a.j(5, str5);
            }
            String str6 = this.f401954i;
            if (str6 != null) {
                iJ += gl5.a.j(6, str6);
            }
            return iJ + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f401956n) + gl5.a.a(9, this.f401957o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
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
        ix2 ix2Var = (ix2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ix2Var.f401949d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ix2Var.f401950e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    cx2 cx2Var = new cx2();
                    if (bArr2 != null && bArr2.length > 0) {
                        cx2Var.parseFrom(bArr2);
                    }
                    ix2Var.f401951f.add(cx2Var);
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    kx2 kx2Var = new kx2();
                    if (bArr3 != null && bArr3.length > 0) {
                        kx2Var.parseFrom(bArr3);
                    }
                    ix2Var.f401952g.add(kx2Var);
                }
                return 0;
            case 5:
                ix2Var.f401953h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ix2Var.f401954i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    jx2 jx2Var = new jx2();
                    if (bArr4 != null && bArr4.length > 0) {
                        jx2Var.parseFrom(bArr4);
                    }
                    ix2Var.f401955m.add(jx2Var);
                }
                return 0;
            case 8:
                ix2Var.f401956n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ix2Var.f401957o = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
