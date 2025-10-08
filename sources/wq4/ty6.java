package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ty6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411157d;

    /* renamed from: e, reason: collision with root package name */
    public String f411158e;

    /* renamed from: f, reason: collision with root package name */
    public ly6 f411159f;

    /* renamed from: g, reason: collision with root package name */
    public sy6 f411160g;

    /* renamed from: h, reason: collision with root package name */
    public String f411161h;

    /* renamed from: i, reason: collision with root package name */
    public String f411162i;

    /* renamed from: m, reason: collision with root package name */
    public int f411163m;

    /* renamed from: n, reason: collision with root package name */
    public int f411164n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ty6)) {
            return false;
        }
        ty6 ty6Var = (ty6) fVar;
        return oy0.f.a(this.f411157d, ty6Var.f411157d) && oy0.f.a(this.f411158e, ty6Var.f411158e) && oy0.f.a(this.f411159f, ty6Var.f411159f) && oy0.f.a(this.f411160g, ty6Var.f411160g) && oy0.f.a(this.f411161h, ty6Var.f411161h) && oy0.f.a(this.f411162i, ty6Var.f411162i) && oy0.f.a(Integer.valueOf(this.f411163m), Integer.valueOf(ty6Var.f411163m)) && oy0.f.a(Integer.valueOf(this.f411164n), Integer.valueOf(ty6Var.f411164n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411157d;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f411158e;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            ly6 ly6Var = this.f411159f;
            if (ly6Var != null) {
                aVar.i(9, ly6Var.computeSize());
                this.f411159f.writeFields(aVar);
            }
            sy6 sy6Var = this.f411160g;
            if (sy6Var != null) {
                aVar.i(10, sy6Var.computeSize());
                this.f411160g.writeFields(aVar);
            }
            String str3 = this.f411161h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f411162i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f411163m);
            aVar.e(8, this.f411164n);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f411157d;
            int iJ = str5 != null ? 0 + gl5.a.j(4, str5) : 0;
            String str6 = this.f411158e;
            if (str6 != null) {
                iJ += gl5.a.j(12, str6);
            }
            ly6 ly6Var2 = this.f411159f;
            if (ly6Var2 != null) {
                iJ += gl5.a.i(9, ly6Var2.computeSize());
            }
            sy6 sy6Var2 = this.f411160g;
            if (sy6Var2 != null) {
                iJ += gl5.a.i(10, sy6Var2.computeSize());
            }
            String str7 = this.f411161h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            String str8 = this.f411162i;
            if (str8 != null) {
                iJ += gl5.a.j(6, str8);
            }
            return iJ + gl5.a.e(7, this.f411163m) + gl5.a.e(8, this.f411164n);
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
        ty6 ty6Var = (ty6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 4:
                ty6Var.f411157d = aVar3.k(iIntValue);
                return 0;
            case 5:
                ty6Var.f411161h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ty6Var.f411162i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ty6Var.f411163m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ty6Var.f411164n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ly6 ly6Var3 = new ly6();
                    if (bArr != null && bArr.length > 0) {
                        ly6Var3.parseFrom(bArr);
                    }
                    ty6Var.f411159f = ly6Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    sy6 sy6Var3 = new sy6();
                    if (bArr2 != null && bArr2.length > 0) {
                        sy6Var3.parseFrom(bArr2);
                    }
                    ty6Var.f411160g = sy6Var3;
                }
                return 0;
            case 11:
            default:
                return -1;
            case 12:
                ty6Var.f411158e = aVar3.k(iIntValue);
                return 0;
        }
    }
}
