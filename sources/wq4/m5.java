package wq4;

/* loaded from: classes4.dex */
public class m5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f404672d;

    /* renamed from: e */
    public int f404673e;

    /* renamed from: f */
    public int f404674f;

    /* renamed from: g */
    public String f404675g;

    /* renamed from: h */
    public String f404676h;

    /* renamed from: i */
    public String f404677i;

    static {
        new m5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public m5 parseFrom(byte[] bArr) {
        return (m5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m5)) {
            return false;
        }
        m5 m5Var = (m5) fVar;
        return oy0.f.a(Integer.valueOf(this.f404672d), Integer.valueOf(m5Var.f404672d)) && oy0.f.a(Integer.valueOf(this.f404673e), Integer.valueOf(m5Var.f404673e)) && oy0.f.a(Integer.valueOf(this.f404674f), Integer.valueOf(m5Var.f404674f)) && oy0.f.a(this.f404675g, m5Var.f404675g) && oy0.f.a(this.f404676h, m5Var.f404676h) && oy0.f.a(this.f404677i, m5Var.f404677i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404672d);
            aVar.e(2, this.f404673e);
            aVar.e(3, this.f404674f);
            String str = this.f404675g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f404676h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f404677i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404672d) + 0 + gl5.a.e(2, this.f404673e) + gl5.a.e(3, this.f404674f);
            String str4 = this.f404675g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            String str5 = this.f404676h;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f404677i;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        switch (iIntValue) {
            case 1:
                this.f404672d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f404673e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f404674f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f404675g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f404676h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f404677i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
