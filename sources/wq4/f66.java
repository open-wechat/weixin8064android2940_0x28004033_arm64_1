package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398835d;

    /* renamed from: e, reason: collision with root package name */
    public u27 f398836e;

    /* renamed from: f, reason: collision with root package name */
    public String f398837f;

    /* renamed from: g, reason: collision with root package name */
    public int f398838g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f66)) {
            return false;
        }
        f66 f66Var = (f66) fVar;
        return oy0.f.a(this.f398835d, f66Var.f398835d) && oy0.f.a(this.f398836e, f66Var.f398836e) && oy0.f.a(this.f398837f, f66Var.f398837f) && oy0.f.a(Integer.valueOf(this.f398838g), Integer.valueOf(f66Var.f398838g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398835d;
            if (str != null) {
                aVar.j(1, str);
            }
            u27 u27Var = this.f398836e;
            if (u27Var != null) {
                aVar.i(2, u27Var.computeSize());
                this.f398836e.writeFields(aVar);
            }
            String str2 = this.f398837f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f398838g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f398835d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            u27 u27Var2 = this.f398836e;
            if (u27Var2 != null) {
                iJ += gl5.a.i(2, u27Var2.computeSize());
            }
            String str4 = this.f398837f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f398838g);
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
        f66 f66Var = (f66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f66Var.f398835d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                f66Var.f398837f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            f66Var.f398838g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            u27 u27Var3 = new u27();
            if (bArr != null && bArr.length > 0) {
                u27Var3.parseFrom(bArr);
            }
            f66Var.f398836e = u27Var3;
        }
        return 0;
    }
}
