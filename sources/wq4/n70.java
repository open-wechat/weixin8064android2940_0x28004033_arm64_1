package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class n70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405444d;

    /* renamed from: e, reason: collision with root package name */
    public s47 f405445e;

    /* renamed from: g, reason: collision with root package name */
    public int f405447g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f405449i;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f405446f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f405448h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f405450m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n70)) {
            return false;
        }
        n70 n70Var = (n70) fVar;
        return oy0.f.a(Integer.valueOf(this.f405444d), Integer.valueOf(n70Var.f405444d)) && oy0.f.a(this.f405445e, n70Var.f405445e) && oy0.f.a(this.f405446f, n70Var.f405446f) && oy0.f.a(Integer.valueOf(this.f405447g), Integer.valueOf(n70Var.f405447g)) && oy0.f.a(this.f405448h, n70Var.f405448h) && oy0.f.a(Boolean.valueOf(this.f405449i), Boolean.valueOf(n70Var.f405449i)) && oy0.f.a(this.f405450m, n70Var.f405450m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405450m;
        LinkedList linkedList2 = this.f405448h;
        LinkedList linkedList3 = this.f405446f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405444d);
            s47 s47Var = this.f405445e;
            if (s47Var != null) {
                aVar.i(2, s47Var.computeSize());
                this.f405445e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList3);
            aVar.e(4, this.f405447g);
            aVar.g(5, 8, linkedList2);
            aVar.a(6, this.f405449i);
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405444d) + 0;
            s47 s47Var2 = this.f405445e;
            if (s47Var2 != null) {
                iE += gl5.a.i(2, s47Var2.computeSize());
            }
            return iE + gl5.a.g(3, 8, linkedList3) + gl5.a.e(4, this.f405447g) + gl5.a.g(5, 8, linkedList2) + gl5.a.a(6, this.f405449i) + gl5.a.g(7, 8, linkedList);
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
        n70 n70Var = (n70) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n70Var.f405444d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    s47 s47Var3 = new s47();
                    if (bArr2 != null && bArr2.length > 0) {
                        s47Var3.parseFrom(bArr2);
                    }
                    n70Var.f405445e = s47Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    c06 c06Var = new c06();
                    if (bArr3 != null && bArr3.length > 0) {
                        c06Var.parseFrom(bArr3);
                    }
                    n70Var.f405446f.add(c06Var);
                }
                return 0;
            case 4:
                n70Var.f405447g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    p47 p47Var = new p47();
                    if (bArr4 != null && bArr4.length > 0) {
                        p47Var.parseFrom(bArr4);
                    }
                    n70Var.f405448h.add(p47Var);
                }
                return 0;
            case 6:
                n70Var.f405449i = aVar3.c(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    b06 b06Var = new b06();
                    if (bArr5 != null && bArr5.length > 0) {
                        b06Var.parseFrom(bArr5);
                    }
                    n70Var.f405450m.add(b06Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
