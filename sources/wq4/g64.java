package wq4;

/* loaded from: classes4.dex */
public class g64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399657d;

    /* renamed from: e, reason: collision with root package name */
    public int f399658e;

    public g64 b(String str) {
        this.f399657d = str;
        return this;
    }

    public g64 c(int i16) {
        this.f399658e = i16;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g64)) {
            return false;
        }
        g64 g64Var = (g64) fVar;
        return oy0.f.a(this.f399657d, g64Var.f399657d) && oy0.f.a(Integer.valueOf(this.f399658e), Integer.valueOf(g64Var.f399658e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399657d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399658e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f399657d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f399658e);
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
        g64 g64Var = (g64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            g64Var.f399657d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        g64Var.f399658e = aVar3.g(iIntValue);
        return 0;
    }
}
