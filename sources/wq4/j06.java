package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class j06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public q96 f402014d;

    /* renamed from: e, reason: collision with root package name */
    public q96 f402015e;

    /* renamed from: g, reason: collision with root package name */
    public String f402017g;

    /* renamed from: h, reason: collision with root package name */
    public int f402018h;

    /* renamed from: i, reason: collision with root package name */
    public String f402019i;

    /* renamed from: m, reason: collision with root package name */
    public String f402020m;

    /* renamed from: n, reason: collision with root package name */
    public String f402021n;

    /* renamed from: f, reason: collision with root package name */
    public boolean f402016f = false;

    /* renamed from: o, reason: collision with root package name */
    public long f402022o = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j06)) {
            return false;
        }
        j06 j06Var = (j06) fVar;
        return oy0.f.a(this.f402014d, j06Var.f402014d) && oy0.f.a(this.f402015e, j06Var.f402015e) && oy0.f.a(Boolean.valueOf(this.f402016f), Boolean.valueOf(j06Var.f402016f)) && oy0.f.a(this.f402017g, j06Var.f402017g) && oy0.f.a(Integer.valueOf(this.f402018h), Integer.valueOf(j06Var.f402018h)) && oy0.f.a(this.f402019i, j06Var.f402019i) && oy0.f.a(this.f402020m, j06Var.f402020m) && oy0.f.a(this.f402021n, j06Var.f402021n) && oy0.f.a(Long.valueOf(this.f402022o), Long.valueOf(j06Var.f402022o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q96 q96Var = this.f402014d;
            if (q96Var != null) {
                aVar.i(1, q96Var.computeSize());
                this.f402014d.writeFields(aVar);
            }
            q96 q96Var2 = this.f402015e;
            if (q96Var2 != null) {
                aVar.i(2, q96Var2.computeSize());
                this.f402015e.writeFields(aVar);
            }
            aVar.a(3, this.f402016f);
            String str = this.f402017g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f402018h);
            String str2 = this.f402019i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f402020m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f402021n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.h(9, this.f402022o);
            return 0;
        }
        if (i16 == 1) {
            q96 q96Var3 = this.f402014d;
            int i17 = q96Var3 != null ? 0 + gl5.a.i(1, q96Var3.computeSize()) : 0;
            q96 q96Var4 = this.f402015e;
            if (q96Var4 != null) {
                i17 += gl5.a.i(2, q96Var4.computeSize());
            }
            int iA = i17 + gl5.a.a(3, this.f402016f);
            String str5 = this.f402017g;
            if (str5 != null) {
                iA += gl5.a.j(4, str5);
            }
            int iE = iA + gl5.a.e(5, this.f402018h);
            String str6 = this.f402019i;
            if (str6 != null) {
                iE += gl5.a.j(6, str6);
            }
            String str7 = this.f402020m;
            if (str7 != null) {
                iE += gl5.a.j(7, str7);
            }
            String str8 = this.f402021n;
            if (str8 != null) {
                iE += gl5.a.j(8, str8);
            }
            return iE + gl5.a.h(9, this.f402022o);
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
        j06 j06Var = (j06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    q96 q96Var5 = new q96();
                    if (bArr != null && bArr.length > 0) {
                        q96Var5.parseFrom(bArr);
                    }
                    j06Var.f402014d = q96Var5;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    q96 q96Var6 = new q96();
                    if (bArr2 != null && bArr2.length > 0) {
                        q96Var6.parseFrom(bArr2);
                    }
                    j06Var.f402015e = q96Var6;
                }
                return 0;
            case 3:
                j06Var.f402016f = aVar3.c(iIntValue);
                return 0;
            case 4:
                j06Var.f402017g = aVar3.k(iIntValue);
                return 0;
            case 5:
                j06Var.f402018h = aVar3.g(iIntValue);
                return 0;
            case 6:
                j06Var.f402019i = aVar3.k(iIntValue);
                return 0;
            case 7:
                j06Var.f402020m = aVar3.k(iIntValue);
                return 0;
            case 8:
                j06Var.f402021n = aVar3.k(iIntValue);
                return 0;
            case 9:
                j06Var.f402022o = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
