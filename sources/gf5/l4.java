package gf5;

/* loaded from: classes8.dex */
public class l4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241854d;

    /* renamed from: e, reason: collision with root package name */
    public long f241855e;

    /* renamed from: f, reason: collision with root package name */
    public String f241856f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241857g = new boolean[4];

    static {
        new l4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l4 parseFrom(byte[] bArr) {
        return (l4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l4)) {
            return false;
        }
        l4 l4Var = (l4) fVar;
        return oy0.f.a(this.f241854d, l4Var.f241854d) && oy0.f.a(Long.valueOf(this.f241855e), Long.valueOf(l4Var.f241855e)) && oy0.f.a(this.f241856f, l4Var.f241856f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241857g;
        int iH = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241854d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f241855e);
            }
            String str2 = this.f241856f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f241854d;
            if (str3 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f241855e);
            }
            String str4 = this.f241856f;
            return (str4 == null || !zArr[3]) ? iH : iH + gl5.a.j(3, str4);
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
            this.f241854d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241855e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241856f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
