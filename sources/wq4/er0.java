package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class er0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public d64 f398432d;

    /* renamed from: e, reason: collision with root package name */
    public int f398433e;

    /* renamed from: f, reason: collision with root package name */
    public FinderObject f398434f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof er0)) {
            return false;
        }
        er0 er0Var = (er0) fVar;
        return oy0.f.a(this.f398432d, er0Var.f398432d) && oy0.f.a(Integer.valueOf(this.f398433e), Integer.valueOf(er0Var.f398433e)) && oy0.f.a(this.f398434f, er0Var.f398434f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            d64 d64Var = this.f398432d;
            if (d64Var != null) {
                aVar.i(1, d64Var.computeSize());
                this.f398432d.writeFields(aVar);
            }
            aVar.e(2, this.f398433e);
            FinderObject finderObject = this.f398434f;
            if (finderObject != null) {
                aVar.i(3, finderObject.computeSize());
                this.f398434f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            d64 d64Var2 = this.f398432d;
            int i17 = (d64Var2 != null ? 0 + gl5.a.i(1, d64Var2.computeSize()) : 0) + gl5.a.e(2, this.f398433e);
            FinderObject finderObject2 = this.f398434f;
            return finderObject2 != null ? i17 + gl5.a.i(3, finderObject2.computeSize()) : i17;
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
        er0 er0Var = (er0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                d64 d64Var3 = new d64();
                if (bArr != null && bArr.length > 0) {
                    d64Var3.parseFrom(bArr);
                }
                er0Var.f398432d = d64Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            er0Var.f398433e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            FinderObject finderObject3 = new FinderObject();
            if (bArr2 != null && bArr2.length > 0) {
                finderObject3.parseFrom(bArr2);
            }
            er0Var.f398434f = finderObject3;
        }
        return 0;
    }
}
