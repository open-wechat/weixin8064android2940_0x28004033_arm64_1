package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class r85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408875d;

    /* renamed from: e, reason: collision with root package name */
    public gs4 f408876e;

    /* renamed from: f, reason: collision with root package name */
    public w7 f408877f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r85)) {
            return false;
        }
        r85 r85Var = (r85) fVar;
        return oy0.f.a(Integer.valueOf(this.f408875d), Integer.valueOf(r85Var.f408875d)) && oy0.f.a(this.f408876e, r85Var.f408876e) && oy0.f.a(this.f408877f, r85Var.f408877f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408875d);
            gs4 gs4Var = this.f408876e;
            if (gs4Var != null) {
                aVar.i(2, gs4Var.computeSize());
                this.f408876e.writeFields(aVar);
            }
            w7 w7Var = this.f408877f;
            if (w7Var != null) {
                aVar.i(3, w7Var.computeSize());
                this.f408877f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408875d) + 0;
            gs4 gs4Var2 = this.f408876e;
            if (gs4Var2 != null) {
                iE += gl5.a.i(2, gs4Var2.computeSize());
            }
            w7 w7Var2 = this.f408877f;
            return w7Var2 != null ? iE + gl5.a.i(3, w7Var2.computeSize()) : iE;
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
        r85 r85Var = (r85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r85Var.f408875d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                gs4 gs4Var3 = new gs4();
                if (bArr != null && bArr.length > 0) {
                    gs4Var3.parseFrom(bArr);
                }
                r85Var.f408876e = gs4Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            w7 w7Var3 = new w7();
            if (bArr2 != null && bArr2.length > 0) {
                w7Var3.parseFrom(bArr2);
            }
            r85Var.f408877f = w7Var3;
        }
        return 0;
    }
}
