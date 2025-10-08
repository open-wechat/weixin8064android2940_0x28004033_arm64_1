package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class aa5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public dm f394567d;

    /* renamed from: e, reason: collision with root package name */
    public yq3 f394568e;

    /* renamed from: f, reason: collision with root package name */
    public int f394569f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aa5)) {
            return false;
        }
        aa5 aa5Var = (aa5) fVar;
        return oy0.f.a(this.f394567d, aa5Var.f394567d) && oy0.f.a(this.f394568e, aa5Var.f394568e) && oy0.f.a(Integer.valueOf(this.f394569f), Integer.valueOf(aa5Var.f394569f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            dm dmVar = this.f394567d;
            if (dmVar != null) {
                aVar.i(1, dmVar.computeSize());
                this.f394567d.writeFields(aVar);
            }
            yq3 yq3Var = this.f394568e;
            if (yq3Var != null) {
                aVar.i(2, yq3Var.computeSize());
                this.f394568e.writeFields(aVar);
            }
            aVar.e(3, this.f394569f);
            return 0;
        }
        if (i16 == 1) {
            dm dmVar2 = this.f394567d;
            int i17 = dmVar2 != null ? 0 + gl5.a.i(1, dmVar2.computeSize()) : 0;
            yq3 yq3Var2 = this.f394568e;
            if (yq3Var2 != null) {
                i17 += gl5.a.i(2, yq3Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f394569f);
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
        aa5 aa5Var = (aa5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                dm dmVar3 = new dm();
                if (bArr != null && bArr.length > 0) {
                    dmVar3.parseFrom(bArr);
                }
                aa5Var.f394567d = dmVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            aa5Var.f394569f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            yq3 yq3Var3 = new yq3();
            if (bArr2 != null && bArr2.length > 0) {
                yq3Var3.parseFrom(bArr2);
            }
            aa5Var.f394568e = yq3Var3;
        }
        return 0;
    }
}
