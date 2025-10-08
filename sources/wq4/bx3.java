package wq4;

/* loaded from: classes2.dex */
public class bx3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395971d;

    /* renamed from: e, reason: collision with root package name */
    public String f395972e;

    /* renamed from: f, reason: collision with root package name */
    public String f395973f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f395974g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bx3)) {
            return false;
        }
        bx3 bx3Var = (bx3) fVar;
        return oy0.f.a(this.f395971d, bx3Var.f395971d) && oy0.f.a(this.f395972e, bx3Var.f395972e) && oy0.f.a(this.f395973f, bx3Var.f395973f) && oy0.f.a(Boolean.valueOf(this.f395974g), Boolean.valueOf(bx3Var.f395974g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395971d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395972e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f395973f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f395974g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f395971d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f395972e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f395973f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.a(4, this.f395974g);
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
        bx3 bx3Var = (bx3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bx3Var.f395971d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bx3Var.f395972e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bx3Var.f395973f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        bx3Var.f395974g = aVar3.c(iIntValue);
        return 0;
    }
}
