package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244466d;

    /* renamed from: e, reason: collision with root package name */
    public int f244467e;

    /* renamed from: f, reason: collision with root package name */
    public y1 f244468f;

    /* renamed from: h, reason: collision with root package name */
    public String f244470h;

    /* renamed from: i, reason: collision with root package name */
    public String f244471i;

    /* renamed from: m, reason: collision with root package name */
    public long f244472m;

    /* renamed from: n, reason: collision with root package name */
    public int f244473n;

    /* renamed from: o, reason: collision with root package name */
    public int f244474o;

    /* renamed from: p, reason: collision with root package name */
    public f2 f244475p;

    /* renamed from: q, reason: collision with root package name */
    public e2 f244476q;

    /* renamed from: r, reason: collision with root package name */
    public int f244477r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244478s;

    /* renamed from: t, reason: collision with root package name */
    public int f244479t;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f244469g = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f244480u = new boolean[15];

    static {
        new t1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t1 parseFrom(byte[] bArr) {
        return (t1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) fVar;
        return oy0.f.a(this.f244466d, t1Var.f244466d) && oy0.f.a(Integer.valueOf(this.f244467e), Integer.valueOf(t1Var.f244467e)) && oy0.f.a(this.f244468f, t1Var.f244468f) && oy0.f.a(this.f244469g, t1Var.f244469g) && oy0.f.a(this.f244470h, t1Var.f244470h) && oy0.f.a(this.f244471i, t1Var.f244471i) && oy0.f.a(Long.valueOf(this.f244472m), Long.valueOf(t1Var.f244472m)) && oy0.f.a(Integer.valueOf(this.f244473n), Integer.valueOf(t1Var.f244473n)) && oy0.f.a(Integer.valueOf(this.f244474o), Integer.valueOf(t1Var.f244474o)) && oy0.f.a(this.f244475p, t1Var.f244475p) && oy0.f.a(this.f244476q, t1Var.f244476q) && oy0.f.a(Integer.valueOf(this.f244477r), Integer.valueOf(t1Var.f244477r)) && oy0.f.a(this.f244478s, t1Var.f244478s) && oy0.f.a(Integer.valueOf(this.f244479t), Integer.valueOf(t1Var.f244479t));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244469g;
        int i17 = 0;
        boolean[] zArr = this.f244480u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244466d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244467e);
            }
            y1 y1Var = this.f244468f;
            if (y1Var != null && zArr[3]) {
                aVar.i(3, y1Var.computeSize());
                this.f244468f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList);
            String str2 = this.f244470h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f244471i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            if (zArr[7]) {
                aVar.h(7, this.f244472m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f244473n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f244474o);
            }
            f2 f2Var = this.f244475p;
            if (f2Var != null && zArr[10]) {
                aVar.i(10, f2Var.computeSize());
                this.f244475p.writeFields(aVar);
            }
            e2 e2Var = this.f244476q;
            if (e2Var != null && zArr[11]) {
                aVar.i(11, e2Var.computeSize());
                this.f244476q.writeFields(aVar);
            }
            if (zArr[12]) {
                aVar.e(12, this.f244477r);
            }
            com.tencent.mm.protobuf.g gVar = this.f244478s;
            if (gVar != null && zArr[13]) {
                aVar.b(13, gVar);
            }
            if (zArr[14]) {
                aVar.e(14, this.f244479t);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f244466d;
            if (str4 != null && zArr[1]) {
                i17 = gl5.a.j(1, str4) + 0;
            }
            if (zArr[2]) {
                i17 += gl5.a.e(2, this.f244467e);
            }
            y1 y1Var2 = this.f244468f;
            if (y1Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, y1Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList);
            String str5 = this.f244470h;
            if (str5 != null && zArr[5]) {
                iG += gl5.a.j(5, str5);
            }
            String str6 = this.f244471i;
            if (str6 != null && zArr[6]) {
                iG += gl5.a.j(6, str6);
            }
            if (zArr[7]) {
                iG += gl5.a.h(7, this.f244472m);
            }
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f244473n);
            }
            if (zArr[9]) {
                iG += gl5.a.e(9, this.f244474o);
            }
            f2 f2Var2 = this.f244475p;
            if (f2Var2 != null && zArr[10]) {
                iG += gl5.a.i(10, f2Var2.computeSize());
            }
            e2 e2Var2 = this.f244476q;
            if (e2Var2 != null && zArr[11]) {
                iG += gl5.a.i(11, e2Var2.computeSize());
            }
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f244477r);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f244478s;
            if (gVar2 != null && zArr[13]) {
                iG += gl5.a.b(13, gVar2);
            }
            return zArr[14] ? iG + gl5.a.e(14, this.f244479t) : iG;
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
                this.f244466d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244467e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    y1 y1Var3 = new y1();
                    if (bArr != null && bArr.length > 0) {
                        y1Var3.parseFrom(bArr);
                    }
                    this.f244468f = y1Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    g2 g2Var = new g2();
                    if (bArr2 != null && bArr2.length > 0) {
                        g2Var.parseFrom(bArr2);
                    }
                    linkedList.add(g2Var);
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f244470h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244471i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244472m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244473n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244474o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    f2 f2Var3 = new f2();
                    if (bArr3 != null && bArr3.length > 0) {
                        f2Var3.parseFrom(bArr3);
                    }
                    this.f244475p = f2Var3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    e2 e2Var3 = new e2();
                    if (bArr4 != null && bArr4.length > 0) {
                        e2Var3.parseFrom(bArr4);
                    }
                    this.f244476q = e2Var3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f244477r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f244478s = aVar3.d(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f244479t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                return -1;
        }
    }
}
