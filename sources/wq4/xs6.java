package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xs6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414620d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f414621e;

    /* renamed from: f, reason: collision with root package name */
    public String f414622f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f414623g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xs6)) {
            return false;
        }
        xs6 xs6Var = (xs6) fVar;
        return oy0.f.a(this.f414620d, xs6Var.f414620d) && oy0.f.a(this.f414621e, xs6Var.f414621e) && oy0.f.a(this.f414622f, xs6Var.f414622f) && oy0.f.a(this.f414623g, xs6Var.f414623g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414620d;
            if (str != null) {
                aVar.j(1, str);
            }
            nh5 nh5Var = this.f414621e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f414621e.writeFields(aVar);
            }
            String str2 = this.f414622f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            nh5 nh5Var2 = this.f414623g;
            if (nh5Var2 != null) {
                aVar.i(4, nh5Var2.computeSize());
                this.f414623g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f414620d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            nh5 nh5Var3 = this.f414621e;
            if (nh5Var3 != null) {
                iJ += gl5.a.i(2, nh5Var3.computeSize());
            }
            String str4 = this.f414622f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            nh5 nh5Var4 = this.f414623g;
            return nh5Var4 != null ? iJ + gl5.a.i(4, nh5Var4.computeSize()) : iJ;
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
        xs6 xs6Var = (xs6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xs6Var.f414620d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                nh5 nh5Var5 = new nh5();
                if (bArr != null && bArr.length > 0) {
                    nh5Var5.b(bArr);
                }
                xs6Var.f414621e = nh5Var5;
            }
            return 0;
        }
        if (iIntValue == 3) {
            xs6Var.f414622f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            nh5 nh5Var6 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var6.b(bArr2);
            }
            xs6Var.f414623g = nh5Var6;
        }
        return 0;
    }
}
