package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class xv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public q96 f414660d;

    /* renamed from: e */
    public String f414661e = "";

    /* renamed from: f */
    public long f414662f = 0;

    /* renamed from: g */
    public int f414663g = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xv2)) {
            return false;
        }
        xv2 xv2Var = (xv2) fVar;
        return oy0.f.a(this.f414660d, xv2Var.f414660d) && oy0.f.a(this.f414661e, xv2Var.f414661e) && oy0.f.a(Long.valueOf(this.f414662f), Long.valueOf(xv2Var.f414662f)) && oy0.f.a(Integer.valueOf(this.f414663g), Integer.valueOf(xv2Var.f414663g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q96 q96Var = this.f414660d;
            if (q96Var != null) {
                aVar.i(1, q96Var.computeSize());
                this.f414660d.writeFields(aVar);
            }
            String str = this.f414661e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f414662f);
            aVar.e(4, this.f414663g);
            return 0;
        }
        if (i16 == 1) {
            q96 q96Var2 = this.f414660d;
            int i17 = q96Var2 != null ? 0 + gl5.a.i(1, q96Var2.computeSize()) : 0;
            String str2 = this.f414661e;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.h(3, this.f414662f) + gl5.a.e(4, this.f414663g);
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
        xv2 xv2Var = (xv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                xv2Var.f414661e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                xv2Var.f414662f = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            xv2Var.f414663g = aVar3.g(iIntValue);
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
            xv2Var.f414660d = q96Var3;
        }
        return 0;
    }
}
