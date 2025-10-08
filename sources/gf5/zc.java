package gf5;

/* loaded from: classes2.dex */
public class zc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246630d;

    /* renamed from: e, reason: collision with root package name */
    public long f246631e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f246632f = new boolean[3];

    static {
        new zc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zc parseFrom(byte[] bArr) {
        return (zc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zc)) {
            return false;
        }
        zc zcVar = (zc) fVar;
        return oy0.f.a(Integer.valueOf(this.f246630d), Integer.valueOf(zcVar.f246630d)) && oy0.f.a(Long.valueOf(this.f246631e), Long.valueOf(zcVar.f246631e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246632f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246630d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f246631e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246630d) : 0;
            return zArr[2] ? iE + gl5.a.h(2, this.f246631e) : iE;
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
            this.f246630d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f246631e = aVar3.i(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
