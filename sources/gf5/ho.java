package gf5;

/* loaded from: classes2.dex */
public class ho extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240766d;

    /* renamed from: e, reason: collision with root package name */
    public String f240767e;

    /* renamed from: f, reason: collision with root package name */
    public int f240768f;

    /* renamed from: g, reason: collision with root package name */
    public String f240769g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240770h = new boolean[5];

    static {
        new ho();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ho parseFrom(byte[] bArr) {
        return (ho) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ho)) {
            return false;
        }
        ho hoVar = (ho) fVar;
        return oy0.f.a(this.f240766d, hoVar.f240766d) && oy0.f.a(this.f240767e, hoVar.f240767e) && oy0.f.a(Integer.valueOf(this.f240768f), Integer.valueOf(hoVar.f240768f)) && oy0.f.a(this.f240769g, hoVar.f240769g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ho();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240770h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240766d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240767e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240768f);
            }
            String str3 = this.f240769g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f240766d;
            if (str4 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f240767e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f240768f);
            }
            String str6 = this.f240769g;
            return (str6 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str6);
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
            this.f240766d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240767e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240768f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f240769g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
