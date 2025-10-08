package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class s2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f203480d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f203481e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203482f = "";

    static {
        new s2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s2 parseFrom(byte[] bArr) {
        return (s2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) fVar;
        return oy0.f.a(Integer.valueOf(this.f203480d), Integer.valueOf(s2Var.f203480d)) && oy0.f.a(this.f203481e, s2Var.f203481e) && oy0.f.a(this.f203482f, s2Var.f203482f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203480d);
            String str = this.f203481e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203482f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203480d) + 0;
            String str3 = this.f203481e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f203482f;
            return str4 != null ? iE + gl5.a.j(3, str4) : iE;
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
            this.f203480d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203481e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f203482f = aVar3.k(iIntValue);
        return 0;
    }
}
