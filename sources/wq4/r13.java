package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r13 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f408641d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public r1 f408642e;

    /* renamed from: f, reason: collision with root package name */
    public String f408643f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r13)) {
            return false;
        }
        r13 r13Var = (r13) fVar;
        return oy0.f.a(this.f408641d, r13Var.f408641d) && oy0.f.a(this.f408642e, r13Var.f408642e) && oy0.f.a(this.f408643f, r13Var.f408643f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, this.f408641d);
            r1 r1Var = this.f408642e;
            if (r1Var != null) {
                aVar.i(2, r1Var.computeSize());
                this.f408642e.writeFields(aVar);
            }
            String str = this.f408643f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, this.f408641d) + 0;
            r1 r1Var2 = this.f408642e;
            if (r1Var2 != null) {
                iG += gl5.a.i(2, r1Var2.computeSize());
            }
            String str2 = this.f408643f;
            return str2 != null ? iG + gl5.a.j(3, str2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408641d.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        r13 r13Var = (r13) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r13Var.f408641d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            r13Var.f408643f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            r1 r1Var3 = new r1();
            if (bArr2 != null && bArr2.length > 0) {
                r1Var3.parseFrom(bArr2);
            }
            r13Var.f408642e = r1Var3;
        }
        return 0;
    }
}
