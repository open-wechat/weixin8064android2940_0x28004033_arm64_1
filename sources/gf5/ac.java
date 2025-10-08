package gf5;

/* loaded from: classes2.dex */
public class ac extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238264d;

    /* renamed from: e, reason: collision with root package name */
    public String f238265e;

    /* renamed from: f, reason: collision with root package name */
    public int f238266f;

    /* renamed from: g, reason: collision with root package name */
    public String f238267g;

    /* renamed from: h, reason: collision with root package name */
    public String f238268h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238269i = new boolean[6];

    static {
        new ac();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ac parseFrom(byte[] bArr) {
        return (ac) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ac)) {
            return false;
        }
        ac acVar = (ac) fVar;
        return oy0.f.a(this.f238264d, acVar.f238264d) && oy0.f.a(this.f238265e, acVar.f238265e) && oy0.f.a(Integer.valueOf(this.f238266f), Integer.valueOf(acVar.f238266f)) && oy0.f.a(this.f238267g, acVar.f238267g) && oy0.f.a(this.f238268h, acVar.f238268h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ac();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f238269i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238264d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238265e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238266f);
            }
            String str3 = this.f238267g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f238268h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f238264d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f238265e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f238266f);
            }
            String str7 = this.f238267g;
            if (str7 != null && zArr[4]) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f238268h;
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
            this.f238264d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238265e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238266f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f238267g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f238268h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
