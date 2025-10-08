package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f241195d;

    /* renamed from: f */
    public int f241197f;

    /* renamed from: g */
    public String f241198g;

    /* renamed from: h */
    public p30 f241199h;

    /* renamed from: i */
    public k30 f241200i;

    /* renamed from: m */
    public p30 f241201m;

    /* renamed from: e */
    public final LinkedList f241196e = new LinkedList();

    /* renamed from: n */
    public final boolean[] f241202n = new boolean[8];

    static {
        new j30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public j30 parseFrom(byte[] bArr) {
        return (j30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j30)) {
            return false;
        }
        j30 j30Var = (j30) fVar;
        return oy0.f.a(this.f241195d, j30Var.f241195d) && oy0.f.a(this.f241196e, j30Var.f241196e) && oy0.f.a(Integer.valueOf(this.f241197f), Integer.valueOf(j30Var.f241197f)) && oy0.f.a(this.f241198g, j30Var.f241198g) && oy0.f.a(this.f241199h, j30Var.f241199h) && oy0.f.a(this.f241200i, j30Var.f241200i) && oy0.f.a(this.f241201m, j30Var.f241201m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241196e;
        int iJ = 0;
        boolean[] zArr = this.f241202n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241195d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            if (zArr[3]) {
                aVar.e(3, this.f241197f);
            }
            String str2 = this.f241198g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            p30 p30Var = this.f241199h;
            if (p30Var != null && zArr[5]) {
                aVar.i(5, p30Var.computeSize());
                this.f241199h.writeFields(aVar);
            }
            k30 k30Var = this.f241200i;
            if (k30Var != null && zArr[6]) {
                aVar.i(6, k30Var.computeSize());
                this.f241200i.writeFields(aVar);
            }
            p30 p30Var2 = this.f241201m;
            if (p30Var2 != null && zArr[7]) {
                aVar.i(7, p30Var2.computeSize());
                this.f241201m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f241195d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f241197f);
            }
            String str4 = this.f241198g;
            if (str4 != null && zArr[4]) {
                iG += gl5.a.j(4, str4);
            }
            p30 p30Var3 = this.f241199h;
            if (p30Var3 != null && zArr[5]) {
                iG += gl5.a.i(5, p30Var3.computeSize());
            }
            k30 k30Var2 = this.f241200i;
            if (k30Var2 != null && zArr[6]) {
                iG += gl5.a.i(6, k30Var2.computeSize());
            }
            p30 p30Var4 = this.f241201m;
            return (p30Var4 == null || !zArr[7]) ? iG : iG + gl5.a.i(7, p30Var4.computeSize());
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
                this.f241195d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    q30 q30Var = new q30();
                    if (bArr != null && bArr.length > 0) {
                        q30Var.parseFrom(bArr);
                    }
                    linkedList.add(q30Var);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f241197f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241198g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    p30 p30Var5 = new p30();
                    if (bArr2 != null && bArr2.length > 0) {
                        p30Var5.parseFrom(bArr2);
                    }
                    this.f241199h = p30Var5;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    k30 k30Var3 = new k30();
                    if (bArr3 != null && bArr3.length > 0) {
                        k30Var3.parseFrom(bArr3);
                    }
                    this.f241200i = k30Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    p30 p30Var6 = new p30();
                    if (bArr4 != null && bArr4.length > 0) {
                        p30Var6.parseFrom(bArr4);
                    }
                    this.f241201m = p30Var6;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
