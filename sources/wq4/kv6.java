package wq4;

/* loaded from: classes4.dex */
public class kv6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403503d;

    /* renamed from: e, reason: collision with root package name */
    public String f403504e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kv6)) {
            return false;
        }
        kv6 kv6Var = (kv6) fVar;
        return oy0.f.a(Integer.valueOf(this.f403503d), Integer.valueOf(kv6Var.f403503d)) && oy0.f.a(this.f403504e, kv6Var.f403504e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403503d);
            String str = this.f403504e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403503d) + 0;
            String str2 = this.f403504e;
            return str2 != null ? iE + gl5.a.j(2, str2) : iE;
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
        kv6 kv6Var = (kv6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kv6Var.f403503d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        kv6Var.f403504e = aVar3.k(iIntValue);
        return 0;
    }
}
