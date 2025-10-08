package gf5;

/* loaded from: classes2.dex */
public class hn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240760d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f240761e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f240762f;

    /* renamed from: g, reason: collision with root package name */
    public float f240763g;

    /* renamed from: h, reason: collision with root package name */
    public float f240764h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f240765i = new boolean[6];

    static {
        new hn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hn parseFrom(byte[] bArr) {
        return (hn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hn)) {
            return false;
        }
        hn hnVar = (hn) fVar;
        return oy0.f.a(this.f240760d, hnVar.f240760d) && oy0.f.a(Boolean.valueOf(this.f240761e), Boolean.valueOf(hnVar.f240761e)) && oy0.f.a(Boolean.valueOf(this.f240762f), Boolean.valueOf(hnVar.f240762f)) && oy0.f.a(Float.valueOf(this.f240763g), Float.valueOf(hnVar.f240763g)) && oy0.f.a(Float.valueOf(this.f240764h), Float.valueOf(hnVar.f240764h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iD = 0;
        boolean[] zArr = this.f240765i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240760d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f240761e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f240762f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f240763g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f240764h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f240760d;
            if (str2 != null && zArr[1]) {
                iD = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iD += gl5.a.a(2, this.f240761e);
            }
            if (zArr[3]) {
                iD += gl5.a.a(3, this.f240762f);
            }
            if (zArr[4]) {
                iD += gl5.a.d(4, this.f240763g);
            }
            return zArr[5] ? iD + gl5.a.d(5, this.f240764h) : iD;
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
            this.f240760d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240761e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240762f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f240763g = aVar3.f(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f240764h = aVar3.f(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
