package gf5;

/* loaded from: classes7.dex */
public class v5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245254d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f245255e;

    /* renamed from: f, reason: collision with root package name */
    public String f245256f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f245257g = new boolean[4];

    static {
        new v5();
    }

    public com.tencent.mm.protobuf.g b() {
        return this.f245257g[2] ? this.f245255e : com.tencent.mm.protobuf.g.f181695b;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public v5 parseFrom(byte[] bArr) {
        return (v5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v5)) {
            return false;
        }
        v5 v5Var = (v5) fVar;
        return oy0.f.a(this.f245254d, v5Var.f245254d) && oy0.f.a(this.f245255e, v5Var.f245255e) && oy0.f.a(this.f245256f, v5Var.f245256f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245257g;
        int iB = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245254d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f245255e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            String str2 = this.f245256f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f245254d;
            if (str3 != null && zArr[1]) {
                iB = 0 + gl5.a.j(1, str3);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245255e;
            if (gVar2 != null && zArr[2]) {
                iB += gl5.a.b(2, gVar2);
            }
            String str4 = this.f245256f;
            return (str4 == null || !zArr[3]) ? iB : iB + gl5.a.j(3, str4);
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
            this.f245254d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245255e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f245256f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
