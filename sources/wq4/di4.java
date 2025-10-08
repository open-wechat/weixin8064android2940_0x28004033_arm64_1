package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class di4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bp3 f397370d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f397371e;

    /* renamed from: f, reason: collision with root package name */
    public int f397372f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof di4)) {
            return false;
        }
        di4 di4Var = (di4) fVar;
        return oy0.f.a(this.f397370d, di4Var.f397370d) && oy0.f.a(this.f397371e, di4Var.f397371e) && oy0.f.a(Integer.valueOf(this.f397372f), Integer.valueOf(di4Var.f397372f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bp3 bp3Var = this.f397370d;
            if (bp3Var != null) {
                aVar.i(1, bp3Var.computeSize());
                this.f397370d.writeFields(aVar);
            }
            g86 g86Var = this.f397371e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f397371e.writeFields(aVar);
            }
            aVar.e(3, this.f397372f);
            return 0;
        }
        if (i16 == 1) {
            bp3 bp3Var2 = this.f397370d;
            int i17 = bp3Var2 != null ? 0 + gl5.a.i(1, bp3Var2.computeSize()) : 0;
            g86 g86Var2 = this.f397371e;
            if (g86Var2 != null) {
                i17 += gl5.a.i(2, g86Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f397372f);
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
        di4 di4Var = (di4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                bp3 bp3Var3 = new bp3();
                if (bArr != null && bArr.length > 0) {
                    bp3Var3.parseFrom(bArr);
                }
                di4Var.f397370d = bp3Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            di4Var.f397372f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            g86 g86Var3 = new g86();
            if (bArr2 != null && bArr2.length > 0) {
                g86Var3.parseFrom(bArr2);
            }
            di4Var.f397371e = g86Var3;
        }
        return 0;
    }
}
