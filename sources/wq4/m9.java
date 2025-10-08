package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404767d;

    /* renamed from: e, reason: collision with root package name */
    public int f404768e;

    /* renamed from: f, reason: collision with root package name */
    public int f404769f;

    /* renamed from: g, reason: collision with root package name */
    public n9 f404770g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m9)) {
            return false;
        }
        m9 m9Var = (m9) fVar;
        return oy0.f.a(Integer.valueOf(this.f404767d), Integer.valueOf(m9Var.f404767d)) && oy0.f.a(Integer.valueOf(this.f404768e), Integer.valueOf(m9Var.f404768e)) && oy0.f.a(Integer.valueOf(this.f404769f), Integer.valueOf(m9Var.f404769f)) && oy0.f.a(this.f404770g, m9Var.f404770g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404767d);
            aVar.e(2, this.f404768e);
            aVar.e(3, this.f404769f);
            n9 n9Var = this.f404770g;
            if (n9Var != null) {
                aVar.i(4, n9Var.computeSize());
                this.f404770g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404767d) + 0 + gl5.a.e(2, this.f404768e) + gl5.a.e(3, this.f404769f);
            n9 n9Var2 = this.f404770g;
            return n9Var2 != null ? iE + gl5.a.i(4, n9Var2.computeSize()) : iE;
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
        m9 m9Var = (m9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m9Var.f404767d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m9Var.f404768e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            m9Var.f404769f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            n9 n9Var3 = new n9();
            if (bArr != null && bArr.length > 0) {
                n9Var3.parseFrom(bArr);
            }
            m9Var.f404770g = n9Var3;
        }
        return 0;
    }
}
