package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f245803d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245804e;

    /* renamed from: f, reason: collision with root package name */
    public int f245805f;

    /* renamed from: g, reason: collision with root package name */
    public int f245806g;

    /* renamed from: h, reason: collision with root package name */
    public long f245807h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f245808i;

    /* renamed from: m, reason: collision with root package name */
    public int f245809m;

    /* renamed from: n, reason: collision with root package name */
    public va0 f245810n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f245811o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f245812p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f245813q = new boolean[11];

    static {
        new wc0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wc0 parseFrom(byte[] bArr) {
        return (wc0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wc0)) {
            return false;
        }
        wc0 wc0Var = (wc0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f245803d), Boolean.valueOf(wc0Var.f245803d)) && oy0.f.a(Boolean.valueOf(this.f245804e), Boolean.valueOf(wc0Var.f245804e)) && oy0.f.a(Integer.valueOf(this.f245805f), Integer.valueOf(wc0Var.f245805f)) && oy0.f.a(Integer.valueOf(this.f245806g), Integer.valueOf(wc0Var.f245806g)) && oy0.f.a(Long.valueOf(this.f245807h), Long.valueOf(wc0Var.f245807h)) && oy0.f.a(Boolean.valueOf(this.f245808i), Boolean.valueOf(wc0Var.f245808i)) && oy0.f.a(Integer.valueOf(this.f245809m), Integer.valueOf(wc0Var.f245809m)) && oy0.f.a(this.f245810n, wc0Var.f245810n) && oy0.f.a(Boolean.valueOf(this.f245811o), Boolean.valueOf(wc0Var.f245811o)) && oy0.f.a(Boolean.valueOf(this.f245812p), Boolean.valueOf(wc0Var.f245812p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245813q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f245803d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f245804e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245805f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245806g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f245807h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f245808i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245809m);
            }
            va0 va0Var = this.f245810n;
            if (va0Var != null && zArr[8]) {
                aVar.i(8, va0Var.computeSize());
                this.f245810n.writeFields(aVar);
            }
            if (zArr[9]) {
                aVar.a(9, this.f245811o);
            }
            if (zArr[10]) {
                aVar.a(10, this.f245812p);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f245803d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f245804e);
            }
            if (zArr[3]) {
                iA += gl5.a.e(3, this.f245805f);
            }
            if (zArr[4]) {
                iA += gl5.a.e(4, this.f245806g);
            }
            if (zArr[5]) {
                iA += gl5.a.h(5, this.f245807h);
            }
            if (zArr[6]) {
                iA += gl5.a.a(6, this.f245808i);
            }
            if (zArr[7]) {
                iA += gl5.a.e(7, this.f245809m);
            }
            va0 va0Var2 = this.f245810n;
            if (va0Var2 != null && zArr[8]) {
                iA += gl5.a.i(8, va0Var2.computeSize());
            }
            if (zArr[9]) {
                iA += gl5.a.a(9, this.f245811o);
            }
            return zArr[10] ? iA + gl5.a.a(10, this.f245812p) : iA;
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
        switch (iIntValue) {
            case 1:
                this.f245803d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245804e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245805f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245806g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245807h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245808i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245809m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    va0 va0Var3 = new va0();
                    if (bArr != null && bArr.length > 0) {
                        va0Var3.parseFrom(bArr);
                    }
                    this.f245810n = va0Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f245811o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245812p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
