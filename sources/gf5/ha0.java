package gf5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ha0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240638d;

    /* renamed from: e, reason: collision with root package name */
    public q80 f240639e;

    /* renamed from: f, reason: collision with root package name */
    public z90 f240640f;

    /* renamed from: g, reason: collision with root package name */
    public long f240641g;

    /* renamed from: h, reason: collision with root package name */
    public r80 f240642h;

    /* renamed from: i, reason: collision with root package name */
    public o80 f240643i;

    /* renamed from: m, reason: collision with root package name */
    public la0 f240644m;

    /* renamed from: o, reason: collision with root package name */
    public v80 f240646o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240647p;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f240645n = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f240648q = new boolean[12];

    static {
        new ha0();
    }

    public q80 b() {
        return this.f240648q[2] ? this.f240639e : new q80();
    }

    public v80 c() {
        return this.f240648q[9] ? this.f240646o : new v80();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ha0)) {
            return false;
        }
        ha0 ha0Var = (ha0) fVar;
        return oy0.f.a(this.f240638d, ha0Var.f240638d) && oy0.f.a(this.f240639e, ha0Var.f240639e) && oy0.f.a(this.f240640f, ha0Var.f240640f) && oy0.f.a(Long.valueOf(this.f240641g), Long.valueOf(ha0Var.f240641g)) && oy0.f.a(this.f240642h, ha0Var.f240642h) && oy0.f.a(this.f240643i, ha0Var.f240643i) && oy0.f.a(this.f240644m, ha0Var.f240644m) && oy0.f.a(this.f240645n, ha0Var.f240645n) && oy0.f.a(this.f240646o, ha0Var.f240646o) && oy0.f.a(this.f240647p, ha0Var.f240647p);
    }

    public z90 d() {
        return this.f240648q[3] ? this.f240640f : new z90();
    }

    public la0 e() {
        return this.f240648q[7] ? this.f240644m : new la0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public ha0 parseFrom(byte[] bArr) {
        return (ha0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ha0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240645n;
        int i17 = 0;
        boolean[] zArr = this.f240648q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240638d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            q80 q80Var = this.f240639e;
            if (q80Var != null && zArr[2]) {
                aVar.i(2, q80Var.computeSize());
                this.f240639e.writeFields(aVar);
            }
            z90 z90Var = this.f240640f;
            if (z90Var != null && zArr[3]) {
                aVar.i(3, z90Var.computeSize());
                this.f240640f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.h(4, this.f240641g);
            }
            r80 r80Var = this.f240642h;
            if (r80Var != null && zArr[5]) {
                aVar.i(5, r80Var.computeSize());
                this.f240642h.writeFields(aVar);
            }
            o80 o80Var = this.f240643i;
            if (o80Var != null && zArr[6]) {
                aVar.i(6, o80Var.computeSize());
                this.f240643i.writeFields(aVar);
            }
            la0 la0Var = this.f240644m;
            if (la0Var != null && zArr[7]) {
                aVar.i(7, la0Var.computeSize());
                this.f240644m.writeFields(aVar);
            }
            aVar.g(8, 8, linkedList);
            v80 v80Var = this.f240646o;
            if (v80Var != null && zArr[9]) {
                aVar.i(9, v80Var.computeSize());
                this.f240646o.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f240647p;
            if (gVar != null && zArr[11]) {
                aVar.b(11, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f240638d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            q80 q80Var2 = this.f240639e;
            if (q80Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, q80Var2.computeSize());
            }
            z90 z90Var2 = this.f240640f;
            if (z90Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, z90Var2.computeSize());
            }
            if (zArr[4]) {
                i17 += gl5.a.h(4, this.f240641g);
            }
            r80 r80Var2 = this.f240642h;
            if (r80Var2 != null && zArr[5]) {
                i17 += gl5.a.i(5, r80Var2.computeSize());
            }
            o80 o80Var2 = this.f240643i;
            if (o80Var2 != null && zArr[6]) {
                i17 += gl5.a.i(6, o80Var2.computeSize());
            }
            la0 la0Var2 = this.f240644m;
            if (la0Var2 != null && zArr[7]) {
                i17 += gl5.a.i(7, la0Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(8, 8, linkedList);
            v80 v80Var2 = this.f240646o;
            if (v80Var2 != null && zArr[9]) {
                iG += gl5.a.i(9, v80Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240647p;
            return (gVar2 == null || !zArr[11]) ? iG : iG + gl5.a.b(11, gVar2);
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
                this.f240638d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    q80 q80Var3 = new q80();
                    if (bArr != null && bArr.length > 0) {
                        q80Var3.parseFrom(bArr);
                    }
                    this.f240639e = q80Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    z90 z90Var3 = new z90();
                    if (bArr2 != null && bArr2.length > 0) {
                        z90Var3.parseFrom(bArr2);
                    }
                    this.f240640f = z90Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f240641g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    r80 r80Var3 = new r80();
                    if (bArr3 != null && bArr3.length > 0) {
                        r80Var3.parseFrom(bArr3);
                    }
                    this.f240642h = r80Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    o80 o80Var3 = new o80();
                    if (bArr4 != null && bArr4.length > 0) {
                        o80Var3.parseFrom(bArr4);
                    }
                    this.f240643i = o80Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    la0 la0Var3 = new la0();
                    if (bArr5 != null && bArr5.length > 0) {
                        la0Var3.parseFrom(bArr5);
                    }
                    this.f240644m = la0Var3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    x90 x90Var = new x90();
                    if (bArr6 != null && bArr6.length > 0) {
                        x90Var.parseFrom(bArr6);
                    }
                    linkedList.add(x90Var);
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    v80 v80Var3 = new v80();
                    if (bArr7 != null && bArr7.length > 0) {
                        v80Var3.parseFrom(bArr7);
                    }
                    this.f240646o = v80Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
            default:
                return -1;
            case 11:
                this.f240647p = aVar3.d(iIntValue);
                zArr[11] = true;
                return 0;
        }
    }
}
