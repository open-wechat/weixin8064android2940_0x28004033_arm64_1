package gf5;

/* loaded from: classes8.dex */
public class p6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243267d;

    /* renamed from: e, reason: collision with root package name */
    public String f243268e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f243269f = new boolean[4];

    static {
        new p6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p6 parseFrom(byte[] bArr) {
        return (p6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p6)) {
            return false;
        }
        p6 p6Var = (p6) fVar;
        return oy0.f.a(this.f243267d, p6Var.f243267d) && oy0.f.a(this.f243268e, p6Var.f243268e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243269f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243267d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f243268e;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f243267d;
            if (str3 != null && zArr[2]) {
                iJ = 0 + gl5.a.j(2, str3);
            }
            String str4 = this.f243268e;
            return (str4 == null || !zArr[3]) ? iJ : iJ + gl5.a.j(3, str4);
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
        if (iIntValue == 2) {
            this.f243267d = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243268e = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
