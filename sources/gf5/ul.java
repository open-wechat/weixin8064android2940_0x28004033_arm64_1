package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ul extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xd f245074d;

    /* renamed from: e, reason: collision with root package name */
    public long f245075e;

    /* renamed from: f, reason: collision with root package name */
    public String f245076f;

    /* renamed from: g, reason: collision with root package name */
    public String f245077g;

    /* renamed from: h, reason: collision with root package name */
    public long f245078h;

    /* renamed from: i, reason: collision with root package name */
    public long f245079i;

    /* renamed from: m, reason: collision with root package name */
    public xd f245080m;

    /* renamed from: o, reason: collision with root package name */
    public String f245082o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f245083p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f245084q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f245085r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f245086s;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f245081n = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f245087t = new boolean[14];

    static {
        new ul();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ul parseFrom(byte[] bArr) {
        return (ul) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ul)) {
            return false;
        }
        ul ulVar = (ul) fVar;
        return oy0.f.a(this.f245074d, ulVar.f245074d) && oy0.f.a(Long.valueOf(this.f245075e), Long.valueOf(ulVar.f245075e)) && oy0.f.a(this.f245076f, ulVar.f245076f) && oy0.f.a(this.f245077g, ulVar.f245077g) && oy0.f.a(Long.valueOf(this.f245078h), Long.valueOf(ulVar.f245078h)) && oy0.f.a(Long.valueOf(this.f245079i), Long.valueOf(ulVar.f245079i)) && oy0.f.a(this.f245080m, ulVar.f245080m) && oy0.f.a(this.f245081n, ulVar.f245081n) && oy0.f.a(this.f245082o, ulVar.f245082o) && oy0.f.a(Boolean.valueOf(this.f245083p), Boolean.valueOf(ulVar.f245083p)) && oy0.f.a(Boolean.valueOf(this.f245084q), Boolean.valueOf(ulVar.f245084q)) && oy0.f.a(Boolean.valueOf(this.f245085r), Boolean.valueOf(ulVar.f245085r)) && oy0.f.a(Boolean.valueOf(this.f245086s), Boolean.valueOf(ulVar.f245086s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ul();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245081n;
        boolean[] zArr = this.f245087t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xd xdVar = this.f245074d;
            if (xdVar != null && zArr[1]) {
                aVar.i(1, xdVar.computeSize());
                this.f245074d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f245075e);
            }
            String str = this.f245076f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f245077g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.h(5, this.f245078h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f245079i);
            }
            xd xdVar2 = this.f245080m;
            if (xdVar2 != null && zArr[7]) {
                aVar.i(7, xdVar2.computeSize());
                this.f245080m.writeFields(aVar);
            }
            aVar.g(8, 8, linkedList);
            String str3 = this.f245082o;
            if (str3 != null && zArr[9]) {
                aVar.j(9, str3);
            }
            if (zArr[10]) {
                aVar.a(10, this.f245083p);
            }
            if (zArr[11]) {
                aVar.a(11, this.f245084q);
            }
            if (zArr[12]) {
                aVar.a(12, this.f245085r);
            }
            if (!zArr[13]) {
                return 0;
            }
            aVar.a(13, this.f245086s);
            return 0;
        }
        if (i16 == 1) {
            xd xdVar3 = this.f245074d;
            int i17 = (xdVar3 == null || !zArr[1]) ? 0 : gl5.a.i(1, xdVar3.computeSize()) + 0;
            if (zArr[2]) {
                i17 += gl5.a.h(2, this.f245075e);
            }
            String str4 = this.f245076f;
            if (str4 != null && zArr[3]) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f245077g;
            if (str5 != null && zArr[4]) {
                i17 += gl5.a.j(4, str5);
            }
            if (zArr[5]) {
                i17 += gl5.a.h(5, this.f245078h);
            }
            if (zArr[6]) {
                i17 += gl5.a.h(6, this.f245079i);
            }
            xd xdVar4 = this.f245080m;
            if (xdVar4 != null && zArr[7]) {
                i17 += gl5.a.i(7, xdVar4.computeSize());
            }
            int iG = i17 + gl5.a.g(8, 8, linkedList);
            String str6 = this.f245082o;
            if (str6 != null && zArr[9]) {
                iG += gl5.a.j(9, str6);
            }
            if (zArr[10]) {
                iG += gl5.a.a(10, this.f245083p);
            }
            if (zArr[11]) {
                iG += gl5.a.a(11, this.f245084q);
            }
            if (zArr[12]) {
                iG += gl5.a.a(12, this.f245085r);
            }
            return zArr[13] ? iG + gl5.a.a(13, this.f245086s) : iG;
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
                    xd xdVar5 = new xd();
                    if (bArr != null && bArr.length > 0) {
                        xdVar5.parseFrom(bArr);
                    }
                    this.f245074d = xdVar5;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f245075e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245076f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245077g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245078h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245079i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    xd xdVar6 = new xd();
                    if (bArr2 != null && bArr2.length > 0) {
                        xdVar6.parseFrom(bArr2);
                    }
                    this.f245080m = xdVar6;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    xd xdVar7 = new xd();
                    if (bArr3 != null && bArr3.length > 0) {
                        xdVar7.parseFrom(bArr3);
                    }
                    linkedList.add(xdVar7);
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f245082o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245083p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f245084q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245085r = aVar3.c(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f245086s = aVar3.c(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
