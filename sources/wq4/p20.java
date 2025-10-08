package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406993d;

    /* renamed from: e, reason: collision with root package name */
    public um0 f406994e;

    /* renamed from: f, reason: collision with root package name */
    public FinderObject f406995f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p20)) {
            return false;
        }
        p20 p20Var = (p20) fVar;
        return oy0.f.a(Integer.valueOf(this.f406993d), Integer.valueOf(p20Var.f406993d)) && oy0.f.a(this.f406994e, p20Var.f406994e) && oy0.f.a(this.f406995f, p20Var.f406995f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406993d);
            um0 um0Var = this.f406994e;
            if (um0Var != null) {
                aVar.i(2, um0Var.computeSize());
                this.f406994e.writeFields(aVar);
            }
            FinderObject finderObject = this.f406995f;
            if (finderObject != null) {
                aVar.i(3, finderObject.computeSize());
                this.f406995f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406993d) + 0;
            um0 um0Var2 = this.f406994e;
            if (um0Var2 != null) {
                iE += gl5.a.i(2, um0Var2.computeSize());
            }
            FinderObject finderObject2 = this.f406995f;
            return finderObject2 != null ? iE + gl5.a.i(3, finderObject2.computeSize()) : iE;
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
        p20 p20Var = (p20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p20Var.f406993d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                um0 um0Var3 = new um0();
                if (bArr != null && bArr.length > 0) {
                    um0Var3.parseFrom(bArr);
                }
                p20Var.f406994e = um0Var3;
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
            FinderObject finderObject3 = new FinderObject();
            if (bArr2 != null && bArr2.length > 0) {
                finderObject3.parseFrom(bArr2);
            }
            p20Var.f406995f = finderObject3;
        }
        return 0;
    }
}
