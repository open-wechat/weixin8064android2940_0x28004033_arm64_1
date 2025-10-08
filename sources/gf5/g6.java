package gf5;

/* loaded from: classes8.dex */
public class g6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public h6 f240248d;

    /* renamed from: e */
    public String f240249e;

    /* renamed from: f */
    public final boolean[] f240250f = new boolean[3];

    static {
        new g6();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g6)) {
            return false;
        }
        g6 g6Var = (g6) fVar;
        return oy0.f.a(this.f240248d, g6Var.f240248d) && oy0.f.a(this.f240249e, g6Var.f240249e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240250f;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h6 h6Var = this.f240248d;
            if (h6Var != null && zArr[1]) {
                aVar.e(1, h6Var.f240572d);
            }
            String str = this.f240249e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            h6 h6Var2 = this.f240248d;
            if (h6Var2 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, h6Var2.f240572d);
            }
            String str2 = this.f240249e;
            return (str2 == null || !zArr[2]) ? iE : iE + gl5.a.j(2, str2);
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
            int iG = aVar3.g(iIntValue);
            this.f240248d = iG != 0 ? iG != 1 ? iG != 2 ? null : h6.EcsOpenPreloadScene_TouchDown : h6.EcsOpenPreloadScene_Expose : h6.EcsOpenPreloadScene_Default;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f240249e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g6) super.parseFrom(bArr);
    }
}
