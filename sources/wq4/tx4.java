package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411137d;

    /* renamed from: e, reason: collision with root package name */
    public String f411138e;

    /* renamed from: f, reason: collision with root package name */
    public int f411139f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f411140g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f411141h;

    /* renamed from: i, reason: collision with root package name */
    public int f411142i;

    /* renamed from: m, reason: collision with root package name */
    public int f411143m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tx4)) {
            return false;
        }
        tx4 tx4Var = (tx4) fVar;
        return oy0.f.a(this.f411137d, tx4Var.f411137d) && oy0.f.a(this.f411138e, tx4Var.f411138e) && oy0.f.a(Integer.valueOf(this.f411139f), Integer.valueOf(tx4Var.f411139f)) && oy0.f.a(this.f411140g, tx4Var.f411140g) && oy0.f.a(this.f411141h, tx4Var.f411141h) && oy0.f.a(Integer.valueOf(this.f411142i), Integer.valueOf(tx4Var.f411142i)) && oy0.f.a(Integer.valueOf(this.f411143m), Integer.valueOf(tx4Var.f411143m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411140g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411137d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411138e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f411139f);
            aVar.g(4, 8, linkedList);
            String str3 = this.f411141h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f411142i);
            aVar.e(7, this.f411143m);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f411137d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f411138e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f411139f) + gl5.a.g(4, 8, linkedList);
            String str6 = this.f411141h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f411142i) + gl5.a.e(7, this.f411143m);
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
        tx4 tx4Var = (tx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tx4Var.f411137d = aVar3.k(iIntValue);
                return 0;
            case 2:
                tx4Var.f411138e = aVar3.k(iIntValue);
                return 0;
            case 3:
                tx4Var.f411139f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    lx4 lx4Var = new lx4();
                    if (bArr2 != null && bArr2.length > 0) {
                        lx4Var.parseFrom(bArr2);
                    }
                    tx4Var.f411140g.add(lx4Var);
                }
                return 0;
            case 5:
                tx4Var.f411141h = aVar3.k(iIntValue);
                return 0;
            case 6:
                tx4Var.f411142i = aVar3.g(iIntValue);
                return 0;
            case 7:
                tx4Var.f411143m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
