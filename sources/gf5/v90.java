package gf5;

/* loaded from: classes4.dex */
public class v90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245337d;

    /* renamed from: e, reason: collision with root package name */
    public String f245338e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f245339f = new boolean[3];

    static {
        new v90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v90 parseFrom(byte[] bArr) {
        return (v90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v90)) {
            return false;
        }
        v90 v90Var = (v90) fVar;
        return oy0.f.a(this.f245337d, v90Var.f245337d) && oy0.f.a(this.f245338e, v90Var.f245338e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245339f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245337d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245338e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f245337d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f245338e;
            return (str4 == null || !zArr[2]) ? iJ : iJ + gl5.a.j(2, str4);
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
            this.f245337d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f245338e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
