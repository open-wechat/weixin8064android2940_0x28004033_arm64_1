package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241138d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f241139e;

    /* renamed from: f, reason: collision with root package name */
    public int f241140f;

    /* renamed from: g, reason: collision with root package name */
    public h f241141g;

    /* renamed from: h, reason: collision with root package name */
    public h f241142h;

    /* renamed from: i, reason: collision with root package name */
    public i f241143i;

    /* renamed from: m, reason: collision with root package name */
    public int f241144m;

    /* renamed from: n, reason: collision with root package name */
    public long f241145n;

    /* renamed from: o, reason: collision with root package name */
    public int f241146o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f241147p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f241148q = new boolean[16];

    static {
        new j();
    }

    public h b() {
        return this.f241148q[9] ? this.f241141g : new h();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.f241138d, jVar.f241138d) && oy0.f.a(Boolean.valueOf(this.f241139e), Boolean.valueOf(jVar.f241139e)) && oy0.f.a(Integer.valueOf(this.f241140f), Integer.valueOf(jVar.f241140f)) && oy0.f.a(this.f241141g, jVar.f241141g) && oy0.f.a(this.f241142h, jVar.f241142h) && oy0.f.a(this.f241143i, jVar.f241143i) && oy0.f.a(Integer.valueOf(this.f241144m), Integer.valueOf(jVar.f241144m)) && oy0.f.a(Long.valueOf(this.f241145n), Long.valueOf(jVar.f241145n)) && oy0.f.a(Integer.valueOf(this.f241146o), Integer.valueOf(jVar.f241146o)) && oy0.f.a(Boolean.valueOf(this.f241147p), Boolean.valueOf(jVar.f241147p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f241148q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f241138d;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            if (zArr[7]) {
                aVar.a(7, this.f241139e);
            }
            if (zArr[8]) {
                aVar.e(8, this.f241140f);
            }
            h hVar = this.f241141g;
            if (hVar != null && zArr[9]) {
                aVar.i(9, hVar.computeSize());
                this.f241141g.writeFields(aVar);
            }
            h hVar2 = this.f241142h;
            if (hVar2 != null && zArr[10]) {
                aVar.i(10, hVar2.computeSize());
                this.f241142h.writeFields(aVar);
            }
            i iVar = this.f241143i;
            if (iVar != null && zArr[11]) {
                aVar.i(11, iVar.computeSize());
                this.f241143i.writeFields(aVar);
            }
            if (zArr[12]) {
                aVar.e(12, this.f241144m);
            }
            if (zArr[13]) {
                aVar.h(13, this.f241145n);
            }
            if (zArr[14]) {
                aVar.e(14, this.f241146o);
            }
            if (zArr[15]) {
                aVar.a(15, this.f241147p);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f241138d;
            if (gVar2 != null && zArr[4]) {
                iE = 0 + gl5.a.b(4, gVar2);
            }
            if (zArr[7]) {
                iE += gl5.a.a(7, this.f241139e);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f241140f);
            }
            h hVar3 = this.f241141g;
            if (hVar3 != null && zArr[9]) {
                iE += gl5.a.i(9, hVar3.computeSize());
            }
            h hVar4 = this.f241142h;
            if (hVar4 != null && zArr[10]) {
                iE += gl5.a.i(10, hVar4.computeSize());
            }
            i iVar2 = this.f241143i;
            if (iVar2 != null && zArr[11]) {
                iE += gl5.a.i(11, iVar2.computeSize());
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f241144m);
            }
            if (zArr[13]) {
                iE += gl5.a.h(13, this.f241145n);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f241146o);
            }
            return zArr[15] ? iE + gl5.a.a(15, this.f241147p) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 4) {
            this.f241138d = aVar3.d(iIntValue);
            zArr[4] = true;
            return 0;
        }
        switch (iIntValue) {
            case 7:
                this.f241139e = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241140f = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    h hVar5 = new h();
                    if (bArr != null && bArr.length > 0) {
                        hVar5.parseFrom(bArr);
                    }
                    this.f241141g = hVar5;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    h hVar6 = new h();
                    if (bArr2 != null && bArr2.length > 0) {
                        hVar6.parseFrom(bArr2);
                    }
                    this.f241142h = hVar6;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    i iVar3 = new i();
                    if (bArr3 != null && bArr3.length > 0) {
                        iVar3.parseFrom(bArr3);
                    }
                    this.f241143i = iVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f241144m = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f241145n = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f241146o = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f241147p = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (j) super.parseFrom(bArr);
    }
}
