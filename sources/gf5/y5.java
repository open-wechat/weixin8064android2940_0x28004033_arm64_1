package gf5;

/* loaded from: classes4.dex */
public class y5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246311d;

    /* renamed from: e, reason: collision with root package name */
    public String f246312e;

    /* renamed from: f, reason: collision with root package name */
    public String f246313f;

    /* renamed from: g, reason: collision with root package name */
    public String f246314g;

    /* renamed from: h, reason: collision with root package name */
    public String f246315h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246316i = new boolean[6];

    static {
        new y5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y5 parseFrom(byte[] bArr) {
        return (y5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y5)) {
            return false;
        }
        y5 y5Var = (y5) fVar;
        return oy0.f.a(Integer.valueOf(this.f246311d), Integer.valueOf(y5Var.f246311d)) && oy0.f.a(this.f246312e, y5Var.f246312e) && oy0.f.a(this.f246313f, y5Var.f246313f) && oy0.f.a(this.f246314g, y5Var.f246314g) && oy0.f.a(this.f246315h, y5Var.f246315h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246316i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246311d);
            }
            String str = this.f246312e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f246313f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f246314g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f246315h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246311d) : 0;
            String str5 = this.f246312e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f246313f;
            if (str6 != null && zArr[3]) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f246314g;
            if (str7 != null && zArr[4]) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f246315h;
            return (str8 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str8);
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
            this.f246311d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246312e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246313f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f246314g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f246315h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
