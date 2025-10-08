package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o73 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f406353d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public m73 f406354e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o73)) {
            return false;
        }
        o73 o73Var = (o73) fVar;
        return oy0.f.a(this.f406353d, o73Var.f406353d) && oy0.f.a(this.f406354e, o73Var.f406354e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f406353d);
            m73 m73Var = this.f406354e;
            if (m73Var != null) {
                aVar.i(2, m73Var.computeSize());
                this.f406354e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f406353d) + 0;
            m73 m73Var2 = this.f406354e;
            return m73Var2 != null ? iG + gl5.a.i(2, m73Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f406353d.clear();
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
        o73 o73Var = (o73) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                n73 n73Var = new n73();
                if (bArr2 != null && bArr2.length > 0) {
                    n73Var.parseFrom(bArr2);
                }
                o73Var.f406353d.add(n73Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            m73 m73Var3 = new m73();
            if (bArr3 != null && bArr3.length > 0) {
                m73Var3.parseFrom(bArr3);
            }
            o73Var.f406354e = m73Var3;
        }
        return 0;
    }
}
