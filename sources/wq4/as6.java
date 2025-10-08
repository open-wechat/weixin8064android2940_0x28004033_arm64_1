package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class as6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xq6 f395093d;

    /* renamed from: e, reason: collision with root package name */
    public String f395094e;

    /* renamed from: f, reason: collision with root package name */
    public String f395095f;

    /* renamed from: g, reason: collision with root package name */
    public String f395096g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof as6)) {
            return false;
        }
        as6 as6Var = (as6) fVar;
        return oy0.f.a(this.f395093d, as6Var.f395093d) && oy0.f.a(this.f395094e, as6Var.f395094e) && oy0.f.a(this.f395095f, as6Var.f395095f) && oy0.f.a(this.f395096g, as6Var.f395096g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xq6 xq6Var = this.f395093d;
            if (xq6Var != null) {
                aVar.i(1, xq6Var.computeSize());
                this.f395093d.writeFields(aVar);
            }
            String str = this.f395094e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395095f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f395096g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            xq6 xq6Var2 = this.f395093d;
            int i17 = xq6Var2 != null ? 0 + gl5.a.i(1, xq6Var2.computeSize()) : 0;
            String str4 = this.f395094e;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f395095f;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f395096g;
            return str6 != null ? i17 + gl5.a.j(4, str6) : i17;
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
        as6 as6Var = (as6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                as6Var.f395094e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                as6Var.f395095f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            as6Var.f395096g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            xq6 xq6Var3 = new xq6();
            if (bArr != null && bArr.length > 0) {
                xq6Var3.parseFrom(bArr);
            }
            as6Var.f395093d = xq6Var3;
        }
        return 0;
    }
}
