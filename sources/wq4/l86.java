package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403849d;

    /* renamed from: e, reason: collision with root package name */
    public String f403850e;

    /* renamed from: f, reason: collision with root package name */
    public d96 f403851f;

    /* renamed from: g, reason: collision with root package name */
    public ex3 f403852g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l86)) {
            return false;
        }
        l86 l86Var = (l86) fVar;
        return oy0.f.a(Integer.valueOf(this.f403849d), Integer.valueOf(l86Var.f403849d)) && oy0.f.a(this.f403850e, l86Var.f403850e) && oy0.f.a(this.f403851f, l86Var.f403851f) && oy0.f.a(this.f403852g, l86Var.f403852g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403849d);
            String str = this.f403850e;
            if (str != null) {
                aVar.j(2, str);
            }
            d96 d96Var = this.f403851f;
            if (d96Var != null) {
                aVar.i(3, d96Var.computeSize());
                this.f403851f.writeFields(aVar);
            }
            ex3 ex3Var = this.f403852g;
            if (ex3Var != null) {
                aVar.i(4, ex3Var.computeSize());
                this.f403852g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403849d) + 0;
            String str2 = this.f403850e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            d96 d96Var2 = this.f403851f;
            if (d96Var2 != null) {
                iE += gl5.a.i(3, d96Var2.computeSize());
            }
            ex3 ex3Var2 = this.f403852g;
            return ex3Var2 != null ? iE + gl5.a.i(4, ex3Var2.computeSize()) : iE;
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
        l86 l86Var = (l86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l86Var.f403849d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l86Var.f403850e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                d96 d96Var3 = new d96();
                if (bArr != null && bArr.length > 0) {
                    d96Var3.parseFrom(bArr);
                }
                l86Var.f403851f = d96Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ex3 ex3Var3 = new ex3();
            if (bArr2 != null && bArr2.length > 0) {
                ex3Var3.parseFrom(bArr2);
            }
            l86Var.f403852g = ex3Var3;
        }
        return 0;
    }
}
