package wq4;

/* loaded from: classes10.dex */
public class zv4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f416409d;

    /* renamed from: e */
    public String f416410e;

    /* renamed from: f */
    public String f416411f;

    /* renamed from: g */
    public String f416412g;

    /* renamed from: h */
    public String f416413h;

    /* renamed from: i */
    public String f416414i;

    /* renamed from: m */
    public String f416415m;

    static {
        new zv4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public zv4 parseFrom(byte[] bArr) {
        return (zv4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zv4)) {
            return false;
        }
        zv4 zv4Var = (zv4) fVar;
        return oy0.f.a(Integer.valueOf(this.f416409d), Integer.valueOf(zv4Var.f416409d)) && oy0.f.a(this.f416410e, zv4Var.f416410e) && oy0.f.a(this.f416411f, zv4Var.f416411f) && oy0.f.a(this.f416412g, zv4Var.f416412g) && oy0.f.a(this.f416413h, zv4Var.f416413h) && oy0.f.a(this.f416414i, zv4Var.f416414i) && oy0.f.a(this.f416415m, zv4Var.f416415m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zv4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f416409d);
            String str = this.f416410e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f416411f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f416412g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f416413h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f416414i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f416415m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f416409d) + 0;
            String str7 = this.f416410e;
            if (str7 != null) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f416411f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f416412g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f416413h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f416414i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f416415m;
            return str12 != null ? iE + gl5.a.j(7, str12) : iE;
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
                this.f416409d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f416410e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f416411f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f416412g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f416413h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f416414i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f416415m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
