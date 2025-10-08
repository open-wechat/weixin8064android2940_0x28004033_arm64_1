package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class d0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239124d;

    /* renamed from: e, reason: collision with root package name */
    public String f239125e;

    /* renamed from: f, reason: collision with root package name */
    public String f239126f;

    /* renamed from: g, reason: collision with root package name */
    public String f239127g;

    /* renamed from: h, reason: collision with root package name */
    public long f239128h;

    /* renamed from: i, reason: collision with root package name */
    public String f239129i;

    /* renamed from: m, reason: collision with root package name */
    public long f239130m;

    /* renamed from: n, reason: collision with root package name */
    public long f239131n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f239132o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f239133p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public String f239134q;

    /* renamed from: r, reason: collision with root package name */
    public int f239135r;

    /* renamed from: s, reason: collision with root package name */
    public int f239136s;

    static {
        new d0();
    }

    public long b() {
        return this.f239130m;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d0 parseFrom(byte[] bArr) {
        return (d0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) fVar;
        return oy0.f.a(Integer.valueOf(this.f239124d), Integer.valueOf(d0Var.f239124d)) && oy0.f.a(this.f239125e, d0Var.f239125e) && oy0.f.a(this.f239126f, d0Var.f239126f) && oy0.f.a(this.f239127g, d0Var.f239127g) && oy0.f.a(Long.valueOf(this.f239128h), Long.valueOf(d0Var.f239128h)) && oy0.f.a(this.f239129i, d0Var.f239129i) && oy0.f.a(Long.valueOf(this.f239130m), Long.valueOf(d0Var.f239130m)) && oy0.f.a(Long.valueOf(this.f239131n), Long.valueOf(d0Var.f239131n)) && oy0.f.a(this.f239132o, d0Var.f239132o) && oy0.f.a(this.f239133p, d0Var.f239133p) && oy0.f.a(this.f239134q, d0Var.f239134q) && oy0.f.a(Integer.valueOf(this.f239135r), Integer.valueOf(d0Var.f239135r)) && oy0.f.a(Integer.valueOf(this.f239136s), Integer.valueOf(d0Var.f239136s));
    }

    public long getCreateTime() {
        return this.f239128h;
    }

    public String getFromUsername() {
        return this.f239125e;
    }

    public String getToUsername() {
        return this.f239126f;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239133p;
        LinkedList linkedList2 = this.f239132o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f239124d);
            String str = this.f239125e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f239126f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f239127g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.h(5, this.f239128h);
            String str4 = this.f239129i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.h(7, this.f239130m);
            aVar.h(8, this.f239131n);
            aVar.g(9, 1, linkedList2);
            aVar.g(10, 2, linkedList);
            String str5 = this.f239134q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            aVar.e(12, this.f239135r);
            aVar.e(13, this.f239136s);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f239124d) + 0;
            String str6 = this.f239125e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f239126f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f239127g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            int iH = iE + gl5.a.h(5, this.f239128h);
            String str9 = this.f239129i;
            if (str9 != null) {
                iH += gl5.a.j(6, str9);
            }
            int iH2 = iH + gl5.a.h(7, this.f239130m) + gl5.a.h(8, this.f239131n) + gl5.a.g(9, 1, linkedList2) + gl5.a.g(10, 2, linkedList);
            String str10 = this.f239134q;
            if (str10 != null) {
                iH2 += gl5.a.j(11, str10);
            }
            return iH2 + gl5.a.e(12, this.f239135r) + gl5.a.e(13, this.f239136s);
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
                this.f239124d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f239125e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f239126f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f239127g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f239128h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f239129i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f239130m = aVar3.i(iIntValue);
                return 0;
            case 8:
                this.f239131n = aVar3.i(iIntValue);
                return 0;
            case 9:
                linkedList2.add(aVar3.k(iIntValue));
                return 0;
            case 10:
                linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 11:
                this.f239134q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f239135r = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f239136s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
