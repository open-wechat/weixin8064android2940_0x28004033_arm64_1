package gf5;

/* loaded from: classes4.dex */
public class c8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238836d;

    /* renamed from: e, reason: collision with root package name */
    public String f238837e;

    /* renamed from: f, reason: collision with root package name */
    public String f238838f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238839g = new boolean[4];

    static {
        new c8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c8 parseFrom(byte[] bArr) {
        return (c8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c8)) {
            return false;
        }
        c8 c8Var = (c8) fVar;
        return oy0.f.a(Integer.valueOf(this.f238836d), Integer.valueOf(c8Var.f238836d)) && oy0.f.a(this.f238837e, c8Var.f238837e) && oy0.f.a(this.f238838f, c8Var.f238838f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238839g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238836d);
            }
            String str = this.f238837e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f238838f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238836d) : 0;
            String str3 = this.f238837e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f238838f;
            return (str4 == null || !zArr[3]) ? iE : iE + gl5.a.j(3, str4);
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
            this.f238836d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238837e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f238838f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
