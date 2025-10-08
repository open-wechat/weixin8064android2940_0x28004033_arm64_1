package gf5;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class p0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243198d;

    /* renamed from: e, reason: collision with root package name */
    public String f243199e;

    /* renamed from: f, reason: collision with root package name */
    public String f243200f;

    /* renamed from: i, reason: collision with root package name */
    public k0 f243203i;

    /* renamed from: m, reason: collision with root package name */
    public k0 f243204m;

    /* renamed from: n, reason: collision with root package name */
    public k0 f243205n;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f243201g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f243202h = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f243206o = new boolean[9];

    static {
        new p0();
    }

    public k0 b() {
        return this.f243206o[6] ? this.f243203i : new k0();
    }

    public k0 c() {
        return this.f243206o[8] ? this.f243205n : new k0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) fVar;
        return oy0.f.a(Long.valueOf(this.f243198d), Long.valueOf(p0Var.f243198d)) && oy0.f.a(this.f243199e, p0Var.f243199e) && oy0.f.a(this.f243200f, p0Var.f243200f) && oy0.f.a(this.f243201g, p0Var.f243201g) && oy0.f.a(this.f243202h, p0Var.f243202h) && oy0.f.a(this.f243203i, p0Var.f243203i) && oy0.f.a(this.f243204m, p0Var.f243204m) && oy0.f.a(this.f243205n, p0Var.f243205n);
    }

    public k0 d() {
        return this.f243206o[7] ? this.f243204m : new k0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public p0 parseFrom(byte[] bArr) {
        return (p0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243202h;
        LinkedList linkedList2 = this.f243201g;
        boolean[] zArr = this.f243206o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243198d);
            }
            String str = this.f243199e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f243200f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            k0 k0Var = this.f243203i;
            if (k0Var != null && zArr[6]) {
                aVar.i(6, k0Var.computeSize());
                this.f243203i.writeFields(aVar);
            }
            k0 k0Var2 = this.f243204m;
            if (k0Var2 != null && zArr[7]) {
                aVar.i(7, k0Var2.computeSize());
                this.f243204m.writeFields(aVar);
            }
            k0 k0Var3 = this.f243205n;
            if (k0Var3 != null && zArr[8]) {
                aVar.i(8, k0Var3.computeSize());
                this.f243205n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243198d) : 0;
            String str3 = this.f243199e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f243200f;
            if (str4 != null && zArr[3]) {
                iH += gl5.a.j(3, str4);
            }
            int iG = iH + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList);
            k0 k0Var4 = this.f243203i;
            if (k0Var4 != null && zArr[6]) {
                iG += gl5.a.i(6, k0Var4.computeSize());
            }
            k0 k0Var5 = this.f243204m;
            if (k0Var5 != null && zArr[7]) {
                iG += gl5.a.i(7, k0Var5.computeSize());
            }
            k0 k0Var6 = this.f243205n;
            return (k0Var6 == null || !zArr[8]) ? iG : iG + gl5.a.i(8, k0Var6.computeSize());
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
                this.f243198d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243199e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243200f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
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
                zArr[4] = true;
                return 0;
            case 5:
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
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    k0 k0Var7 = new k0();
                    if (bArr3 != null && bArr3.length > 0) {
                        k0Var7.parseFrom(bArr3);
                    }
                    this.f243203i = k0Var7;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    k0 k0Var8 = new k0();
                    if (bArr4 != null && bArr4.length > 0) {
                        k0Var8.parseFrom(bArr4);
                    }
                    this.f243204m = k0Var8;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    k0 k0Var9 = new k0();
                    if (bArr5 != null && bArr5.length > 0) {
                        k0Var9.parseFrom(bArr5);
                    }
                    this.f243205n = k0Var9;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
