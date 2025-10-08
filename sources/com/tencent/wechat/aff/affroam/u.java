package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: h */
    public static final u f202602h = new u();

    /* renamed from: d */
    public int f202603d = 0;

    /* renamed from: e */
    public String f202604e = "";

    /* renamed from: f */
    public String f202605f = "";

    /* renamed from: g */
    public String f202606g = "";

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public u parseFrom(byte[] bArr) {
        return (u) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(Integer.valueOf(this.f202603d), Integer.valueOf(uVar.f202603d)) && oy0.f.a(this.f202604e, uVar.f202604e) && oy0.f.a(this.f202605f, uVar.f202605f) && oy0.f.a(this.f202606g, uVar.f202606g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f202603d);
            String str = this.f202604e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f202605f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f202606g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f202603d) + 0;
            String str4 = this.f202604e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f202605f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f202606g;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f202603d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202604e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f202605f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f202606g = aVar3.k(iIntValue);
        return 0;
    }
}
