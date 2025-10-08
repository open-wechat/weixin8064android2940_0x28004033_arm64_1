package gf5;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f240830d;

    /* renamed from: e, reason: collision with root package name */
    public String f240831e;

    /* renamed from: h, reason: collision with root package name */
    public k0 f240834h;

    /* renamed from: i, reason: collision with root package name */
    public k0 f240835i;

    /* renamed from: m, reason: collision with root package name */
    public k0 f240836m;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f240832f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f240833g = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f240837n = new boolean[8];

    static {
        new i0();
    }

    public k0 b() {
        return this.f240837n[5] ? this.f240834h : new k0();
    }

    public k0 c() {
        return this.f240837n[7] ? this.f240836m : new k0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(Long.valueOf(this.f240830d), Long.valueOf(i0Var.f240830d)) && oy0.f.a(this.f240831e, i0Var.f240831e) && oy0.f.a(this.f240832f, i0Var.f240832f) && oy0.f.a(this.f240833g, i0Var.f240833g) && oy0.f.a(this.f240834h, i0Var.f240834h) && oy0.f.a(this.f240835i, i0Var.f240835i) && oy0.f.a(this.f240836m, i0Var.f240836m);
    }

    public k0 d() {
        return this.f240837n[6] ? this.f240835i : new k0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public i0 parseFrom(byte[] bArr) {
        return (i0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240833g;
        LinkedList linkedList2 = this.f240832f;
        boolean[] zArr = this.f240837n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240830d);
            }
            String str = this.f240831e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            k0 k0Var = this.f240834h;
            if (k0Var != null && zArr[5]) {
                aVar.i(5, k0Var.computeSize());
                this.f240834h.writeFields(aVar);
            }
            k0 k0Var2 = this.f240835i;
            if (k0Var2 != null && zArr[6]) {
                aVar.i(6, k0Var2.computeSize());
                this.f240835i.writeFields(aVar);
            }
            k0 k0Var3 = this.f240836m;
            if (k0Var3 != null && zArr[7]) {
                aVar.i(7, k0Var3.computeSize());
                this.f240836m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f240830d) : 0;
            String str2 = this.f240831e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            int iG = iH + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
            k0 k0Var4 = this.f240834h;
            if (k0Var4 != null && zArr[5]) {
                iG += gl5.a.i(5, k0Var4.computeSize());
            }
            k0 k0Var5 = this.f240835i;
            if (k0Var5 != null && zArr[6]) {
                iG += gl5.a.i(6, k0Var5.computeSize());
            }
            k0 k0Var6 = this.f240836m;
            return (k0Var6 == null || !zArr[7]) ? iG : iG + gl5.a.i(7, k0Var6.computeSize());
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
                this.f240830d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240831e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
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
                zArr[3] = true;
                return 0;
            case 4:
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
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    k0 k0Var7 = new k0();
                    if (bArr3 != null && bArr3.length > 0) {
                        k0Var7.parseFrom(bArr3);
                    }
                    this.f240834h = k0Var7;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    k0 k0Var8 = new k0();
                    if (bArr4 != null && bArr4.length > 0) {
                        k0Var8.parseFrom(bArr4);
                    }
                    this.f240835i = k0Var8;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    k0 k0Var9 = new k0();
                    if (bArr5 != null && bArr5.length > 0) {
                        k0Var9.parseFrom(bArr5);
                    }
                    this.f240836m = k0Var9;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
