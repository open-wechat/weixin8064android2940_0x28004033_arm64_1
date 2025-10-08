package gf5;

/* loaded from: classes2.dex */
public class jb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f241280d;

    /* renamed from: e, reason: collision with root package name */
    public float f241281e;

    /* renamed from: f, reason: collision with root package name */
    public float f241282f;

    /* renamed from: g, reason: collision with root package name */
    public float f241283g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241284h = new boolean[5];

    static {
        new jb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jb parseFrom(byte[] bArr) {
        return (jb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jb)) {
            return false;
        }
        jb jbVar = (jb) fVar;
        return oy0.f.a(Float.valueOf(this.f241280d), Float.valueOf(jbVar.f241280d)) && oy0.f.a(Float.valueOf(this.f241281e), Float.valueOf(jbVar.f241281e)) && oy0.f.a(Float.valueOf(this.f241282f), Float.valueOf(jbVar.f241282f)) && oy0.f.a(Float.valueOf(this.f241283g), Float.valueOf(jbVar.f241283g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241284h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f241280d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f241281e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f241282f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f241283g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f241280d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f241281e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f241282f);
            }
            return zArr[4] ? iD + gl5.a.d(4, this.f241283g) : iD;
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
            this.f241280d = aVar3.f(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241281e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241282f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f241283g = aVar3.f(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
