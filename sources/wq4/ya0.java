package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ya0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g86 f415033d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f415034e;

    /* renamed from: f, reason: collision with root package name */
    public ko f415035f;

    /* renamed from: g, reason: collision with root package name */
    public ko f415036g;

    /* renamed from: h, reason: collision with root package name */
    public String f415037h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ya0)) {
            return false;
        }
        ya0 ya0Var = (ya0) fVar;
        return oy0.f.a(this.f415033d, ya0Var.f415033d) && oy0.f.a(this.f415034e, ya0Var.f415034e) && oy0.f.a(this.f415035f, ya0Var.f415035f) && oy0.f.a(this.f415036g, ya0Var.f415036g) && oy0.f.a(this.f415037h, ya0Var.f415037h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f415033d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f415033d.writeFields(aVar);
            }
            g86 g86Var2 = this.f415034e;
            if (g86Var2 != null) {
                aVar.i(2, g86Var2.computeSize());
                this.f415034e.writeFields(aVar);
            }
            ko koVar = this.f415035f;
            if (koVar != null) {
                aVar.i(3, koVar.computeSize());
                this.f415035f.writeFields(aVar);
            }
            ko koVar2 = this.f415036g;
            if (koVar2 != null) {
                aVar.i(4, koVar2.computeSize());
                this.f415036g.writeFields(aVar);
            }
            String str = this.f415037h;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var3 = this.f415033d;
            int i17 = g86Var3 != null ? 0 + gl5.a.i(1, g86Var3.computeSize()) : 0;
            g86 g86Var4 = this.f415034e;
            if (g86Var4 != null) {
                i17 += gl5.a.i(2, g86Var4.computeSize());
            }
            ko koVar3 = this.f415035f;
            if (koVar3 != null) {
                i17 += gl5.a.i(3, koVar3.computeSize());
            }
            ko koVar4 = this.f415036g;
            if (koVar4 != null) {
                i17 += gl5.a.i(4, koVar4.computeSize());
            }
            String str2 = this.f415037h;
            return str2 != null ? i17 + gl5.a.j(5, str2) : i17;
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
        ya0 ya0Var = (ya0) objArr[1];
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
                ya0Var.f415033d = g86Var5;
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
                ya0Var.f415034e = g86Var6;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                ko koVar5 = new ko();
                if (bArr3 != null && bArr3.length > 0) {
                    koVar5.parseFrom(bArr3);
                }
                ya0Var.f415035f = koVar5;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            ya0Var.f415037h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            ko koVar6 = new ko();
            if (bArr4 != null && bArr4.length > 0) {
                koVar6.parseFrom(bArr4);
            }
            ya0Var.f415036g = koVar6;
        }
        return 0;
    }
}
