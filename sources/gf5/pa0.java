package gf5;

/* loaded from: classes2.dex */
public class pa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243326d;

    /* renamed from: e, reason: collision with root package name */
    public String f243327e;

    /* renamed from: f, reason: collision with root package name */
    public String f243328f;

    /* renamed from: g, reason: collision with root package name */
    public long f243329g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243330h = new boolean[5];

    static {
        new pa0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pa0 parseFrom(byte[] bArr) {
        return (pa0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pa0)) {
            return false;
        }
        pa0 pa0Var = (pa0) fVar;
        return oy0.f.a(Long.valueOf(this.f243326d), Long.valueOf(pa0Var.f243326d)) && oy0.f.a(this.f243327e, pa0Var.f243327e) && oy0.f.a(this.f243328f, pa0Var.f243328f) && oy0.f.a(Long.valueOf(this.f243329g), Long.valueOf(pa0Var.f243329g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243330h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243326d);
            }
            String str = this.f243327e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f243328f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.h(4, this.f243329g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243326d) : 0;
            String str3 = this.f243327e;
            if (str3 != null && zArr[2]) {
                iH += gl5.a.j(2, str3);
            }
            String str4 = this.f243328f;
            if (str4 != null && zArr[3]) {
                iH += gl5.a.j(3, str4);
            }
            return zArr[4] ? iH + gl5.a.h(4, this.f243329g) : iH;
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
            this.f243326d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243327e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243328f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243329g = aVar3.i(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
