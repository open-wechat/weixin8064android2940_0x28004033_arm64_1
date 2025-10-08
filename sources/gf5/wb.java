package gf5;

/* loaded from: classes2.dex */
public class wb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245786d;

    /* renamed from: e, reason: collision with root package name */
    public String f245787e;

    /* renamed from: f, reason: collision with root package name */
    public String f245788f;

    /* renamed from: g, reason: collision with root package name */
    public kd0 f245789g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245790h = new boolean[5];

    static {
        new wb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wb parseFrom(byte[] bArr) {
        return (wb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) fVar;
        return oy0.f.a(this.f245786d, wbVar.f245786d) && oy0.f.a(this.f245787e, wbVar.f245787e) && oy0.f.a(this.f245788f, wbVar.f245788f) && oy0.f.a(this.f245789g, wbVar.f245789g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f245790h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245786d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245787e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f245788f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            kd0 kd0Var = this.f245789g;
            if (kd0Var != null && zArr[4]) {
                aVar.e(4, kd0Var.f241633d);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f245786d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f245787e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f245788f;
            if (str6 != null && zArr[3]) {
                iJ += gl5.a.j(3, str6);
            }
            kd0 kd0Var2 = this.f245789g;
            return (kd0Var2 == null || !zArr[4]) ? iJ : iJ + gl5.a.e(4, kd0Var2.f241633d);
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
            this.f245786d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245787e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245788f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        int iG = aVar3.g(iIntValue);
        this.f245789g = iG != 1 ? iG != 2 ? null : kd0.emFinderBannerStyleType_Remind : kd0.emFinderBannerStyleType_Warning;
        zArr[4] = true;
        return 0;
    }
}
