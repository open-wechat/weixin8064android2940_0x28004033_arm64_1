package gf5;

/* loaded from: classes10.dex */
public class z90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246608d;

    /* renamed from: e, reason: collision with root package name */
    public String f246609e;

    /* renamed from: f, reason: collision with root package name */
    public String f246610f;

    /* renamed from: g, reason: collision with root package name */
    public double f246611g;

    /* renamed from: h, reason: collision with root package name */
    public double f246612h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246613i = new boolean[6];

    static {
        new z90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z90 parseFrom(byte[] bArr) {
        return (z90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z90)) {
            return false;
        }
        z90 z90Var = (z90) fVar;
        return oy0.f.a(this.f246608d, z90Var.f246608d) && oy0.f.a(this.f246609e, z90Var.f246609e) && oy0.f.a(this.f246610f, z90Var.f246610f) && oy0.f.a(Double.valueOf(this.f246611g), Double.valueOf(z90Var.f246611g)) && oy0.f.a(Double.valueOf(this.f246612h), Double.valueOf(z90Var.f246612h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iC = 0;
        boolean[] zArr = this.f246613i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246608d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246609e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f246610f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.c(4, this.f246611g);
            }
            if (zArr[5]) {
                aVar.c(5, this.f246612h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f246608d;
            if (str4 != null && zArr[1]) {
                iC = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f246609e;
            if (str5 != null && zArr[2]) {
                iC += gl5.a.j(2, str5);
            }
            String str6 = this.f246610f;
            if (str6 != null && zArr[3]) {
                iC += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iC += gl5.a.c(4, this.f246611g);
            }
            return zArr[5] ? iC + gl5.a.c(5, this.f246612h) : iC;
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
            this.f246608d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246609e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246610f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f246611g = aVar3.e(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f246612h = aVar3.e(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
