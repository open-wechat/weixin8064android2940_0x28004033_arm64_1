package gf5;

/* loaded from: classes2.dex */
public class az extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238421d;

    /* renamed from: e, reason: collision with root package name */
    public int f238422e;

    /* renamed from: f, reason: collision with root package name */
    public int f238423f;

    /* renamed from: g, reason: collision with root package name */
    public String f238424g;

    /* renamed from: h, reason: collision with root package name */
    public String f238425h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238426i = new boolean[6];

    static {
        new az();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public az parseFrom(byte[] bArr) {
        return (az) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof az)) {
            return false;
        }
        az azVar = (az) fVar;
        return oy0.f.a(Integer.valueOf(this.f238421d), Integer.valueOf(azVar.f238421d)) && oy0.f.a(Integer.valueOf(this.f238422e), Integer.valueOf(azVar.f238422e)) && oy0.f.a(Integer.valueOf(this.f238423f), Integer.valueOf(azVar.f238423f)) && oy0.f.a(this.f238424g, azVar.f238424g) && oy0.f.a(this.f238425h, azVar.f238425h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new az();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238426i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238421d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238422e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238423f);
            }
            String str = this.f238424g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f238425h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238421d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238422e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f238423f);
            }
            String str3 = this.f238424g;
            if (str3 != null && zArr[4]) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f238425h;
            return (str4 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str4);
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
            this.f238421d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238422e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238423f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f238424g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f238425h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
