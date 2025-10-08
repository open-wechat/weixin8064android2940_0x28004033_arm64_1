package wq4;

/* loaded from: classes4.dex */
public class bg5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395547d;

    /* renamed from: e, reason: collision with root package name */
    public String f395548e;

    /* renamed from: f, reason: collision with root package name */
    public int f395549f;

    /* renamed from: g, reason: collision with root package name */
    public int f395550g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395551h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bg5)) {
            return false;
        }
        bg5 bg5Var = (bg5) fVar;
        return oy0.f.a(this.f395547d, bg5Var.f395547d) && oy0.f.a(this.f395548e, bg5Var.f395548e) && oy0.f.a(Integer.valueOf(this.f395549f), Integer.valueOf(bg5Var.f395549f)) && oy0.f.a(Integer.valueOf(this.f395550g), Integer.valueOf(bg5Var.f395550g)) && oy0.f.a(this.f395551h, bg5Var.f395551h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395547d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395548e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f395549f);
            aVar.e(4, this.f395550g);
            com.tencent.mm.protobuf.g gVar = this.f395551h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f395547d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f395548e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            int iE = iJ + gl5.a.e(3, this.f395549f) + gl5.a.e(4, this.f395550g);
            com.tencent.mm.protobuf.g gVar2 = this.f395551h;
            return gVar2 != null ? iE + gl5.a.b(5, gVar2) : iE;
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
        bg5 bg5Var = (bg5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bg5Var.f395547d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bg5Var.f395548e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bg5Var.f395549f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            bg5Var.f395550g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        bg5Var.f395551h = aVar3.d(iIntValue);
        return 0;
    }
}
