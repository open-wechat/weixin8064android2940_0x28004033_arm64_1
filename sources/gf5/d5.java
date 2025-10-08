package gf5;

/* loaded from: classes8.dex */
public class d5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public c5 f239202d;

    /* renamed from: e */
    public String f239203e;

    /* renamed from: f */
    public b5 f239204f;

    /* renamed from: g */
    public String f239205g;

    /* renamed from: h */
    public final boolean[] f239206h = new boolean[5];

    static {
        new d5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public d5 parseFrom(byte[] bArr) {
        return (d5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d5)) {
            return false;
        }
        d5 d5Var = (d5) fVar;
        return oy0.f.a(this.f239202d, d5Var.f239202d) && oy0.f.a(this.f239203e, d5Var.f239203e) && oy0.f.a(this.f239204f, d5Var.f239204f) && oy0.f.a(this.f239205g, d5Var.f239205g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239206h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c5 c5Var = this.f239202d;
            if (c5Var != null && zArr[1]) {
                aVar.e(1, c5Var.f238800d);
            }
            String str = this.f239203e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            b5 b5Var = this.f239204f;
            if (b5Var != null && zArr[3]) {
                aVar.e(3, b5Var.f238485d);
            }
            String str2 = this.f239205g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            c5 c5Var2 = this.f239202d;
            if (c5Var2 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, c5Var2.f238800d);
            }
            String str3 = this.f239203e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            b5 b5Var2 = this.f239204f;
            if (b5Var2 != null && zArr[3]) {
                iE += gl5.a.e(3, b5Var2.f238485d);
            }
            String str4 = this.f239205g;
            return (str4 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str4);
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
        c5 c5Var3 = null;
        b5 b5Var3 = null;
        if (iIntValue == 1) {
            int iG = aVar3.g(iIntValue);
            if (iG == 0) {
                c5Var3 = c5.EcsDecryptWordRespRet_Failed;
            } else if (iG == 1) {
                c5Var3 = c5.EcsDecryptWordRespRet_Success;
            }
            this.f239202d = c5Var3;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239203e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.f239205g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        int iG2 = aVar3.g(iIntValue);
        if (iG2 == 0) {
            b5Var3 = b5.EcsDecryptWordRespFlag_None;
        } else if (iG2 == 1) {
            b5Var3 = b5.EcsDecryptWordRespFlag_IsSelf;
        } else if (iG2 == 2) {
            b5Var3 = b5.EcsDecryptWordRespFlag_IsNotSelf;
        }
        this.f239204f = b5Var3;
        zArr[3] = true;
        return 0;
    }
}
