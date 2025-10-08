package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412658d;

    /* renamed from: e, reason: collision with root package name */
    public sv1 f412659e;

    /* renamed from: f, reason: collision with root package name */
    public int f412660f;

    /* renamed from: g, reason: collision with root package name */
    public int f412661g;

    /* renamed from: h, reason: collision with root package name */
    public int f412662h;

    /* renamed from: i, reason: collision with root package name */
    public int f412663i;

    /* renamed from: m, reason: collision with root package name */
    public int f412664m;

    /* renamed from: n, reason: collision with root package name */
    public int f412665n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vm6)) {
            return false;
        }
        vm6 vm6Var = (vm6) fVar;
        return oy0.f.a(this.f412658d, vm6Var.f412658d) && oy0.f.a(this.f412659e, vm6Var.f412659e) && oy0.f.a(Integer.valueOf(this.f412660f), Integer.valueOf(vm6Var.f412660f)) && oy0.f.a(Integer.valueOf(this.f412661g), Integer.valueOf(vm6Var.f412661g)) && oy0.f.a(Integer.valueOf(this.f412662h), Integer.valueOf(vm6Var.f412662h)) && oy0.f.a(Integer.valueOf(this.f412663i), Integer.valueOf(vm6Var.f412663i)) && oy0.f.a(Integer.valueOf(this.f412664m), Integer.valueOf(vm6Var.f412664m)) && oy0.f.a(Integer.valueOf(this.f412665n), Integer.valueOf(vm6Var.f412665n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412658d;
            if (str != null) {
                aVar.j(1, str);
            }
            sv1 sv1Var = this.f412659e;
            if (sv1Var != null) {
                aVar.i(2, sv1Var.computeSize());
                this.f412659e.writeFields(aVar);
            }
            aVar.e(3, this.f412660f);
            aVar.e(4, this.f412661g);
            aVar.e(5, this.f412662h);
            aVar.e(6, this.f412663i);
            aVar.e(7, this.f412664m);
            aVar.e(8, this.f412665n);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f412658d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            sv1 sv1Var2 = this.f412659e;
            if (sv1Var2 != null) {
                iJ += gl5.a.i(2, sv1Var2.computeSize());
            }
            return iJ + gl5.a.e(3, this.f412660f) + gl5.a.e(4, this.f412661g) + gl5.a.e(5, this.f412662h) + gl5.a.e(6, this.f412663i) + gl5.a.e(7, this.f412664m) + gl5.a.e(8, this.f412665n);
        }
        if (i16 == 2) {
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
        vm6 vm6Var = (vm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vm6Var.f412658d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sv1 sv1Var3 = new sv1();
                    if (bArr != null && bArr.length > 0) {
                        sv1Var3.parseFrom(bArr);
                    }
                    vm6Var.f412659e = sv1Var3;
                }
                return 0;
            case 3:
                vm6Var.f412660f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vm6Var.f412661g = aVar3.g(iIntValue);
                return 0;
            case 5:
                vm6Var.f412662h = aVar3.g(iIntValue);
                return 0;
            case 6:
                vm6Var.f412663i = aVar3.g(iIntValue);
                return 0;
            case 7:
                vm6Var.f412664m = aVar3.g(iIntValue);
                return 0;
            case 8:
                vm6Var.f412665n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
