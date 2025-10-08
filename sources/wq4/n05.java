package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n05 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f405300d;

    /* renamed from: e, reason: collision with root package name */
    public zt5 f405301e;

    /* renamed from: f, reason: collision with root package name */
    public zt5 f405302f;

    /* renamed from: g, reason: collision with root package name */
    public String f405303g;

    /* renamed from: h, reason: collision with root package name */
    public String f405304h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n05)) {
            return false;
        }
        n05 n05Var = (n05) fVar;
        return oy0.f.a(Boolean.valueOf(this.f405300d), Boolean.valueOf(n05Var.f405300d)) && oy0.f.a(this.f405301e, n05Var.f405301e) && oy0.f.a(this.f405302f, n05Var.f405302f) && oy0.f.a(this.f405303g, n05Var.f405303g) && oy0.f.a(this.f405304h, n05Var.f405304h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f405300d);
            zt5 zt5Var = this.f405301e;
            if (zt5Var != null) {
                aVar.i(2, zt5Var.computeSize());
                this.f405301e.writeFields(aVar);
            }
            zt5 zt5Var2 = this.f405302f;
            if (zt5Var2 != null) {
                aVar.i(3, zt5Var2.computeSize());
                this.f405302f.writeFields(aVar);
            }
            String str = this.f405303g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f405304h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f405300d) + 0;
            zt5 zt5Var3 = this.f405301e;
            if (zt5Var3 != null) {
                iA += gl5.a.i(2, zt5Var3.computeSize());
            }
            zt5 zt5Var4 = this.f405302f;
            if (zt5Var4 != null) {
                iA += gl5.a.i(3, zt5Var4.computeSize());
            }
            String str3 = this.f405303g;
            if (str3 != null) {
                iA += gl5.a.j(4, str3);
            }
            String str4 = this.f405304h;
            return str4 != null ? iA + gl5.a.j(5, str4) : iA;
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
        n05 n05Var = (n05) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            n05Var.f405300d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                zt5 zt5Var5 = new zt5();
                if (bArr != null && bArr.length > 0) {
                    zt5Var5.parseFrom(bArr);
                }
                n05Var.f405301e = zt5Var5;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                n05Var.f405303g = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            n05Var.f405304h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            zt5 zt5Var6 = new zt5();
            if (bArr2 != null && bArr2.length > 0) {
                zt5Var6.parseFrom(bArr2);
            }
            n05Var.f405302f = zt5Var6;
        }
        return 0;
    }
}
