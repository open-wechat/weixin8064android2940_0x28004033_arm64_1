package gf5;

/* loaded from: classes2.dex */
public class rg extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244003d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244004e;

    /* renamed from: f, reason: collision with root package name */
    public int f244005f;

    /* renamed from: g, reason: collision with root package name */
    public String f244006g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244007h = new boolean[5];

    static {
        new rg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rg parseFrom(byte[] bArr) {
        return (rg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rg)) {
            return false;
        }
        rg rgVar = (rg) fVar;
        return oy0.f.a(Integer.valueOf(this.f244003d), Integer.valueOf(rgVar.f244003d)) && oy0.f.a(this.f244004e, rgVar.f244004e) && oy0.f.a(Integer.valueOf(this.f244005f), Integer.valueOf(rgVar.f244005f)) && oy0.f.a(this.f244006g, rgVar.f244006g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244007h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244003d);
            }
            com.tencent.mm.protobuf.g gVar = this.f244004e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244005f);
            }
            String str = this.f244006g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244003d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f244004e;
            if (gVar2 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f244005f);
            }
            String str2 = this.f244006g;
            return (str2 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str2);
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
            this.f244003d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244004e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244005f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244006g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
