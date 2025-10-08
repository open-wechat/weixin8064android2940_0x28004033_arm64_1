package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413493d;

    /* renamed from: e, reason: collision with root package name */
    public String f413494e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f413495f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f413496g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wj6)) {
            return false;
        }
        wj6 wj6Var = (wj6) fVar;
        return oy0.f.a(Integer.valueOf(this.f413493d), Integer.valueOf(wj6Var.f413493d)) && oy0.f.a(this.f413494e, wj6Var.f413494e) && oy0.f.a(this.f413495f, wj6Var.f413495f) && oy0.f.a(this.f413496g, wj6Var.f413496g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413493d);
            String str = this.f413494e;
            if (str != null) {
                aVar.j(2, str);
            }
            nh5 nh5Var = this.f413495f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f413495f.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f413496g;
            if (nh5Var2 != null) {
                aVar.i(4, nh5Var2.computeSize());
                this.f413496g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413493d) + 0;
            String str2 = this.f413494e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            nh5 nh5Var3 = this.f413495f;
            if (nh5Var3 != null) {
                iE += gl5.a.i(3, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f413496g;
            return nh5Var4 != null ? iE + gl5.a.i(4, nh5Var4.computeSize()) : iE;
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
        wj6 wj6Var = (wj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wj6Var.f413493d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wj6Var.f413494e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                nh5 nh5Var5 = new nh5();
                if (bArr != null && bArr.length > 0) {
                    nh5Var5.b(bArr);
                }
                wj6Var.f413495f = nh5Var5;
            }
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
            wj6Var.f413496g = nh5Var6;
        }
        return 0;
    }
}
