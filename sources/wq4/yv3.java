package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class yv3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415562d = 0;

    /* renamed from: e, reason: collision with root package name */
    public qi4 f415563e;

    /* renamed from: f, reason: collision with root package name */
    public aw3 f415564f;

    /* renamed from: g, reason: collision with root package name */
    public int f415565g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yv3)) {
            return false;
        }
        yv3 yv3Var = (yv3) fVar;
        return oy0.f.a(Integer.valueOf(this.f415562d), Integer.valueOf(yv3Var.f415562d)) && oy0.f.a(this.f415563e, yv3Var.f415563e) && oy0.f.a(this.f415564f, yv3Var.f415564f) && oy0.f.a(Integer.valueOf(this.f415565g), Integer.valueOf(yv3Var.f415565g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415562d);
            qi4 qi4Var = this.f415563e;
            if (qi4Var != null) {
                aVar.i(2, qi4Var.computeSize());
                this.f415563e.writeFields(aVar);
            }
            aw3 aw3Var = this.f415564f;
            if (aw3Var != null) {
                aVar.i(3, aw3Var.computeSize());
                this.f415564f.writeFields(aVar);
            }
            aVar.e(4, this.f415565g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415562d) + 0;
            qi4 qi4Var2 = this.f415563e;
            if (qi4Var2 != null) {
                iE += gl5.a.i(2, qi4Var2.computeSize());
            }
            aw3 aw3Var2 = this.f415564f;
            if (aw3Var2 != null) {
                iE += gl5.a.i(3, aw3Var2.computeSize());
            }
            return iE + gl5.a.e(4, this.f415565g);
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
        yv3 yv3Var = (yv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yv3Var.f415562d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                qi4 qi4Var3 = new qi4();
                if (bArr != null && bArr.length > 0) {
                    qi4Var3.parseFrom(bArr);
                }
                yv3Var.f415563e = qi4Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            yv3Var.f415565g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            aw3 aw3Var3 = new aw3();
            if (bArr2 != null && bArr2.length > 0) {
                aw3Var3.parseFrom(bArr2);
            }
            yv3Var.f415564f = aw3Var3;
        }
        return 0;
    }
}
