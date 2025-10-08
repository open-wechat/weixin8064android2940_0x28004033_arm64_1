package gf5;

/* loaded from: classes2.dex */
public class dd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239301d;

    /* renamed from: e, reason: collision with root package name */
    public String f239302e;

    /* renamed from: f, reason: collision with root package name */
    public long f239303f;

    /* renamed from: g, reason: collision with root package name */
    public long f239304g;

    /* renamed from: h, reason: collision with root package name */
    public String f239305h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239306i = new boolean[6];

    static {
        new dd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dd parseFrom(byte[] bArr) {
        return (dd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dd)) {
            return false;
        }
        dd ddVar = (dd) fVar;
        return oy0.f.a(this.f239301d, ddVar.f239301d) && oy0.f.a(this.f239302e, ddVar.f239302e) && oy0.f.a(Long.valueOf(this.f239303f), Long.valueOf(ddVar.f239303f)) && oy0.f.a(Long.valueOf(this.f239304g), Long.valueOf(ddVar.f239304g)) && oy0.f.a(this.f239305h, ddVar.f239305h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f239306i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239301d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239302e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.h(3, this.f239303f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f239304g);
            }
            String str3 = this.f239305h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f239301d;
            if (str4 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f239302e;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f239303f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f239304g);
            }
            String str6 = this.f239305h;
            return (str6 == null || !zArr[5]) ? iH : iH + gl5.a.j(5, str6);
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
            this.f239301d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239302e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239303f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239304g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f239305h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
