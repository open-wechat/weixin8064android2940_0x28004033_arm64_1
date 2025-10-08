package qg1;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336760d;

    /* renamed from: e, reason: collision with root package name */
    public k f336761e;

    /* renamed from: f, reason: collision with root package name */
    public int f336762f;

    /* renamed from: g, reason: collision with root package name */
    public int f336763g;

    /* renamed from: h, reason: collision with root package name */
    public int f336764h;

    /* renamed from: i, reason: collision with root package name */
    public int f336765i;

    /* renamed from: m, reason: collision with root package name */
    public int f336766m;

    /* renamed from: n, reason: collision with root package name */
    public int f336767n;

    /* renamed from: o, reason: collision with root package name */
    public int f336768o;

    /* renamed from: p, reason: collision with root package name */
    public int f336769p;

    /* renamed from: q, reason: collision with root package name */
    public int f336770q;

    /* renamed from: r, reason: collision with root package name */
    public a f336771r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f336760d, gVar.f336760d) && oy0.f.a(this.f336761e, gVar.f336761e) && oy0.f.a(Integer.valueOf(this.f336762f), Integer.valueOf(gVar.f336762f)) && oy0.f.a(Integer.valueOf(this.f336763g), Integer.valueOf(gVar.f336763g)) && oy0.f.a(Integer.valueOf(this.f336764h), Integer.valueOf(gVar.f336764h)) && oy0.f.a(Integer.valueOf(this.f336765i), Integer.valueOf(gVar.f336765i)) && oy0.f.a(Integer.valueOf(this.f336766m), Integer.valueOf(gVar.f336766m)) && oy0.f.a(Integer.valueOf(this.f336767n), Integer.valueOf(gVar.f336767n)) && oy0.f.a(Integer.valueOf(this.f336768o), Integer.valueOf(gVar.f336768o)) && oy0.f.a(Integer.valueOf(this.f336769p), Integer.valueOf(gVar.f336769p)) && oy0.f.a(Integer.valueOf(this.f336770q), Integer.valueOf(gVar.f336770q)) && oy0.f.a(this.f336771r, gVar.f336771r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336760d;
            if (str != null) {
                aVar.j(1, str);
            }
            k kVar = this.f336761e;
            if (kVar != null) {
                aVar.i(2, kVar.computeSize());
                this.f336761e.writeFields(aVar);
            }
            aVar.e(3, this.f336762f);
            aVar.e(4, this.f336763g);
            aVar.e(5, this.f336764h);
            aVar.e(6, this.f336765i);
            aVar.e(7, this.f336766m);
            aVar.e(8, this.f336767n);
            aVar.e(9, this.f336768o);
            aVar.e(10, this.f336769p);
            aVar.e(11, this.f336770q);
            a aVar2 = this.f336771r;
            if (aVar2 != null) {
                aVar.i(12, aVar2.computeSize());
                this.f336771r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336760d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            k kVar2 = this.f336761e;
            if (kVar2 != null) {
                iJ += gl5.a.i(2, kVar2.computeSize());
            }
            int iE = iJ + gl5.a.e(3, this.f336762f) + gl5.a.e(4, this.f336763g) + gl5.a.e(5, this.f336764h) + gl5.a.e(6, this.f336765i) + gl5.a.e(7, this.f336766m) + gl5.a.e(8, this.f336767n) + gl5.a.e(9, this.f336768o) + gl5.a.e(10, this.f336769p) + gl5.a.e(11, this.f336770q);
            a aVar3 = this.f336771r;
            return aVar3 != null ? iE + gl5.a.i(12, aVar3.computeSize()) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        g gVar = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gVar.f336760d = aVar5.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    k kVar3 = new k();
                    if (bArr != null && bArr.length > 0) {
                        kVar3.parseFrom(bArr);
                    }
                    gVar.f336761e = kVar3;
                }
                return 0;
            case 3:
                gVar.f336762f = aVar5.g(iIntValue);
                return 0;
            case 4:
                gVar.f336763g = aVar5.g(iIntValue);
                return 0;
            case 5:
                gVar.f336764h = aVar5.g(iIntValue);
                return 0;
            case 6:
                gVar.f336765i = aVar5.g(iIntValue);
                return 0;
            case 7:
                gVar.f336766m = aVar5.g(iIntValue);
                return 0;
            case 8:
                gVar.f336767n = aVar5.g(iIntValue);
                return 0;
            case 9:
                gVar.f336768o = aVar5.g(iIntValue);
                return 0;
            case 10:
                gVar.f336769p = aVar5.g(iIntValue);
                return 0;
            case 11:
                gVar.f336770q = aVar5.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a aVar6 = new a();
                    if (bArr2 != null && bArr2.length > 0) {
                        aVar6.parseFrom(bArr2);
                    }
                    gVar.f336771r = aVar6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
