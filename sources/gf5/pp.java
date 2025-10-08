package gf5;

/* loaded from: classes2.dex */
public class pp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243425d;

    /* renamed from: e, reason: collision with root package name */
    public String f243426e;

    /* renamed from: f, reason: collision with root package name */
    public int f243427f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243428g = new boolean[4];

    static {
        new pp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pp parseFrom(byte[] bArr) {
        return (pp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pp)) {
            return false;
        }
        pp ppVar = (pp) fVar;
        return oy0.f.a(Long.valueOf(this.f243425d), Long.valueOf(ppVar.f243425d)) && oy0.f.a(this.f243426e, ppVar.f243426e) && oy0.f.a(Integer.valueOf(this.f243427f), Integer.valueOf(ppVar.f243427f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243428g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243425d);
            }
            String str = this.f243426e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243427f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243425d) : 0;
            String str2 = this.f243426e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            return zArr[3] ? iH + gl5.a.e(3, this.f243427f) : iH;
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
            this.f243425d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243426e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243427f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
