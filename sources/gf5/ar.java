package gf5;

/* loaded from: classes8.dex */
public class ar extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public iq f238368d;

    /* renamed from: e, reason: collision with root package name */
    public iq f238369e;

    /* renamed from: f, reason: collision with root package name */
    public iq f238370f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238371g = new boolean[4];

    static {
        new ar();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ar parseFrom(byte[] bArr) {
        return (ar) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ar)) {
            return false;
        }
        ar arVar = (ar) fVar;
        return oy0.f.a(this.f238368d, arVar.f238368d) && oy0.f.a(this.f238369e, arVar.f238369e) && oy0.f.a(this.f238370f, arVar.f238370f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ar();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238371g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            iq iqVar = this.f238368d;
            if (iqVar != null && zArr[1]) {
                aVar.e(1, iqVar.f241087d);
            }
            iq iqVar2 = this.f238369e;
            if (iqVar2 != null && zArr[2]) {
                aVar.e(2, iqVar2.f241087d);
            }
            iq iqVar3 = this.f238370f;
            if (iqVar3 != null && zArr[3]) {
                aVar.e(3, iqVar3.f241087d);
            }
            return 0;
        }
        if (i16 == 1) {
            iq iqVar4 = this.f238368d;
            if (iqVar4 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, iqVar4.f241087d);
            }
            iq iqVar5 = this.f238369e;
            if (iqVar5 != null && zArr[2]) {
                iE += gl5.a.e(2, iqVar5.f241087d);
            }
            iq iqVar6 = this.f238370f;
            return (iqVar6 == null || !zArr[3]) ? iE : iE + gl5.a.e(3, iqVar6.f241087d);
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
            this.f238368d = iq.a(aVar3.g(iIntValue));
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238369e = iq.a(aVar3.g(iIntValue));
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f238370f = iq.a(aVar3.g(iIntValue));
        zArr[3] = true;
        return 0;
    }
}
