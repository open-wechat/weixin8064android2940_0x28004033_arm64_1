package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ci4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public g86 f396431d;

    /* renamed from: e */
    public ei4 f396432e;

    /* renamed from: f */
    public di4 f396433f;

    /* renamed from: g */
    public di4 f396434g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ci4)) {
            return false;
        }
        ci4 ci4Var = (ci4) fVar;
        return oy0.f.a(this.f396431d, ci4Var.f396431d) && oy0.f.a(this.f396432e, ci4Var.f396432e) && oy0.f.a(this.f396433f, ci4Var.f396433f) && oy0.f.a(this.f396434g, ci4Var.f396434g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f396431d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f396431d.writeFields(aVar);
            }
            ei4 ei4Var = this.f396432e;
            if (ei4Var != null) {
                aVar.i(2, ei4Var.computeSize());
                this.f396432e.writeFields(aVar);
            }
            di4 di4Var = this.f396433f;
            if (di4Var != null) {
                aVar.i(3, di4Var.computeSize());
                this.f396433f.writeFields(aVar);
            }
            di4 di4Var2 = this.f396434g;
            if (di4Var2 != null) {
                aVar.i(4, di4Var2.computeSize());
                this.f396434g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var2 = this.f396431d;
            int i17 = g86Var2 != null ? 0 + gl5.a.i(1, g86Var2.computeSize()) : 0;
            ei4 ei4Var2 = this.f396432e;
            if (ei4Var2 != null) {
                i17 += gl5.a.i(2, ei4Var2.computeSize());
            }
            di4 di4Var3 = this.f396433f;
            if (di4Var3 != null) {
                i17 += gl5.a.i(3, di4Var3.computeSize());
            }
            di4 di4Var4 = this.f396434g;
            return di4Var4 != null ? i17 + gl5.a.i(4, di4Var4.computeSize()) : i17;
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
        ci4 ci4Var = (ci4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                g86 g86Var3 = new g86();
                if (bArr != null && bArr.length > 0) {
                    g86Var3.parseFrom(bArr);
                }
                ci4Var.f396431d = g86Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ei4 ei4Var3 = new ei4();
                if (bArr2 != null && bArr2.length > 0) {
                    ei4Var3.parseFrom(bArr2);
                }
                ci4Var.f396432e = ei4Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                di4 di4Var5 = new di4();
                if (bArr3 != null && bArr3.length > 0) {
                    di4Var5.parseFrom(bArr3);
                }
                ci4Var.f396433f = di4Var5;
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
            di4 di4Var6 = new di4();
            if (bArr4 != null && bArr4.length > 0) {
                di4Var6.parseFrom(bArr4);
            }
            ci4Var.f396434g = di4Var6;
        }
        return 0;
    }
}
