package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f238654d;

    /* renamed from: e, reason: collision with root package name */
    public float f238655e;

    /* renamed from: f, reason: collision with root package name */
    public Cdo f238656f;

    /* renamed from: g, reason: collision with root package name */
    public co f238657g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f238658h;

    /* renamed from: i, reason: collision with root package name */
    public int f238659i;

    /* renamed from: m, reason: collision with root package name */
    public int f238660m;

    /* renamed from: n, reason: collision with root package name */
    public int f238661n;

    /* renamed from: o, reason: collision with root package name */
    public int f238662o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f238663p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f238664q = new boolean[16];

    static {
        new bo();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bo parseFrom(byte[] bArr) {
        return (bo) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bo)) {
            return false;
        }
        bo boVar = (bo) fVar;
        return oy0.f.a(Long.valueOf(this.f238654d), Long.valueOf(boVar.f238654d)) && oy0.f.a(Float.valueOf(this.f238655e), Float.valueOf(boVar.f238655e)) && oy0.f.a(this.f238656f, boVar.f238656f) && oy0.f.a(this.f238657g, boVar.f238657g) && oy0.f.a(Boolean.valueOf(this.f238658h), Boolean.valueOf(boVar.f238658h)) && oy0.f.a(Integer.valueOf(this.f238659i), Integer.valueOf(boVar.f238659i)) && oy0.f.a(Integer.valueOf(this.f238660m), Integer.valueOf(boVar.f238660m)) && oy0.f.a(Integer.valueOf(this.f238661n), Integer.valueOf(boVar.f238661n)) && oy0.f.a(Integer.valueOf(this.f238662o), Integer.valueOf(boVar.f238662o)) && oy0.f.a(this.f238663p, boVar.f238663p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238663p;
        boolean[] zArr = this.f238664q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238654d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f238655e);
            }
            Cdo cdo = this.f238656f;
            if (cdo != null && zArr[3]) {
                aVar.i(3, cdo.computeSize());
                this.f238656f.writeFields(aVar);
            }
            co coVar = this.f238657g;
            if (coVar != null && zArr[4]) {
                aVar.i(4, coVar.computeSize());
                this.f238657g.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.a(10, this.f238658h);
            }
            if (zArr[11]) {
                aVar.e(11, this.f238659i);
            }
            if (zArr[12]) {
                aVar.e(12, this.f238660m);
            }
            if (zArr[13]) {
                aVar.e(13, this.f238661n);
            }
            if (zArr[14]) {
                aVar.e(14, this.f238662o);
            }
            aVar.g(15, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238654d) : 0;
            if (zArr[2]) {
                iH += gl5.a.d(2, this.f238655e);
            }
            Cdo cdo2 = this.f238656f;
            if (cdo2 != null && zArr[3]) {
                iH += gl5.a.i(3, cdo2.computeSize());
            }
            co coVar2 = this.f238657g;
            if (coVar2 != null && zArr[4]) {
                iH += gl5.a.i(4, coVar2.computeSize());
            }
            if (zArr[10]) {
                iH += gl5.a.a(10, this.f238658h);
            }
            if (zArr[11]) {
                iH += gl5.a.e(11, this.f238659i);
            }
            if (zArr[12]) {
                iH += gl5.a.e(12, this.f238660m);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f238661n);
            }
            if (zArr[14]) {
                iH += gl5.a.e(14, this.f238662o);
            }
            return iH + gl5.a.g(15, 8, linkedList);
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
        if (iIntValue == 1) {
            this.f238654d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238655e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                Cdo cdo3 = new Cdo();
                if (bArr != null && bArr.length > 0) {
                    cdo3.parseFrom(bArr);
                }
                this.f238656f = cdo3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                co coVar3 = new co();
                if (bArr2 != null && bArr2.length > 0) {
                    coVar3.parseFrom(bArr2);
                }
                this.f238657g = coVar3;
            }
            zArr[4] = true;
            return 0;
        }
        switch (iIntValue) {
            case 10:
                this.f238658h = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238659i = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238660m = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238661n = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238662o = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    nj njVar = new nj();
                    if (bArr3 != null && bArr3.length > 0) {
                        njVar.parseFrom(bArr3);
                    }
                    linkedList.add(njVar);
                }
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }
}
