package wq4;

/* loaded from: classes8.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400425d;

    /* renamed from: e, reason: collision with root package name */
    public String f400426e;

    /* renamed from: f, reason: collision with root package name */
    public String f400427f;

    /* renamed from: g, reason: collision with root package name */
    public String f400428g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(Integer.valueOf(this.f400425d), Integer.valueOf(hVar.f400425d)) && oy0.f.a(this.f400426e, hVar.f400426e) && oy0.f.a(this.f400427f, hVar.f400427f) && oy0.f.a(this.f400428g, hVar.f400428g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400425d);
            String str = this.f400426e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400427f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f400428g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400425d) + 0;
            String str4 = this.f400426e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f400427f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f400428g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hVar.f400425d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hVar.f400426e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hVar.f400427f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        hVar.f400428g = aVar3.k(iIntValue);
        return 0;
    }
}
