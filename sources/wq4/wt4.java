package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class wt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413716d;

    /* renamed from: e, reason: collision with root package name */
    public int f413717e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f413718f;

    /* renamed from: g, reason: collision with root package name */
    public int f413719g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f413720h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wt4)) {
            return false;
        }
        wt4 wt4Var = (wt4) fVar;
        return oy0.f.a(Integer.valueOf(this.f413716d), Integer.valueOf(wt4Var.f413716d)) && oy0.f.a(Integer.valueOf(this.f413717e), Integer.valueOf(wt4Var.f413717e)) && oy0.f.a(this.f413718f, wt4Var.f413718f) && oy0.f.a(Integer.valueOf(this.f413719g), Integer.valueOf(wt4Var.f413719g)) && oy0.f.a(this.f413720h, wt4Var.f413720h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413716d);
            aVar.e(2, this.f413717e);
            nh5 nh5Var = this.f413718f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f413718f.writeFields(aVar);
            }
            aVar.e(4, this.f413719g);
            nh5 nh5Var2 = this.f413720h;
            if (nh5Var2 != null) {
                aVar.i(5, nh5Var2.computeSize());
                this.f413720h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413716d) + 0 + gl5.a.e(2, this.f413717e);
            nh5 nh5Var3 = this.f413718f;
            if (nh5Var3 != null) {
                iE += gl5.a.i(3, nh5Var3.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f413719g);
            nh5 nh5Var4 = this.f413720h;
            return nh5Var4 != null ? iE2 + gl5.a.i(5, nh5Var4.computeSize()) : iE2;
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
        wt4 wt4Var = (wt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wt4Var.f413716d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wt4Var.f413717e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                nh5 nh5Var5 = new nh5();
                if (bArr != null && bArr.length > 0) {
                    nh5Var5.b(bArr);
                }
                wt4Var.f413718f = nh5Var5;
            }
            return 0;
        }
        if (iIntValue == 4) {
            wt4Var.f413719g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            nh5 nh5Var6 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var6.b(bArr2);
            }
            wt4Var.f413720h = nh5Var6;
        }
        return 0;
    }
}
