package xg3;

/* loaded from: classes7.dex */
public class v0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f423523d;

    /* renamed from: e */
    public String f423524e;

    /* renamed from: f */
    public long f423525f;

    /* renamed from: g */
    public int f423526g;

    /* renamed from: h */
    public long f423527h;

    /* renamed from: i */
    public String f423528i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) fVar;
        return oy0.f.a(this.f423523d, v0Var.f423523d) && oy0.f.a(this.f423524e, v0Var.f423524e) && oy0.f.a(Long.valueOf(this.f423525f), Long.valueOf(v0Var.f423525f)) && oy0.f.a(Integer.valueOf(this.f423526g), Integer.valueOf(v0Var.f423526g)) && oy0.f.a(Long.valueOf(this.f423527h), Long.valueOf(v0Var.f423527h)) && oy0.f.a(this.f423528i, v0Var.f423528i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f423523d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f423524e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f423525f);
            aVar.e(4, this.f423526g);
            aVar.h(5, this.f423527h);
            String str3 = this.f423528i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f423523d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f423524e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iH = iJ + gl5.a.h(3, this.f423525f) + gl5.a.e(4, this.f423526g) + gl5.a.h(5, this.f423527h);
            String str6 = this.f423528i;
            return str6 != null ? iH + gl5.a.j(6, str6) : iH;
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
        v0 v0Var = (v0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                v0Var.f423523d = aVar3.k(iIntValue);
                return 0;
            case 2:
                v0Var.f423524e = aVar3.k(iIntValue);
                return 0;
            case 3:
                v0Var.f423525f = aVar3.i(iIntValue);
                return 0;
            case 4:
                v0Var.f423526g = aVar3.g(iIntValue);
                return 0;
            case 5:
                v0Var.f423527h = aVar3.i(iIntValue);
                return 0;
            case 6:
                v0Var.f423528i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
