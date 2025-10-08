package gf5;

/* loaded from: classes2.dex */
public class i70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240908d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f240909e;

    /* renamed from: f, reason: collision with root package name */
    public float f240910f;

    /* renamed from: g, reason: collision with root package name */
    public float f240911g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240912h = new boolean[5];

    static {
        new i70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i70 parseFrom(byte[] bArr) {
        return (i70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i70)) {
            return false;
        }
        i70 i70Var = (i70) fVar;
        return oy0.f.a(this.f240908d, i70Var.f240908d) && oy0.f.a(Boolean.valueOf(this.f240909e), Boolean.valueOf(i70Var.f240909e)) && oy0.f.a(Float.valueOf(this.f240910f), Float.valueOf(i70Var.f240910f)) && oy0.f.a(Float.valueOf(this.f240911g), Float.valueOf(i70Var.f240911g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iD = 0;
        boolean[] zArr = this.f240912h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240908d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f240909e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f240910f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f240911g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f240908d;
            if (str2 != null && zArr[1]) {
                iD = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iD += gl5.a.a(2, this.f240909e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f240910f);
            }
            return zArr[4] ? iD + gl5.a.d(4, this.f240911g) : iD;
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
            this.f240908d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240909e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240910f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f240911g = aVar3.f(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
