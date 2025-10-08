package wq4;

/* loaded from: classes7.dex */
public class ni0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405663d;

    /* renamed from: e, reason: collision with root package name */
    public int f405664e;

    /* renamed from: f, reason: collision with root package name */
    public String f405665f;

    /* renamed from: g, reason: collision with root package name */
    public int f405666g;

    static {
        new ni0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ni0)) {
            return false;
        }
        ni0 ni0Var = (ni0) fVar;
        return oy0.f.a(Integer.valueOf(this.f405663d), Integer.valueOf(ni0Var.f405663d)) && oy0.f.a(Integer.valueOf(this.f405664e), Integer.valueOf(ni0Var.f405664e)) && oy0.f.a(this.f405665f, ni0Var.f405665f) && oy0.f.a(Integer.valueOf(this.f405666g), Integer.valueOf(ni0Var.f405666g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ni0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405663d);
            aVar.e(2, this.f405664e);
            String str = this.f405665f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f405666g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405663d) + 0 + gl5.a.e(2, this.f405664e);
            String str2 = this.f405665f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            return iE + gl5.a.e(4, this.f405666g);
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
            this.f405663d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f405664e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f405665f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f405666g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ni0) super.parseFrom(bArr);
    }
}
