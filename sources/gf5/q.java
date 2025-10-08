package gf5;

/* loaded from: classes4.dex */
public class q extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243504d;

    /* renamed from: e, reason: collision with root package name */
    public String f243505e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243506f;

    /* renamed from: g, reason: collision with root package name */
    public String f243507g;

    /* renamed from: h, reason: collision with root package name */
    public String f243508h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243509i = new boolean[6];

    static {
        new q();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q parseFrom(byte[] bArr) {
        return (q) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q)) {
            return false;
        }
        q qVar = (q) fVar;
        return oy0.f.a(this.f243504d, qVar.f243504d) && oy0.f.a(this.f243505e, qVar.f243505e) && oy0.f.a(this.f243506f, qVar.f243506f) && oy0.f.a(this.f243507g, qVar.f243507g) && oy0.f.a(this.f243508h, qVar.f243508h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f243509i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243504d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243505e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f243506f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            String str3 = this.f243507g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f243508h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f243504d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f243505e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243506f;
            if (gVar2 != null && zArr[3]) {
                iJ += gl5.a.b(3, gVar2);
            }
            String str7 = this.f243507g;
            if (str7 != null && zArr[4]) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f243508h;
            return (str8 == null || !zArr[5]) ? iJ : iJ + gl5.a.j(5, str8);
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
            this.f243504d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243505e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243506f = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f243507g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f243508h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
