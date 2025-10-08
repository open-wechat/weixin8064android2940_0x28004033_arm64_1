package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class ws6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413700d;

    /* renamed from: e, reason: collision with root package name */
    public String f413701e;

    /* renamed from: f, reason: collision with root package name */
    public String f413702f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f413703g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ws6)) {
            return false;
        }
        ws6 ws6Var = (ws6) fVar;
        return oy0.f.a(this.f413700d, ws6Var.f413700d) && oy0.f.a(this.f413701e, ws6Var.f413701e) && oy0.f.a(this.f413702f, ws6Var.f413702f) && oy0.f.a(this.f413703g, ws6Var.f413703g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413700d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413701e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f413702f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            nh5 nh5Var = this.f413703g;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f413703g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f413700d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f413701e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f413702f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            nh5 nh5Var2 = this.f413703g;
            return nh5Var2 != null ? iJ + gl5.a.i(4, nh5Var2.computeSize()) : iJ;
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
        ws6 ws6Var = (ws6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ws6Var.f413700d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ws6Var.f413701e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ws6Var.f413702f = aVar3.k(iIntValue);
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
            ws6Var.f413703g = nh5Var3;
        }
        return 0;
    }
}
