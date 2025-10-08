package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class rr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f409235d;

    /* renamed from: e */
    public int f409236e;

    /* renamed from: g */
    public int f409238g;

    /* renamed from: h */
    public int f409239h;

    /* renamed from: i */
    public rf5 f409240i;

    /* renamed from: m */
    public int f409241m;

    /* renamed from: o */
    public boolean f409243o;

    /* renamed from: f */
    public final LinkedList f409237f = new LinkedList();

    /* renamed from: n */
    public final LinkedList f409242n = new LinkedList();

    /* renamed from: p */
    public final LinkedList f409244p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rr4)) {
            return false;
        }
        rr4 rr4Var = (rr4) fVar;
        return oy0.f.a(this.f409235d, rr4Var.f409235d) && oy0.f.a(Integer.valueOf(this.f409236e), Integer.valueOf(rr4Var.f409236e)) && oy0.f.a(this.f409237f, rr4Var.f409237f) && oy0.f.a(Integer.valueOf(this.f409238g), Integer.valueOf(rr4Var.f409238g)) && oy0.f.a(Integer.valueOf(this.f409239h), Integer.valueOf(rr4Var.f409239h)) && oy0.f.a(this.f409240i, rr4Var.f409240i) && oy0.f.a(Integer.valueOf(this.f409241m), Integer.valueOf(rr4Var.f409241m)) && oy0.f.a(this.f409242n, rr4Var.f409242n) && oy0.f.a(Boolean.valueOf(this.f409243o), Boolean.valueOf(rr4Var.f409243o)) && oy0.f.a(this.f409244p, rr4Var.f409244p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409244p;
        LinkedList linkedList2 = this.f409242n;
        LinkedList linkedList3 = this.f409237f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409235d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f409236e);
            aVar.g(3, 8, linkedList3);
            aVar.e(4, this.f409238g);
            aVar.e(5, this.f409239h);
            rf5 rf5Var = this.f409240i;
            if (rf5Var != null) {
                aVar.i(6, rf5Var.computeSize());
                this.f409240i.writeFields(aVar);
            }
            aVar.e(7, this.f409241m);
            aVar.g(8, 8, linkedList2);
            aVar.a(9, this.f409243o);
            aVar.g(10, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409235d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f409236e) + gl5.a.g(3, 8, linkedList3) + gl5.a.e(4, this.f409238g) + gl5.a.e(5, this.f409239h);
            rf5 rf5Var2 = this.f409240i;
            if (rf5Var2 != null) {
                iJ += gl5.a.i(6, rf5Var2.computeSize());
            }
            return iJ + gl5.a.e(7, this.f409241m) + gl5.a.g(8, 8, linkedList2) + gl5.a.a(9, this.f409243o) + gl5.a.g(10, 8, linkedList);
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
        rr4 rr4Var = (rr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rr4Var.f409235d = aVar3.k(iIntValue);
                return 0;
            case 2:
                rr4Var.f409236e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    qr4 qr4Var = new qr4();
                    if (bArr2 != null && bArr2.length > 0) {
                        qr4Var.parseFrom(bArr2);
                    }
                    rr4Var.f409237f.add(qr4Var);
                }
                return 0;
            case 4:
                rr4Var.f409238g = aVar3.g(iIntValue);
                return 0;
            case 5:
                rr4Var.f409239h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    rf5 rf5Var3 = new rf5();
                    if (bArr3 != null && bArr3.length > 0) {
                        rf5Var3.parseFrom(bArr3);
                    }
                    rr4Var.f409240i = rf5Var3;
                }
                return 0;
            case 7:
                rr4Var.f409241m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    pr4 pr4Var = new pr4();
                    if (bArr4 != null && bArr4.length > 0) {
                        pr4Var.parseFrom(bArr4);
                    }
                    rr4Var.f409242n.add(pr4Var);
                }
                return 0;
            case 9:
                rr4Var.f409243o = aVar3.c(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    rf5 rf5Var4 = new rf5();
                    if (bArr5 != null && bArr5.length > 0) {
                        rf5Var4.parseFrom(bArr5);
                    }
                    rr4Var.f409244p.add(rf5Var4);
                }
                return 0;
            default:
                return -1;
        }
    }
}
