package gf5;

/* loaded from: classes2.dex */
public class ok extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243093d;

    /* renamed from: e, reason: collision with root package name */
    public String f243094e;

    /* renamed from: f, reason: collision with root package name */
    public int f243095f;

    /* renamed from: g, reason: collision with root package name */
    public String f243096g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243097h = new boolean[5];

    static {
        new ok();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ok parseFrom(byte[] bArr) {
        return (ok) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ok)) {
            return false;
        }
        ok okVar = (ok) fVar;
        return oy0.f.a(this.f243093d, okVar.f243093d) && oy0.f.a(this.f243094e, okVar.f243094e) && oy0.f.a(Integer.valueOf(this.f243095f), Integer.valueOf(okVar.f243095f)) && oy0.f.a(this.f243096g, okVar.f243096g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ok();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f243097h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243093d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243094e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243095f);
            }
            String str3 = this.f243096g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f243093d;
            if (str4 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f243094e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243095f);
            }
            String str6 = this.f243096g;
            return (str6 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str6);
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
            this.f243093d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243094e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243095f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243096g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
