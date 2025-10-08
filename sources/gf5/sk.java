package gf5;

/* loaded from: classes2.dex */
public class sk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244301d;

    /* renamed from: e, reason: collision with root package name */
    public String f244302e;

    /* renamed from: f, reason: collision with root package name */
    public int f244303f;

    /* renamed from: g, reason: collision with root package name */
    public String f244304g;

    /* renamed from: h, reason: collision with root package name */
    public String f244305h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244306i = new boolean[6];

    static {
        new sk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sk parseFrom(byte[] bArr) {
        return (sk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sk)) {
            return false;
        }
        sk skVar = (sk) fVar;
        return oy0.f.a(this.f244301d, skVar.f244301d) && oy0.f.a(this.f244302e, skVar.f244302e) && oy0.f.a(Integer.valueOf(this.f244303f), Integer.valueOf(skVar.f244303f)) && oy0.f.a(this.f244304g, skVar.f244304g) && oy0.f.a(this.f244305h, skVar.f244305h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244306i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244301d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244302e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244303f);
            }
            String str3 = this.f244304g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f244305h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f244301d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f244302e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f244303f);
            }
            String str7 = this.f244304g;
            if (str7 != null && zArr[4]) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f244305h;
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
            this.f244301d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244302e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244303f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f244304g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f244305h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
