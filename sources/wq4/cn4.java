package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class cn4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public q96 f396588d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f396589e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f396590f = false;

    /* renamed from: g, reason: collision with root package name */
    public String f396591g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cn4)) {
            return false;
        }
        cn4 cn4Var = (cn4) fVar;
        return oy0.f.a(this.f396588d, cn4Var.f396588d) && oy0.f.a(Boolean.valueOf(this.f396589e), Boolean.valueOf(cn4Var.f396589e)) && oy0.f.a(Boolean.valueOf(this.f396590f), Boolean.valueOf(cn4Var.f396590f)) && oy0.f.a(this.f396591g, cn4Var.f396591g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q96 q96Var = this.f396588d;
            if (q96Var != null) {
                aVar.i(1, q96Var.computeSize());
                this.f396588d.writeFields(aVar);
            }
            aVar.a(2, this.f396589e);
            aVar.a(3, this.f396590f);
            String str = this.f396591g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            q96 q96Var2 = this.f396588d;
            int i17 = (q96Var2 != null ? 0 + gl5.a.i(1, q96Var2.computeSize()) : 0) + gl5.a.a(2, this.f396589e) + gl5.a.a(3, this.f396590f);
            String str2 = this.f396591g;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        cn4 cn4Var = (cn4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                cn4Var.f396589e = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                cn4Var.f396590f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            cn4Var.f396591g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            q96 q96Var3 = new q96();
            if (bArr != null && bArr.length > 0) {
                q96Var3.parseFrom(bArr);
            }
            cn4Var.f396588d = q96Var3;
        }
        return 0;
    }
}
