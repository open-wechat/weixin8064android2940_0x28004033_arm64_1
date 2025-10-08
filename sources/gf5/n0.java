package gf5;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class n0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f242562d;

    /* renamed from: e, reason: collision with root package name */
    public String f242563e;

    /* renamed from: f, reason: collision with root package name */
    public int f242564f;

    /* renamed from: g, reason: collision with root package name */
    public String f242565g;

    /* renamed from: m, reason: collision with root package name */
    public k0 f242568m;

    /* renamed from: n, reason: collision with root package name */
    public k0 f242569n;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f242566h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f242567i = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f242570o = new boolean[9];

    static {
        new n0();
    }

    public k0 b() {
        return this.f242570o[8] ? this.f242569n : new k0();
    }

    public k0 c() {
        return this.f242570o[7] ? this.f242568m : new k0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) fVar;
        return oy0.f.a(Long.valueOf(this.f242562d), Long.valueOf(n0Var.f242562d)) && oy0.f.a(this.f242563e, n0Var.f242563e) && oy0.f.a(Integer.valueOf(this.f242564f), Integer.valueOf(n0Var.f242564f)) && oy0.f.a(this.f242565g, n0Var.f242565g) && oy0.f.a(this.f242566h, n0Var.f242566h) && oy0.f.a(this.f242567i, n0Var.f242567i) && oy0.f.a(this.f242568m, n0Var.f242568m) && oy0.f.a(this.f242569n, n0Var.f242569n);
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public n0 parseFrom(byte[] bArr) {
        return (n0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242567i;
        LinkedList linkedList2 = this.f242566h;
        boolean[] zArr = this.f242570o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f242562d);
            }
            String str = this.f242563e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242564f);
            }
            String str2 = this.f242565g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList2);
            aVar.g(6, 8, linkedList);
            k0 k0Var = this.f242568m;
            if (k0Var != null && zArr[7]) {
                aVar.i(7, k0Var.computeSize());
                this.f242568m.writeFields(aVar);
            }
            k0 k0Var2 = this.f242569n;
            if (k0Var2 != null && zArr[8]) {
                aVar.i(8, k0Var2.computeSize());
                this.f242569n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f242562d) : 0;
            String str3 = this.f242563e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f242564f);
            }
            String str4 = this.f242565g;
            if (str4 != null && zArr[4]) {
                iH += gl5.a.j(4, str4);
            }
            int iG = iH + gl5.a.g(5, 8, linkedList2) + gl5.a.g(6, 8, linkedList);
            k0 k0Var3 = this.f242568m;
            if (k0Var3 != null && zArr[7]) {
                iG += gl5.a.i(7, k0Var3.computeSize());
            }
            k0 k0Var4 = this.f242569n;
            return (k0Var4 == null || !zArr[8]) ? iG : iG + gl5.a.i(8, k0Var4.computeSize());
        }
        if (i16 == 2) {
            linkedList2.clear();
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
                this.f242562d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242563e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242564f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242565g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l0 l0Var = new l0();
                    if (bArr != null && bArr.length > 0) {
                        l0Var.parseFrom(bArr);
                    }
                    linkedList2.add(l0Var);
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    m0 m0Var = new m0();
                    if (bArr2 != null && bArr2.length > 0) {
                        m0Var.parseFrom(bArr2);
                    }
                    linkedList.add(m0Var);
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    k0 k0Var5 = new k0();
                    if (bArr3 != null && bArr3.length > 0) {
                        k0Var5.parseFrom(bArr3);
                    }
                    this.f242568m = k0Var5;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    k0 k0Var6 = new k0();
                    if (bArr4 != null && bArr4.length > 0) {
                        k0Var6.parseFrom(bArr4);
                    }
                    this.f242569n = k0Var6;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
