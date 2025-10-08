package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class r4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public p4 f243890d;

    /* renamed from: f */
    public String f243892f;

    /* renamed from: g */
    public String f243893g;

    /* renamed from: h */
    public String f243894h;

    /* renamed from: i */
    public String f243895i;

    /* renamed from: m */
    public boolean f243896m;

    /* renamed from: n */
    public x5 f243897n;

    /* renamed from: e */
    public final LinkedList f243891e = new LinkedList();

    /* renamed from: o */
    public final boolean[] f243898o = new boolean[9];

    static {
        new r4();
    }

    public p4 b() {
        return this.f243898o[1] ? this.f243890d : new p4();
    }

    public x5 c() {
        return this.f243898o[8] ? this.f243897n : new x5();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) fVar;
        return oy0.f.a(this.f243890d, r4Var.f243890d) && oy0.f.a(this.f243891e, r4Var.f243891e) && oy0.f.a(this.f243892f, r4Var.f243892f) && oy0.f.a(this.f243893g, r4Var.f243893g) && oy0.f.a(this.f243894h, r4Var.f243894h) && oy0.f.a(this.f243895i, r4Var.f243895i) && oy0.f.a(Boolean.valueOf(this.f243896m), Boolean.valueOf(r4Var.f243896m)) && oy0.f.a(this.f243897n, r4Var.f243897n);
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d */
    public r4 parseFrom(byte[] bArr) {
        return (r4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243891e;
        int i17 = 0;
        boolean[] zArr = this.f243898o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            p4 p4Var = this.f243890d;
            if (p4Var != null && zArr[1]) {
                aVar.i(1, p4Var.computeSize());
                this.f243890d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f243892f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f243893g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f243894h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f243895i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            if (zArr[7]) {
                aVar.a(7, this.f243896m);
            }
            x5 x5Var = this.f243897n;
            if (x5Var != null && zArr[8]) {
                aVar.i(8, x5Var.computeSize());
                this.f243897n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            p4 p4Var2 = this.f243890d;
            if (p4Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, p4Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            String str5 = this.f243892f;
            if (str5 != null && zArr[3]) {
                iG += gl5.a.j(3, str5);
            }
            String str6 = this.f243893g;
            if (str6 != null && zArr[4]) {
                iG += gl5.a.j(4, str6);
            }
            String str7 = this.f243894h;
            if (str7 != null && zArr[5]) {
                iG += gl5.a.j(5, str7);
            }
            String str8 = this.f243895i;
            if (str8 != null && zArr[6]) {
                iG += gl5.a.j(6, str8);
            }
            if (zArr[7]) {
                iG += gl5.a.a(7, this.f243896m);
            }
            x5 x5Var2 = this.f243897n;
            return (x5Var2 == null || !zArr[8]) ? iG : iG + gl5.a.i(8, x5Var2.computeSize());
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    p4 p4Var3 = new p4();
                    if (bArr != null && bArr.length > 0) {
                        p4Var3.parseFrom(bArr);
                    }
                    this.f243890d = p4Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    q4 q4Var = new q4();
                    if (bArr2 != null && bArr2.length > 0) {
                        q4Var.parseFrom(bArr2);
                    }
                    linkedList.add(q4Var);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f243892f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243893g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243894h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243895i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243896m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    x5 x5Var3 = new x5();
                    if (bArr3 != null && bArr3.length > 0) {
                        x5Var3.parseFrom(bArr3);
                    }
                    this.f243897n = x5Var3;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
