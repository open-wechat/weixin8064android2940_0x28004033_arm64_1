package gf5;

import android.util.ArrayMap;

/* loaded from: classes9.dex */
public class vz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245637d;

    /* renamed from: e, reason: collision with root package name */
    public int f245638e;

    /* renamed from: f, reason: collision with root package name */
    public String f245639f;

    /* renamed from: g, reason: collision with root package name */
    public String f245640g;

    /* renamed from: h, reason: collision with root package name */
    public String f245641h;

    /* renamed from: i, reason: collision with root package name */
    public String f245642i;

    /* renamed from: m, reason: collision with root package name */
    public String f245643m;

    /* renamed from: n, reason: collision with root package name */
    public long f245644n;

    /* renamed from: o, reason: collision with root package name */
    public long f245645o;

    /* renamed from: p, reason: collision with root package name */
    public long f245646p;

    /* renamed from: q, reason: collision with root package name */
    public long f245647q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayMap f245648r = new ArrayMap();

    static {
        new vz();
    }

    public String b() {
        return hasFieldNumber(5) ? this.f245641h : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public vz parseFrom(byte[] bArr) {
        return (vz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vz)) {
            return false;
        }
        vz vzVar = (vz) fVar;
        return oy0.f.a(this.f245637d, vzVar.f245637d) && oy0.f.a(Integer.valueOf(this.f245638e), Integer.valueOf(vzVar.f245638e)) && oy0.f.a(this.f245639f, vzVar.f245639f) && oy0.f.a(this.f245640g, vzVar.f245640g) && oy0.f.a(this.f245641h, vzVar.f245641h) && oy0.f.a(this.f245642i, vzVar.f245642i) && oy0.f.a(this.f245643m, vzVar.f245643m) && oy0.f.a(Long.valueOf(this.f245644n), Long.valueOf(vzVar.f245644n)) && oy0.f.a(Long.valueOf(this.f245645o), Long.valueOf(vzVar.f245645o)) && oy0.f.a(Long.valueOf(this.f245646p), Long.valueOf(vzVar.f245646p)) && oy0.f.a(Long.valueOf(this.f245647q), Long.valueOf(vzVar.f245647q));
    }

    public String getFilePath() {
        return hasFieldNumber(1) ? this.f245637d : "";
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f245648r.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.f245637d != null && hasFieldNumber(1)) {
                aVar.j(1, this.f245637d);
            }
            if (hasFieldNumber(2)) {
                aVar.e(2, this.f245638e);
            }
            if (this.f245639f != null && hasFieldNumber(3)) {
                aVar.j(3, this.f245639f);
            }
            if (this.f245640g != null && hasFieldNumber(4)) {
                aVar.j(4, this.f245640g);
            }
            if (this.f245641h != null && hasFieldNumber(5)) {
                aVar.j(5, this.f245641h);
            }
            if (this.f245642i != null && hasFieldNumber(10)) {
                aVar.j(10, this.f245642i);
            }
            if (this.f245643m != null && hasFieldNumber(100)) {
                aVar.j(100, this.f245643m);
            }
            if (hasFieldNumber(101)) {
                aVar.h(101, this.f245644n);
            }
            if (hasFieldNumber(102)) {
                aVar.h(102, this.f245645o);
            }
            if (hasFieldNumber(200)) {
                aVar.h(200, this.f245646p);
            }
            if (hasFieldNumber(201)) {
                aVar.h(201, this.f245647q);
            }
            return 0;
        }
        if (i16 == 1) {
            if (this.f245637d != null && hasFieldNumber(1)) {
                iH = 0 + gl5.a.j(1, this.f245637d);
            }
            if (hasFieldNumber(2)) {
                iH += gl5.a.e(2, this.f245638e);
            }
            if (this.f245639f != null && hasFieldNumber(3)) {
                iH += gl5.a.j(3, this.f245639f);
            }
            if (this.f245640g != null && hasFieldNumber(4)) {
                iH += gl5.a.j(4, this.f245640g);
            }
            if (this.f245641h != null && hasFieldNumber(5)) {
                iH += gl5.a.j(5, this.f245641h);
            }
            if (this.f245642i != null && hasFieldNumber(10)) {
                iH += gl5.a.j(10, this.f245642i);
            }
            if (this.f245643m != null && hasFieldNumber(100)) {
                iH += gl5.a.j(100, this.f245643m);
            }
            if (hasFieldNumber(101)) {
                iH += gl5.a.h(101, this.f245644n);
            }
            if (hasFieldNumber(102)) {
                iH += gl5.a.h(102, this.f245645o);
            }
            if (hasFieldNumber(200)) {
                iH += gl5.a.h(200, this.f245646p);
            }
            return hasFieldNumber(201) ? iH + gl5.a.h(201, this.f245647q) : iH;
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
        ArrayMap arrayMap = this.f245648r;
        if (iIntValue == 1) {
            this.f245637d = aVar3.k(iIntValue);
            arrayMap.put(1, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 2) {
            this.f245638e = aVar3.g(iIntValue);
            arrayMap.put(2, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 3) {
            this.f245639f = aVar3.k(iIntValue);
            arrayMap.put(3, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 4) {
            this.f245640g = aVar3.k(iIntValue);
            arrayMap.put(4, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 5) {
            this.f245641h = aVar3.k(iIntValue);
            arrayMap.put(5, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 10) {
            this.f245642i = aVar3.k(iIntValue);
            arrayMap.put(10, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 200) {
            this.f245646p = aVar3.i(iIntValue);
            arrayMap.put(200, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 201) {
            this.f245647q = aVar3.i(iIntValue);
            arrayMap.put(201, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 100:
                this.f245643m = aVar3.k(iIntValue);
                arrayMap.put(100, Boolean.TRUE);
                return 0;
            case 101:
                this.f245644n = aVar3.i(iIntValue);
                arrayMap.put(101, Boolean.TRUE);
                return 0;
            case 102:
                this.f245645o = aVar3.i(iIntValue);
                arrayMap.put(102, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }
}
