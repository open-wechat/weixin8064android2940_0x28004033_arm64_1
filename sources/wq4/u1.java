package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g86 f411214d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f411215e;

    /* renamed from: f, reason: collision with root package name */
    public jh5 f411216f;

    /* renamed from: g, reason: collision with root package name */
    public t50 f411217g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) fVar;
        return oy0.f.a(this.f411214d, u1Var.f411214d) && oy0.f.a(this.f411215e, u1Var.f411215e) && oy0.f.a(this.f411216f, u1Var.f411216f) && oy0.f.a(this.f411217g, u1Var.f411217g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f411214d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f411214d.writeFields(aVar);
            }
            g86 g86Var2 = this.f411215e;
            if (g86Var2 != null) {
                aVar.i(2, g86Var2.computeSize());
                this.f411215e.writeFields(aVar);
            }
            jh5 jh5Var = this.f411216f;
            if (jh5Var != null) {
                aVar.i(3, jh5Var.computeSize());
                this.f411216f.writeFields(aVar);
            }
            t50 t50Var = this.f411217g;
            if (t50Var != null) {
                aVar.i(4, t50Var.computeSize());
                this.f411217g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var3 = this.f411214d;
            int i17 = g86Var3 != null ? 0 + gl5.a.i(1, g86Var3.computeSize()) : 0;
            g86 g86Var4 = this.f411215e;
            if (g86Var4 != null) {
                i17 += gl5.a.i(2, g86Var4.computeSize());
            }
            jh5 jh5Var2 = this.f411216f;
            if (jh5Var2 != null) {
                i17 += gl5.a.i(3, jh5Var2.computeSize());
            }
            t50 t50Var2 = this.f411217g;
            return t50Var2 != null ? i17 + gl5.a.i(4, t50Var2.computeSize()) : i17;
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
        u1 u1Var = (u1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                g86 g86Var5 = new g86();
                if (bArr != null && bArr.length > 0) {
                    g86Var5.parseFrom(bArr);
                }
                u1Var.f411214d = g86Var5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                g86 g86Var6 = new g86();
                if (bArr2 != null && bArr2.length > 0) {
                    g86Var6.parseFrom(bArr2);
                }
                u1Var.f411215e = g86Var6;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                jh5 jh5Var3 = new jh5();
                if (bArr3 != null && bArr3.length > 0) {
                    jh5Var3.parseFrom(bArr3);
                }
                u1Var.f411216f = jh5Var3;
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
            t50 t50Var3 = new t50();
            if (bArr4 != null && bArr4.length > 0) {
                t50Var3.parseFrom(bArr4);
            }
            u1Var.f411217g = t50Var3;
        }
        return 0;
    }
}
