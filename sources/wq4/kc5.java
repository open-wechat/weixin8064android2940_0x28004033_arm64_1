package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kc5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f403035d;

    /* renamed from: e */
    public nh5 f403036e;

    /* renamed from: f */
    public nh5 f403037f;

    /* renamed from: g */
    public nh5 f403038g;

    /* renamed from: h */
    public nh5 f403039h;

    /* renamed from: i */
    public long f403040i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kc5)) {
            return false;
        }
        kc5 kc5Var = (kc5) fVar;
        return oy0.f.a(Integer.valueOf(this.f403035d), Integer.valueOf(kc5Var.f403035d)) && oy0.f.a(this.f403036e, kc5Var.f403036e) && oy0.f.a(this.f403037f, kc5Var.f403037f) && oy0.f.a(this.f403038g, kc5Var.f403038g) && oy0.f.a(this.f403039h, kc5Var.f403039h) && oy0.f.a(Long.valueOf(this.f403040i), Long.valueOf(kc5Var.f403040i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403035d);
            nh5 nh5Var = this.f403036e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f403036e.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f403037f;
            if (nh5Var2 != null) {
                aVar.i(3, nh5Var2.computeSize());
                this.f403037f.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f403038g;
            if (nh5Var3 != null) {
                aVar.i(4, nh5Var3.computeSize());
                this.f403038g.writeFields(aVar);
            }
            nh5 nh5Var4 = this.f403039h;
            if (nh5Var4 != null) {
                aVar.i(5, nh5Var4.computeSize());
                this.f403039h.writeFields(aVar);
            }
            aVar.h(6, this.f403040i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403035d) + 0;
            nh5 nh5Var5 = this.f403036e;
            if (nh5Var5 != null) {
                iE += gl5.a.i(2, nh5Var5.computeSize());
            }
            nh5 nh5Var6 = this.f403037f;
            if (nh5Var6 != null) {
                iE += gl5.a.i(3, nh5Var6.computeSize());
            }
            nh5 nh5Var7 = this.f403038g;
            if (nh5Var7 != null) {
                iE += gl5.a.i(4, nh5Var7.computeSize());
            }
            nh5 nh5Var8 = this.f403039h;
            if (nh5Var8 != null) {
                iE += gl5.a.i(5, nh5Var8.computeSize());
            }
            return iE + gl5.a.h(6, this.f403040i);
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
        kc5 kc5Var = (kc5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kc5Var.f403035d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var9 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var9.b(bArr);
                    }
                    kc5Var.f403036e = nh5Var9;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var10 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var10.b(bArr2);
                    }
                    kc5Var.f403037f = nh5Var10;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    nh5 nh5Var11 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var11.b(bArr3);
                    }
                    kc5Var.f403038g = nh5Var11;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    nh5 nh5Var12 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var12.b(bArr4);
                    }
                    kc5Var.f403039h = nh5Var12;
                }
                return 0;
            case 6:
                kc5Var.f403040i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
