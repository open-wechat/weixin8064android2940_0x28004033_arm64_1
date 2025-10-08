package gf5;

/* loaded from: classes2.dex */
public class wx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245930d;

    /* renamed from: e, reason: collision with root package name */
    public String f245931e;

    /* renamed from: f, reason: collision with root package name */
    public String f245932f;

    /* renamed from: g, reason: collision with root package name */
    public String f245933g;

    /* renamed from: h, reason: collision with root package name */
    public int f245934h;

    /* renamed from: i, reason: collision with root package name */
    public int f245935i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f245936m = new boolean[7];

    static {
        new wx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wx parseFrom(byte[] bArr) {
        return (wx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wx)) {
            return false;
        }
        wx wxVar = (wx) fVar;
        return oy0.f.a(this.f245930d, wxVar.f245930d) && oy0.f.a(this.f245931e, wxVar.f245931e) && oy0.f.a(this.f245932f, wxVar.f245932f) && oy0.f.a(this.f245933g, wxVar.f245933g) && oy0.f.a(Integer.valueOf(this.f245934h), Integer.valueOf(wxVar.f245934h)) && oy0.f.a(Integer.valueOf(this.f245935i), Integer.valueOf(wxVar.f245935i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f245936m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245930d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245931e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f245932f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f245933g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245934h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245935i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f245930d;
            if (str5 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f245931e;
            if (str6 != null && zArr[2]) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f245932f;
            if (str7 != null && zArr[3]) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f245933g;
            if (str8 != null && zArr[4]) {
                iE += gl5.a.j(4, str8);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f245934h);
            }
            return zArr[6] ? iE + gl5.a.e(6, this.f245935i) : iE;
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
        switch (iIntValue) {
            case 1:
                this.f245930d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245931e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245932f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245933g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245934h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245935i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
