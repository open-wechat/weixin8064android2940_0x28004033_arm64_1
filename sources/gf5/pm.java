package gf5;

/* loaded from: classes2.dex */
public class pm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243396d;

    /* renamed from: e, reason: collision with root package name */
    public String f243397e;

    /* renamed from: f, reason: collision with root package name */
    public int f243398f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243399g = new boolean[4];

    static {
        new pm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pm parseFrom(byte[] bArr) {
        return (pm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pm)) {
            return false;
        }
        pm pmVar = (pm) fVar;
        return oy0.f.a(Integer.valueOf(this.f243396d), Integer.valueOf(pmVar.f243396d)) && oy0.f.a(this.f243397e, pmVar.f243397e) && oy0.f.a(Integer.valueOf(this.f243398f), Integer.valueOf(pmVar.f243398f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243399g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243396d);
            }
            String str = this.f243397e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243398f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243396d) : 0;
            String str2 = this.f243397e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f243398f) : iE;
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
            this.f243396d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243397e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243398f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
