package gf5;

/* loaded from: classes4.dex */
public class v6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f245262d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245263e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f245264f = false;

    static {
        new v6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v6 parseFrom(byte[] bArr) {
        return (v6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v6)) {
            return false;
        }
        v6 v6Var = (v6) fVar;
        return oy0.f.a(Boolean.valueOf(this.f245262d), Boolean.valueOf(v6Var.f245262d)) && oy0.f.a(Boolean.valueOf(this.f245263e), Boolean.valueOf(v6Var.f245263e)) && oy0.f.a(Boolean.valueOf(this.f245264f), Boolean.valueOf(v6Var.f245264f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f245262d);
            aVar.a(2, this.f245263e);
            aVar.a(3, this.f245264f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f245262d) + 0 + gl5.a.a(2, this.f245263e) + gl5.a.a(3, this.f245264f);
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
            this.f245262d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f245263e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f245264f = aVar3.c(iIntValue);
        return 0;
    }
}
