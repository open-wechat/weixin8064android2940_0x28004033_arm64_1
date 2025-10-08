package vv2;

/* loaded from: classes4.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386792d;

    /* renamed from: e, reason: collision with root package name */
    public String f386793e;

    /* renamed from: f, reason: collision with root package name */
    public String f386794f;

    /* renamed from: g, reason: collision with root package name */
    public String f386795g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(Integer.valueOf(this.f386792d), Integer.valueOf(uVar.f386792d)) && oy0.f.a(this.f386793e, uVar.f386793e) && oy0.f.a(this.f386794f, uVar.f386794f) && oy0.f.a(this.f386795g, uVar.f386795g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386792d);
            String str = this.f386793e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386794f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f386795g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386792d) + 0;
            String str4 = this.f386793e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f386794f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f386795g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        u uVar = (u) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uVar.f386792d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uVar.f386793e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            uVar.f386794f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        uVar.f386795g = aVar3.k(iIntValue);
        return 0;
    }
}
