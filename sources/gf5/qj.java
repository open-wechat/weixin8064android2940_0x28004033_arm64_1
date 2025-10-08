package gf5;

import android.util.ArrayMap;

/* loaded from: classes2.dex */
public class qj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243712d;

    /* renamed from: e, reason: collision with root package name */
    public int f243713e;

    /* renamed from: f, reason: collision with root package name */
    public String f243714f;

    /* renamed from: g, reason: collision with root package name */
    public String f243715g;

    /* renamed from: h, reason: collision with root package name */
    public String f243716h;

    /* renamed from: i, reason: collision with root package name */
    public String f243717i;

    /* renamed from: m, reason: collision with root package name */
    public int f243718m;

    /* renamed from: n, reason: collision with root package name */
    public int f243719n;

    /* renamed from: o, reason: collision with root package name */
    public String f243720o;

    /* renamed from: p, reason: collision with root package name */
    public String f243721p;

    /* renamed from: q, reason: collision with root package name */
    public String f243722q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayMap f243723r = new ArrayMap();

    static {
        new qj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qj parseFrom(byte[] bArr) {
        return (qj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qj)) {
            return false;
        }
        qj qjVar = (qj) fVar;
        return oy0.f.a(Integer.valueOf(this.f243712d), Integer.valueOf(qjVar.f243712d)) && oy0.f.a(Integer.valueOf(this.f243713e), Integer.valueOf(qjVar.f243713e)) && oy0.f.a(this.f243714f, qjVar.f243714f) && oy0.f.a(this.f243715g, qjVar.f243715g) && oy0.f.a(this.f243716h, qjVar.f243716h) && oy0.f.a(this.f243717i, qjVar.f243717i) && oy0.f.a(Integer.valueOf(this.f243718m), Integer.valueOf(qjVar.f243718m)) && oy0.f.a(Integer.valueOf(this.f243719n), Integer.valueOf(qjVar.f243719n)) && oy0.f.a(this.f243720o, qjVar.f243720o) && oy0.f.a(this.f243721p, qjVar.f243721p) && oy0.f.a(this.f243722q, qjVar.f243722q);
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f243723r.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(1)) {
                aVar.e(1, this.f243712d);
            }
            if (hasFieldNumber(2)) {
                aVar.e(2, this.f243713e);
            }
            if (this.f243714f != null && hasFieldNumber(31)) {
                aVar.j(31, this.f243714f);
            }
            if (this.f243715g != null && hasFieldNumber(32)) {
                aVar.j(32, this.f243715g);
            }
            if (this.f243716h != null && hasFieldNumber(33)) {
                aVar.j(33, this.f243716h);
            }
            if (this.f243717i != null && hasFieldNumber(51)) {
                aVar.j(51, this.f243717i);
            }
            if (hasFieldNumber(52)) {
                aVar.e(52, this.f243718m);
            }
            if (hasFieldNumber(53)) {
                aVar.e(53, this.f243719n);
            }
            if (this.f243720o != null && hasFieldNumber(54)) {
                aVar.j(54, this.f243720o);
            }
            if (this.f243721p != null && hasFieldNumber(55)) {
                aVar.j(55, this.f243721p);
            }
            if (this.f243722q != null && hasFieldNumber(300)) {
                aVar.j(300, this.f243722q);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = hasFieldNumber(1) ? 0 + gl5.a.e(1, this.f243712d) : 0;
            if (hasFieldNumber(2)) {
                iE += gl5.a.e(2, this.f243713e);
            }
            if (this.f243714f != null && hasFieldNumber(31)) {
                iE += gl5.a.j(31, this.f243714f);
            }
            if (this.f243715g != null && hasFieldNumber(32)) {
                iE += gl5.a.j(32, this.f243715g);
            }
            if (this.f243716h != null && hasFieldNumber(33)) {
                iE += gl5.a.j(33, this.f243716h);
            }
            if (this.f243717i != null && hasFieldNumber(51)) {
                iE += gl5.a.j(51, this.f243717i);
            }
            if (hasFieldNumber(52)) {
                iE += gl5.a.e(52, this.f243718m);
            }
            if (hasFieldNumber(53)) {
                iE += gl5.a.e(53, this.f243719n);
            }
            if (this.f243720o != null && hasFieldNumber(54)) {
                iE += gl5.a.j(54, this.f243720o);
            }
            if (this.f243721p != null && hasFieldNumber(55)) {
                iE += gl5.a.j(55, this.f243721p);
            }
            return (this.f243722q == null || !hasFieldNumber(300)) ? iE : iE + gl5.a.j(300, this.f243722q);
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
        ArrayMap arrayMap = this.f243723r;
        if (iIntValue == 1) {
            this.f243712d = aVar3.g(iIntValue);
            arrayMap.put(1, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 2) {
            this.f243713e = aVar3.g(iIntValue);
            arrayMap.put(2, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 300) {
            this.f243722q = aVar3.k(iIntValue);
            arrayMap.put(300, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 31:
                this.f243714f = aVar3.k(iIntValue);
                arrayMap.put(31, Boolean.TRUE);
                return 0;
            case 32:
                this.f243715g = aVar3.k(iIntValue);
                arrayMap.put(32, Boolean.TRUE);
                return 0;
            case 33:
                this.f243716h = aVar3.k(iIntValue);
                arrayMap.put(33, Boolean.TRUE);
                return 0;
            default:
                switch (iIntValue) {
                    case 51:
                        this.f243717i = aVar3.k(iIntValue);
                        arrayMap.put(51, Boolean.TRUE);
                        return 0;
                    case 52:
                        this.f243718m = aVar3.g(iIntValue);
                        arrayMap.put(52, Boolean.TRUE);
                        return 0;
                    case 53:
                        this.f243719n = aVar3.g(iIntValue);
                        arrayMap.put(53, Boolean.TRUE);
                        return 0;
                    case 54:
                        this.f243720o = aVar3.k(iIntValue);
                        arrayMap.put(54, Boolean.TRUE);
                        return 0;
                    case 55:
                        this.f243721p = aVar3.k(iIntValue);
                        arrayMap.put(55, Boolean.TRUE);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
