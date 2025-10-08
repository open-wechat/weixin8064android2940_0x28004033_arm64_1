package wq4;

/* loaded from: classes10.dex */
public class dj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397379d;

    /* renamed from: e, reason: collision with root package name */
    public int f397380e;

    /* renamed from: f, reason: collision with root package name */
    public String f397381f;

    /* renamed from: g, reason: collision with root package name */
    public String f397382g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dj)) {
            return false;
        }
        dj djVar = (dj) fVar;
        return oy0.f.a(Integer.valueOf(this.f397379d), Integer.valueOf(djVar.f397379d)) && oy0.f.a(Integer.valueOf(this.f397380e), Integer.valueOf(djVar.f397380e)) && oy0.f.a(this.f397381f, djVar.f397381f) && oy0.f.a(this.f397382g, djVar.f397382g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397379d);
            aVar.e(2, this.f397380e);
            String str = this.f397381f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f397382g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397379d) + 0 + gl5.a.e(2, this.f397380e);
            String str3 = this.f397381f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f397382g;
            return str4 != null ? iE + gl5.a.j(4, str4) : iE;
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
        dj djVar = (dj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            djVar.f397379d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            djVar.f397380e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            djVar.f397381f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        djVar.f397382g = aVar3.k(iIntValue);
        return 0;
    }
}
