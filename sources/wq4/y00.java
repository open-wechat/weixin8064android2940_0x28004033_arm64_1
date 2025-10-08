package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class y00 extends com.tencent.mm.protobuf.f implements vt5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414805d;

    /* renamed from: e, reason: collision with root package name */
    public int f414806e;

    /* renamed from: f, reason: collision with root package name */
    public int f414807f;

    /* renamed from: g, reason: collision with root package name */
    public int f414808g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f414809h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f414810i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f414811m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public int f414812n;

    /* renamed from: o, reason: collision with root package name */
    public int f414813o;

    /* renamed from: p, reason: collision with root package name */
    public int f414814p;

    /* renamed from: q, reason: collision with root package name */
    public om3 f414815q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y00)) {
            return false;
        }
        y00 y00Var = (y00) fVar;
        return oy0.f.a(Integer.valueOf(this.f414805d), Integer.valueOf(y00Var.f414805d)) && oy0.f.a(Integer.valueOf(this.f414806e), Integer.valueOf(y00Var.f414806e)) && oy0.f.a(Integer.valueOf(this.f414807f), Integer.valueOf(y00Var.f414807f)) && oy0.f.a(Integer.valueOf(this.f414808g), Integer.valueOf(y00Var.f414808g)) && oy0.f.a(this.f414809h, y00Var.f414809h) && oy0.f.a(this.f414810i, y00Var.f414810i) && oy0.f.a(this.f414811m, y00Var.f414811m) && oy0.f.a(Integer.valueOf(this.f414812n), Integer.valueOf(y00Var.f414812n)) && oy0.f.a(Integer.valueOf(this.f414813o), Integer.valueOf(y00Var.f414813o)) && oy0.f.a(Integer.valueOf(this.f414814p), Integer.valueOf(y00Var.f414814p)) && oy0.f.a(this.f414815q, y00Var.f414815q);
    }

    @Override // wq4.vt5
    public final int getRet() {
        return this.f414805d;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414811m;
        LinkedList linkedList2 = this.f414810i;
        LinkedList linkedList3 = this.f414809h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414805d);
            aVar.e(2, this.f414806e);
            aVar.e(3, this.f414807f);
            aVar.e(4, this.f414808g);
            aVar.g(5, 8, linkedList3);
            aVar.g(6, 8, linkedList2);
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f414812n);
            aVar.e(9, this.f414813o);
            aVar.e(10, this.f414814p);
            om3 om3Var = this.f414815q;
            if (om3Var != null) {
                aVar.i(11, om3Var.computeSize());
                this.f414815q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414805d) + 0 + gl5.a.e(2, this.f414806e) + gl5.a.e(3, this.f414807f) + gl5.a.e(4, this.f414808g) + gl5.a.g(5, 8, linkedList3) + gl5.a.g(6, 8, linkedList2) + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f414812n) + gl5.a.e(9, this.f414813o) + gl5.a.e(10, this.f414814p);
            om3 om3Var2 = this.f414815q;
            return om3Var2 != null ? iE + gl5.a.i(11, om3Var2.computeSize()) : iE;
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
        y00 y00Var = (y00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y00Var.f414805d = aVar3.g(iIntValue);
                return 0;
            case 2:
                y00Var.f414806e = aVar3.g(iIntValue);
                return 0;
            case 3:
                y00Var.f414807f = aVar3.g(iIntValue);
                return 0;
            case 4:
                y00Var.f414808g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    n26 n26Var = new n26();
                    if (bArr2 != null && bArr2.length > 0) {
                        n26Var.parseFrom(bArr2);
                    }
                    y00Var.f414809h.add(n26Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    n26 n26Var2 = new n26();
                    if (bArr3 != null && bArr3.length > 0) {
                        n26Var2.parseFrom(bArr3);
                    }
                    y00Var.f414810i.add(n26Var2);
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    n26 n26Var3 = new n26();
                    if (bArr4 != null && bArr4.length > 0) {
                        n26Var3.parseFrom(bArr4);
                    }
                    y00Var.f414811m.add(n26Var3);
                }
                return 0;
            case 8:
                y00Var.f414812n = aVar3.g(iIntValue);
                return 0;
            case 9:
                y00Var.f414813o = aVar3.g(iIntValue);
                return 0;
            case 10:
                y00Var.f414814p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    om3 om3Var3 = new om3();
                    if (bArr5 != null && bArr5.length > 0) {
                        om3Var3.parseFrom(bArr5);
                    }
                    y00Var.f414815q = om3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
