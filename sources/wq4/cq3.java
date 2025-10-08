package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cq3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396665d;

    /* renamed from: e, reason: collision with root package name */
    public kt3 f396666e;

    /* renamed from: f, reason: collision with root package name */
    public kt3 f396667f;

    /* renamed from: g, reason: collision with root package name */
    public int f396668g;

    /* renamed from: h, reason: collision with root package name */
    public int f396669h;

    /* renamed from: i, reason: collision with root package name */
    public String f396670i;

    /* renamed from: m, reason: collision with root package name */
    public int f396671m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cq3)) {
            return false;
        }
        cq3 cq3Var = (cq3) fVar;
        return oy0.f.a(this.f396665d, cq3Var.f396665d) && oy0.f.a(this.f396666e, cq3Var.f396666e) && oy0.f.a(this.f396667f, cq3Var.f396667f) && oy0.f.a(Integer.valueOf(this.f396668g), Integer.valueOf(cq3Var.f396668g)) && oy0.f.a(Integer.valueOf(this.f396669h), Integer.valueOf(cq3Var.f396669h)) && oy0.f.a(this.f396670i, cq3Var.f396670i) && oy0.f.a(Integer.valueOf(this.f396671m), Integer.valueOf(cq3Var.f396671m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396665d;
            if (str != null) {
                aVar.j(1, str);
            }
            kt3 kt3Var = this.f396666e;
            if (kt3Var != null) {
                aVar.i(2, kt3Var.computeSize());
                this.f396666e.writeFields(aVar);
            }
            kt3 kt3Var2 = this.f396667f;
            if (kt3Var2 != null) {
                aVar.i(3, kt3Var2.computeSize());
                this.f396667f.writeFields(aVar);
            }
            aVar.e(4, this.f396668g);
            aVar.e(5, this.f396669h);
            String str2 = this.f396670i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f396671m);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f396665d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            kt3 kt3Var3 = this.f396666e;
            if (kt3Var3 != null) {
                iJ += gl5.a.i(2, kt3Var3.computeSize());
            }
            kt3 kt3Var4 = this.f396667f;
            if (kt3Var4 != null) {
                iJ += gl5.a.i(3, kt3Var4.computeSize());
            }
            int iE = iJ + gl5.a.e(4, this.f396668g) + gl5.a.e(5, this.f396669h);
            String str4 = this.f396670i;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            return iE + gl5.a.e(7, this.f396671m);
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
        cq3 cq3Var = (cq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cq3Var.f396665d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kt3 kt3Var5 = new kt3();
                    if (bArr != null && bArr.length > 0) {
                        kt3Var5.parseFrom(bArr);
                    }
                    cq3Var.f396666e = kt3Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    kt3 kt3Var6 = new kt3();
                    if (bArr2 != null && bArr2.length > 0) {
                        kt3Var6.parseFrom(bArr2);
                    }
                    cq3Var.f396667f = kt3Var6;
                }
                return 0;
            case 4:
                cq3Var.f396668g = aVar3.g(iIntValue);
                return 0;
            case 5:
                cq3Var.f396669h = aVar3.g(iIntValue);
                return 0;
            case 6:
                cq3Var.f396670i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cq3Var.f396671m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
