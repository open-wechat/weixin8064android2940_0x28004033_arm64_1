package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ip6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401801d;

    /* renamed from: e, reason: collision with root package name */
    public int f401802e;

    /* renamed from: f, reason: collision with root package name */
    public int f401803f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f401804g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ip6)) {
            return false;
        }
        ip6 ip6Var = (ip6) fVar;
        return oy0.f.a(Integer.valueOf(this.f401801d), Integer.valueOf(ip6Var.f401801d)) && oy0.f.a(Integer.valueOf(this.f401802e), Integer.valueOf(ip6Var.f401802e)) && oy0.f.a(Integer.valueOf(this.f401803f), Integer.valueOf(ip6Var.f401803f)) && oy0.f.a(this.f401804g, ip6Var.f401804g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401801d);
            aVar.e(2, this.f401802e);
            aVar.e(3, this.f401803f);
            nh5 nh5Var = this.f401804g;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f401804g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401801d) + 0 + gl5.a.e(2, this.f401802e) + gl5.a.e(3, this.f401803f);
            nh5 nh5Var2 = this.f401804g;
            return nh5Var2 != null ? iE + gl5.a.i(4, nh5Var2.computeSize()) : iE;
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
        ip6 ip6Var = (ip6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ip6Var.f401801d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ip6Var.f401802e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ip6Var.f401803f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            ip6Var.f401804g = nh5Var3;
        }
        return 0;
    }
}
