package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fg0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399038d;

    /* renamed from: e, reason: collision with root package name */
    public int f399039e;

    /* renamed from: f, reason: collision with root package name */
    public String f399040f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f399041g;

    /* renamed from: h, reason: collision with root package name */
    public int f399042h;

    /* renamed from: m, reason: collision with root package name */
    public int f399044m;

    /* renamed from: o, reason: collision with root package name */
    public int f399046o;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f399043i = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f399045n = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f399047p = new LinkedList();

    static {
        new fg0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fg0 parseFrom(byte[] bArr) {
        return (fg0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fg0)) {
            return false;
        }
        fg0 fg0Var = (fg0) fVar;
        return oy0.f.a(Integer.valueOf(this.f399038d), Integer.valueOf(fg0Var.f399038d)) && oy0.f.a(Integer.valueOf(this.f399039e), Integer.valueOf(fg0Var.f399039e)) && oy0.f.a(this.f399040f, fg0Var.f399040f) && oy0.f.a(this.f399041g, fg0Var.f399041g) && oy0.f.a(Integer.valueOf(this.f399042h), Integer.valueOf(fg0Var.f399042h)) && oy0.f.a(this.f399043i, fg0Var.f399043i) && oy0.f.a(Integer.valueOf(this.f399044m), Integer.valueOf(fg0Var.f399044m)) && oy0.f.a(this.f399045n, fg0Var.f399045n) && oy0.f.a(Integer.valueOf(this.f399046o), Integer.valueOf(fg0Var.f399046o)) && oy0.f.a(this.f399047p, fg0Var.f399047p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fg0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399047p;
        LinkedList linkedList2 = this.f399045n;
        LinkedList linkedList3 = this.f399043i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399038d);
            aVar.e(2, this.f399039e);
            String str = this.f399040f;
            if (str != null) {
                aVar.j(3, str);
            }
            nh5 nh5Var = this.f399041g;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f399041g.writeFields(aVar);
            }
            aVar.e(5, this.f399042h);
            aVar.g(6, 8, linkedList3);
            aVar.e(7, this.f399044m);
            aVar.g(8, 8, linkedList2);
            aVar.e(9, this.f399046o);
            aVar.g(10, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399038d) + 0 + gl5.a.e(2, this.f399039e);
            String str2 = this.f399040f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            nh5 nh5Var2 = this.f399041g;
            if (nh5Var2 != null) {
                iE += gl5.a.i(4, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(5, this.f399042h) + gl5.a.g(6, 8, linkedList3) + gl5.a.e(7, this.f399044m) + gl5.a.g(8, 8, linkedList2) + gl5.a.e(9, this.f399046o) + gl5.a.g(10, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f399038d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f399039e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f399040f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    this.f399041g = nh5Var3;
                }
                return 0;
            case 5:
                this.f399042h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    rf0 rf0Var = new rf0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rf0Var.parseFrom(bArr2);
                    }
                    linkedList3.add(rf0Var);
                }
                return 0;
            case 7:
                this.f399044m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    gg0 gg0Var = new gg0();
                    if (bArr3 != null && bArr3.length > 0) {
                        gg0Var.parseFrom(bArr3);
                    }
                    linkedList2.add(gg0Var);
                }
                return 0;
            case 9:
                this.f399046o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    cf0 cf0Var = new cf0();
                    if (bArr4 != null && bArr4.length > 0) {
                        cf0Var.parseFrom(bArr4);
                    }
                    linkedList.add(cf0Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
