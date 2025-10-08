package e64;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class m2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public q f219233d;

    /* renamed from: e, reason: collision with root package name */
    public String f219234e;

    /* renamed from: f, reason: collision with root package name */
    public String f219235f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) fVar;
        return oy0.f.a(this.f219233d, m2Var.f219233d) && oy0.f.a(this.f219234e, m2Var.f219234e) && oy0.f.a(this.f219235f, m2Var.f219235f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q qVar = this.f219233d;
            if (qVar != null) {
                aVar.i(1, qVar.computeSize());
                this.f219233d.writeFields(aVar);
            }
            String str = this.f219234e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f219235f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            q qVar2 = this.f219233d;
            int i17 = qVar2 != null ? 0 + gl5.a.i(1, qVar2.computeSize()) : 0;
            String str3 = this.f219234e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f219235f;
            return str4 != null ? i17 + gl5.a.j(3, str4) : i17;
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
        m2 m2Var = (m2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                m2Var.f219234e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            m2Var.f219235f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            q qVar3 = new q();
            if (bArr != null && bArr.length > 0) {
                qVar3.parseFrom(bArr);
            }
            m2Var.f219233d = qVar3;
        }
        return 0;
    }
}
