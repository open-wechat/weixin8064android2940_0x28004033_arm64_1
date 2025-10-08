package xg3;

/* loaded from: classes7.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f423517d;

    /* renamed from: e */
    public String f423518e;

    /* renamed from: f */
    public String f423519f;

    /* renamed from: g */
    public int f423520g;

    /* renamed from: h */
    public String f423521h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(Integer.valueOf(this.f423517d), Integer.valueOf(uVar.f423517d)) && oy0.f.a(this.f423518e, uVar.f423518e) && oy0.f.a(this.f423519f, uVar.f423519f) && oy0.f.a(Integer.valueOf(this.f423520g), Integer.valueOf(uVar.f423520g)) && oy0.f.a(this.f423521h, uVar.f423521h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f423517d);
            String str = this.f423518e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f423519f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f423520g);
            String str3 = this.f423521h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f423517d) + 0;
            String str4 = this.f423518e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f423519f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            int iE2 = iE + gl5.a.e(4, this.f423520g);
            String str6 = this.f423521h;
            return str6 != null ? iE2 + gl5.a.j(5, str6) : iE2;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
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
            uVar.f423517d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uVar.f423518e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            uVar.f423519f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            uVar.f423520g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        uVar.f423521h = aVar3.k(iIntValue);
        return 0;
    }
}
