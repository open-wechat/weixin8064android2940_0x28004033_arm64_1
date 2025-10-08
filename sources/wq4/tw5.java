package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tw5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411121d;

    /* renamed from: f, reason: collision with root package name */
    public int f411123f;

    /* renamed from: h, reason: collision with root package name */
    public int f411125h;

    /* renamed from: m, reason: collision with root package name */
    public int f411127m;

    /* renamed from: o, reason: collision with root package name */
    public int f411129o;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f411122e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f411124g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f411126i = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f411128n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tw5)) {
            return false;
        }
        tw5 tw5Var = (tw5) fVar;
        return oy0.f.a(Integer.valueOf(this.f411121d), Integer.valueOf(tw5Var.f411121d)) && oy0.f.a(this.f411122e, tw5Var.f411122e) && oy0.f.a(Integer.valueOf(this.f411123f), Integer.valueOf(tw5Var.f411123f)) && oy0.f.a(this.f411124g, tw5Var.f411124g) && oy0.f.a(Integer.valueOf(this.f411125h), Integer.valueOf(tw5Var.f411125h)) && oy0.f.a(this.f411126i, tw5Var.f411126i) && oy0.f.a(Integer.valueOf(this.f411127m), Integer.valueOf(tw5Var.f411127m)) && oy0.f.a(this.f411128n, tw5Var.f411128n) && oy0.f.a(Integer.valueOf(this.f411129o), Integer.valueOf(tw5Var.f411129o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411126i;
        LinkedList linkedList2 = this.f411122e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411121d);
            aVar.g(2, 8, linkedList2);
            aVar.e(3, this.f411123f);
            aVar.k(4, 2, this.f411124g);
            aVar.e(5, this.f411125h);
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f411127m);
            aVar.k(8, 2, this.f411128n);
            aVar.e(9, this.f411129o);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f411121d) + 0 + gl5.a.g(2, 8, linkedList2) + gl5.a.e(3, this.f411123f) + gl5.a.k(4, 2, this.f411124g) + gl5.a.e(5, this.f411125h) + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f411127m) + gl5.a.k(8, 2, this.f411128n) + gl5.a.e(9, this.f411129o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            this.f411124g.clear();
            linkedList.clear();
            this.f411128n.clear();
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
        tw5 tw5Var = (tw5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tw5Var.f411121d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var.b(bArr2);
                    }
                    tw5Var.f411122e.add(oh5Var);
                }
                return 0;
            case 3:
                tw5Var.f411123f = aVar3.g(iIntValue);
                return 0;
            case 4:
                byte[] bArr3 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr3, 0, bArr3.length);
                LinkedList linkedList3 = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList3.add(Integer.valueOf(aVar4.f()));
                }
                tw5Var.f411124g = linkedList3;
                return 0;
            case 5:
                tw5Var.f411125h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr4 = (byte[]) linkedListJ2.get(i18);
                    oh5 oh5Var2 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var2.b(bArr4);
                    }
                    tw5Var.f411126i.add(oh5Var2);
                }
                return 0;
            case 7:
                tw5Var.f411127m = aVar3.g(iIntValue);
                return 0;
            case 8:
                byte[] bArr5 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar5 = new jl5.a(bArr5, 0, bArr5.length);
                LinkedList linkedList4 = new LinkedList();
                while (aVar5.f280927c < aVar5.f280926b) {
                    linkedList4.add(Integer.valueOf(aVar5.f()));
                }
                tw5Var.f411128n = linkedList4;
                return 0;
            case 9:
                tw5Var.f411129o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
