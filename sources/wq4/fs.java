package wq4;

/* loaded from: classes8.dex */
public class fs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399341d;

    /* renamed from: e, reason: collision with root package name */
    public long f399342e;

    /* renamed from: f, reason: collision with root package name */
    public int f399343f;

    /* renamed from: g, reason: collision with root package name */
    public int f399344g;

    /* renamed from: h, reason: collision with root package name */
    public int f399345h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fs)) {
            return false;
        }
        fs fsVar = (fs) fVar;
        return oy0.f.a(this.f399341d, fsVar.f399341d) && oy0.f.a(Long.valueOf(this.f399342e), Long.valueOf(fsVar.f399342e)) && oy0.f.a(Integer.valueOf(this.f399343f), Integer.valueOf(fsVar.f399343f)) && oy0.f.a(Integer.valueOf(this.f399344g), Integer.valueOf(fsVar.f399344g)) && oy0.f.a(Integer.valueOf(this.f399345h), Integer.valueOf(fsVar.f399345h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399341d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f399342e);
            aVar.e(3, this.f399343f);
            aVar.e(4, this.f399344g);
            aVar.e(5, this.f399345h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f399341d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f399342e) + gl5.a.e(3, this.f399343f) + gl5.a.e(4, this.f399344g) + gl5.a.e(5, this.f399345h);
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
        fs fsVar = (fs) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fsVar.f399341d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fsVar.f399342e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fsVar.f399343f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fsVar.f399344g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        fsVar.f399345h = aVar3.g(iIntValue);
        return 0;
    }
}
