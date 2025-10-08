package gf5;

/* loaded from: classes2.dex */
public class dv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239414d;

    /* renamed from: e, reason: collision with root package name */
    public String f239415e;

    /* renamed from: f, reason: collision with root package name */
    public String f239416f;

    /* renamed from: g, reason: collision with root package name */
    public String f239417g;

    /* renamed from: h, reason: collision with root package name */
    public String f239418h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239419i = new boolean[6];

    static {
        new dv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dv parseFrom(byte[] bArr) {
        return (dv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dv)) {
            return false;
        }
        dv dvVar = (dv) fVar;
        return oy0.f.a(this.f239414d, dvVar.f239414d) && oy0.f.a(this.f239415e, dvVar.f239415e) && oy0.f.a(this.f239416f, dvVar.f239416f) && oy0.f.a(this.f239417g, dvVar.f239417g) && oy0.f.a(this.f239418h, dvVar.f239418h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239419i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239414d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239415e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239416f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239417g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f239418h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f239414d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f239415e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f239416f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f239417g;
            if (str9 != null && zArr[4]) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f239418h;
            return (str10 == null || !zArr[5]) ? iJ : iJ + gl5.a.j(5, str10);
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
            this.f239414d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239415e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239416f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239417g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f239418h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
