package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class bo0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395770d;

    /* renamed from: e, reason: collision with root package name */
    public String f395771e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f395772f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f395773g;

    /* renamed from: h, reason: collision with root package name */
    public int f395774h;

    /* renamed from: i, reason: collision with root package name */
    public n06 f395775i;

    /* renamed from: m, reason: collision with root package name */
    public em6 f395776m;

    /* renamed from: n, reason: collision with root package name */
    public String f395777n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bo0)) {
            return false;
        }
        bo0 bo0Var = (bo0) fVar;
        return oy0.f.a(this.f395770d, bo0Var.f395770d) && oy0.f.a(this.f395771e, bo0Var.f395771e) && oy0.f.a(this.f395772f, bo0Var.f395772f) && oy0.f.a(this.f395773g, bo0Var.f395773g) && oy0.f.a(Integer.valueOf(this.f395774h), Integer.valueOf(bo0Var.f395774h)) && oy0.f.a(this.f395775i, bo0Var.f395775i) && oy0.f.a(this.f395776m, bo0Var.f395776m) && oy0.f.a(this.f395777n, bo0Var.f395777n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395772f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395770d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395771e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            String str3 = this.f395773g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f395774h);
            n06 n06Var = this.f395775i;
            if (n06Var != null) {
                aVar.i(6, n06Var.computeSize());
                this.f395775i.writeFields(aVar);
            }
            em6 em6Var = this.f395776m;
            if (em6Var != null) {
                aVar.i(7, em6Var.computeSize());
                this.f395776m.writeFields(aVar);
            }
            String str4 = this.f395777n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f395770d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f395771e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList);
            String str7 = this.f395773g;
            if (str7 != null) {
                iG += gl5.a.j(4, str7);
            }
            int iE = iG + gl5.a.e(5, this.f395774h);
            n06 n06Var2 = this.f395775i;
            if (n06Var2 != null) {
                iE += gl5.a.i(6, n06Var2.computeSize());
            }
            em6 em6Var2 = this.f395776m;
            if (em6Var2 != null) {
                iE += gl5.a.i(7, em6Var2.computeSize());
            }
            String str8 = this.f395777n;
            return str8 != null ? iE + gl5.a.j(8, str8) : iE;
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
        bo0 bo0Var = (bo0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bo0Var.f395770d = aVar3.k(iIntValue);
                return 0;
            case 2:
                bo0Var.f395771e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    co0 co0Var = new co0();
                    if (bArr2 != null && bArr2.length > 0) {
                        co0Var.parseFrom(bArr2);
                    }
                    bo0Var.f395772f.add(co0Var);
                }
                return 0;
            case 4:
                bo0Var.f395773g = aVar3.k(iIntValue);
                return 0;
            case 5:
                bo0Var.f395774h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    n06 n06Var3 = new n06();
                    if (bArr3 != null && bArr3.length > 0) {
                        n06Var3.parseFrom(bArr3);
                    }
                    bo0Var.f395775i = n06Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    em6 em6Var3 = new em6();
                    if (bArr4 != null && bArr4.length > 0) {
                        em6Var3.parseFrom(bArr4);
                    }
                    bo0Var.f395776m = em6Var3;
                }
                return 0;
            case 8:
                bo0Var.f395777n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
