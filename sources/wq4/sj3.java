package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sj3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bp3 f409903d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f409904e;

    /* renamed from: f, reason: collision with root package name */
    public bp3 f409905f;

    /* renamed from: g, reason: collision with root package name */
    public jh5 f409906g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sj3)) {
            return false;
        }
        sj3 sj3Var = (sj3) fVar;
        return oy0.f.a(this.f409903d, sj3Var.f409903d) && oy0.f.a(this.f409904e, sj3Var.f409904e) && oy0.f.a(this.f409905f, sj3Var.f409905f) && oy0.f.a(this.f409906g, sj3Var.f409906g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bp3 bp3Var = this.f409903d;
            if (bp3Var != null) {
                aVar.i(1, bp3Var.computeSize());
                this.f409903d.writeFields(aVar);
            }
            g86 g86Var = this.f409904e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f409904e.writeFields(aVar);
            }
            bp3 bp3Var2 = this.f409905f;
            if (bp3Var2 != null) {
                aVar.i(3, bp3Var2.computeSize());
                this.f409905f.writeFields(aVar);
            }
            jh5 jh5Var = this.f409906g;
            if (jh5Var != null) {
                aVar.i(4, jh5Var.computeSize());
                this.f409906g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bp3 bp3Var3 = this.f409903d;
            int i17 = bp3Var3 != null ? 0 + gl5.a.i(1, bp3Var3.computeSize()) : 0;
            g86 g86Var2 = this.f409904e;
            if (g86Var2 != null) {
                i17 += gl5.a.i(2, g86Var2.computeSize());
            }
            bp3 bp3Var4 = this.f409905f;
            if (bp3Var4 != null) {
                i17 += gl5.a.i(3, bp3Var4.computeSize());
            }
            jh5 jh5Var2 = this.f409906g;
            return jh5Var2 != null ? i17 + gl5.a.i(4, jh5Var2.computeSize()) : i17;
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
        sj3 sj3Var = (sj3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                bp3 bp3Var5 = new bp3();
                if (bArr != null && bArr.length > 0) {
                    bp3Var5.parseFrom(bArr);
                }
                sj3Var.f409903d = bp3Var5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                g86 g86Var3 = new g86();
                if (bArr2 != null && bArr2.length > 0) {
                    g86Var3.parseFrom(bArr2);
                }
                sj3Var.f409904e = g86Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                bp3 bp3Var6 = new bp3();
                if (bArr3 != null && bArr3.length > 0) {
                    bp3Var6.parseFrom(bArr3);
                }
                sj3Var.f409905f = bp3Var6;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            jh5 jh5Var3 = new jh5();
            if (bArr4 != null && bArr4.length > 0) {
                jh5Var3.parseFrom(bArr4);
            }
            sj3Var.f409906g = jh5Var3;
        }
        return 0;
    }
}
