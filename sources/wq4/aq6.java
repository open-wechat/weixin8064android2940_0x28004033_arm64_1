package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class aq6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bc5 f395013d;

    /* renamed from: e, reason: collision with root package name */
    public cb0 f395014e;

    /* renamed from: f, reason: collision with root package name */
    public int f395015f;

    /* renamed from: h, reason: collision with root package name */
    public int f395017h;

    /* renamed from: m, reason: collision with root package name */
    public int f395019m;

    /* renamed from: n, reason: collision with root package name */
    public bc5 f395020n;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f395016g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f395018i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aq6)) {
            return false;
        }
        aq6 aq6Var = (aq6) fVar;
        return oy0.f.a(this.f395013d, aq6Var.f395013d) && oy0.f.a(this.f395014e, aq6Var.f395014e) && oy0.f.a(Integer.valueOf(this.f395015f), Integer.valueOf(aq6Var.f395015f)) && oy0.f.a(this.f395016g, aq6Var.f395016g) && oy0.f.a(Integer.valueOf(this.f395017h), Integer.valueOf(aq6Var.f395017h)) && oy0.f.a(this.f395018i, aq6Var.f395018i) && oy0.f.a(Integer.valueOf(this.f395019m), Integer.valueOf(aq6Var.f395019m)) && oy0.f.a(this.f395020n, aq6Var.f395020n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bc5 bc5Var = this.f395013d;
            if (bc5Var != null) {
                aVar.i(1, bc5Var.computeSize());
                this.f395013d.writeFields(aVar);
            }
            cb0 cb0Var = this.f395014e;
            if (cb0Var != null) {
                aVar.i(2, cb0Var.computeSize());
                this.f395014e.writeFields(aVar);
            }
            aVar.e(3, this.f395015f);
            aVar.k(4, 2, this.f395016g);
            aVar.e(5, this.f395017h);
            aVar.k(6, 2, this.f395018i);
            aVar.e(7, this.f395019m);
            bc5 bc5Var2 = this.f395020n;
            if (bc5Var2 != null) {
                aVar.i(8, bc5Var2.computeSize());
                this.f395020n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bc5 bc5Var3 = this.f395013d;
            int i17 = bc5Var3 != null ? 0 + gl5.a.i(1, bc5Var3.computeSize()) : 0;
            cb0 cb0Var2 = this.f395014e;
            if (cb0Var2 != null) {
                i17 += gl5.a.i(2, cb0Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f395015f) + gl5.a.k(4, 2, this.f395016g) + gl5.a.e(5, this.f395017h) + gl5.a.k(6, 2, this.f395018i) + gl5.a.e(7, this.f395019m);
            bc5 bc5Var4 = this.f395020n;
            return bc5Var4 != null ? iE + gl5.a.i(8, bc5Var4.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f395016g.clear();
            this.f395018i.clear();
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
        aq6 aq6Var = (aq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    bc5 bc5Var5 = new bc5();
                    if (bArr2 != null && bArr2.length > 0) {
                        bc5Var5.parseFrom(bArr2);
                    }
                    aq6Var.f395013d = bc5Var5;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    cb0 cb0Var3 = new cb0();
                    if (bArr3 != null && bArr3.length > 0) {
                        cb0Var3.parseFrom(bArr3);
                    }
                    aq6Var.f395014e = cb0Var3;
                }
                return 0;
            case 3:
                aq6Var.f395015f = aVar3.g(iIntValue);
                return 0;
            case 4:
                byte[] bArr4 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr4, 0, bArr4.length);
                LinkedList linkedList = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Integer.valueOf(aVar4.f()));
                }
                aq6Var.f395016g = linkedList;
                return 0;
            case 5:
                aq6Var.f395017h = aVar3.g(iIntValue);
                return 0;
            case 6:
                byte[] bArr5 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar5 = new jl5.a(bArr5, 0, bArr5.length);
                LinkedList linkedList2 = new LinkedList();
                while (aVar5.f280927c < aVar5.f280926b) {
                    linkedList2.add(Integer.valueOf(aVar5.f()));
                }
                aq6Var.f395018i = linkedList2;
                return 0;
            case 7:
                aq6Var.f395019m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr6 = (byte[]) linkedListJ3.get(i26);
                    bc5 bc5Var6 = new bc5();
                    if (bArr6 != null && bArr6.length > 0) {
                        bc5Var6.parseFrom(bArr6);
                    }
                    aq6Var.f395020n = bc5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
