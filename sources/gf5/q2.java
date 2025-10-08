package gf5;

/* loaded from: classes2.dex */
public class q2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243526d;

    /* renamed from: e, reason: collision with root package name */
    public String f243527e;

    /* renamed from: f, reason: collision with root package name */
    public String f243528f;

    /* renamed from: g, reason: collision with root package name */
    public String f243529g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243530h = new boolean[5];

    static {
        new q2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q2 parseFrom(byte[] bArr) {
        return (q2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) fVar;
        return oy0.f.a(this.f243526d, q2Var.f243526d) && oy0.f.a(this.f243527e, q2Var.f243527e) && oy0.f.a(this.f243528f, q2Var.f243528f) && oy0.f.a(this.f243529g, q2Var.f243529g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f243530h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243526d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243527e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f243528f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f243529g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f243526d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f243527e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f243528f;
            if (str7 != null && zArr[3]) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f243529g;
            return (str8 == null || !zArr[4]) ? iJ : iJ + gl5.a.j(4, str8);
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
            this.f243526d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243527e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243528f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243529g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
