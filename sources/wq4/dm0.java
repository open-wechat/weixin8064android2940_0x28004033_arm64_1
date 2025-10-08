package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class dm0 extends com.tencent.mm.protobuf.f implements vt5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397432d;

    /* renamed from: e, reason: collision with root package name */
    public c20 f397433e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f397434f;

    /* renamed from: g, reason: collision with root package name */
    public int f397435g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dm0)) {
            return false;
        }
        dm0 dm0Var = (dm0) fVar;
        return oy0.f.a(Integer.valueOf(this.f397432d), Integer.valueOf(dm0Var.f397432d)) && oy0.f.a(this.f397433e, dm0Var.f397433e) && oy0.f.a(this.f397434f, dm0Var.f397434f) && oy0.f.a(Integer.valueOf(this.f397435g), Integer.valueOf(dm0Var.f397435g));
    }

    @Override // wq4.vt5
    public final int getRet() {
        return this.f397432d;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397432d);
            c20 c20Var = this.f397433e;
            if (c20Var != null) {
                aVar.i(2, c20Var.computeSize());
                this.f397433e.writeFields(aVar);
            }
            nh5 nh5Var = this.f397434f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f397434f.writeFields(aVar);
            }
            aVar.e(4, this.f397435g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397432d) + 0;
            c20 c20Var2 = this.f397433e;
            if (c20Var2 != null) {
                iE += gl5.a.i(2, c20Var2.computeSize());
            }
            nh5 nh5Var2 = this.f397434f;
            if (nh5Var2 != null) {
                iE += gl5.a.i(3, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(4, this.f397435g);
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
        dm0 dm0Var = (dm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dm0Var.f397432d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                c20 c20Var3 = new c20();
                if (bArr != null && bArr.length > 0) {
                    c20Var3.parseFrom(bArr);
                }
                dm0Var.f397433e = c20Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            dm0Var.f397435g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            nh5 nh5Var3 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var3.b(bArr2);
            }
            dm0Var.f397434f = nh5Var3;
        }
        return 0;
    }
}
