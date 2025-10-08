package gf5;

/* loaded from: classes2.dex */
public class p90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243315d;

    /* renamed from: e, reason: collision with root package name */
    public String f243316e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f243317f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f243318g;

    /* renamed from: h, reason: collision with root package name */
    public String f243319h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243320i = new boolean[6];

    static {
        new p90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p90 parseFrom(byte[] bArr) {
        return (p90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p90)) {
            return false;
        }
        p90 p90Var = (p90) fVar;
        return oy0.f.a(this.f243315d, p90Var.f243315d) && oy0.f.a(this.f243316e, p90Var.f243316e) && oy0.f.a(Boolean.valueOf(this.f243317f), Boolean.valueOf(p90Var.f243317f)) && oy0.f.a(Boolean.valueOf(this.f243318g), Boolean.valueOf(p90Var.f243318g)) && oy0.f.a(this.f243319h, p90Var.f243319h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f243320i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243315d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243316e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.a(3, this.f243317f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f243318g);
            }
            String str3 = this.f243319h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f243315d;
            if (str4 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f243316e;
            if (str5 != null && zArr[2]) {
                iA += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f243317f);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f243318g);
            }
            String str6 = this.f243319h;
            return (str6 == null || !zArr[5]) ? iA : iA + gl5.a.j(5, str6);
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
        if (iIntValue == 1) {
            this.f243315d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243316e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243317f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f243318g = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f243319h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
