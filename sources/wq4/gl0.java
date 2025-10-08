package wq4;

/* loaded from: classes7.dex */
public class gl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400016d;

    /* renamed from: e */
    public String f400017e;

    /* renamed from: f */
    public String f400018f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gl0)) {
            return false;
        }
        gl0 gl0Var = (gl0) fVar;
        return oy0.f.a(this.f400016d, gl0Var.f400016d) && oy0.f.a(this.f400017e, gl0Var.f400017e) && oy0.f.a(this.f400018f, gl0Var.f400018f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400016d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400017e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400018f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f400016d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f400017e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f400018f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        gl0 gl0Var = (gl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gl0Var.f400016d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gl0Var.f400017e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        gl0Var.f400018f = aVar3.k(iIntValue);
        return 0;
    }
}
