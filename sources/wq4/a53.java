package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a53 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394444d;

    /* renamed from: e, reason: collision with root package name */
    public int f394445e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f394446f;

    /* renamed from: g, reason: collision with root package name */
    public int f394447g;

    /* renamed from: h, reason: collision with root package name */
    public String f394448h;

    /* renamed from: i, reason: collision with root package name */
    public int f394449i;

    /* renamed from: m, reason: collision with root package name */
    public long f394450m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f394451n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394452o;

    static {
        new a53();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a53)) {
            return false;
        }
        a53 a53Var = (a53) fVar;
        return oy0.f.a(Integer.valueOf(this.f394444d), Integer.valueOf(a53Var.f394444d)) && oy0.f.a(Integer.valueOf(this.f394445e), Integer.valueOf(a53Var.f394445e)) && oy0.f.a(this.f394446f, a53Var.f394446f) && oy0.f.a(Integer.valueOf(this.f394447g), Integer.valueOf(a53Var.f394447g)) && oy0.f.a(this.f394448h, a53Var.f394448h) && oy0.f.a(Integer.valueOf(this.f394449i), Integer.valueOf(a53Var.f394449i)) && oy0.f.a(Long.valueOf(this.f394450m), Long.valueOf(a53Var.f394450m)) && oy0.f.a(Boolean.valueOf(this.f394451n), Boolean.valueOf(a53Var.f394451n)) && oy0.f.a(this.f394452o, a53Var.f394452o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a53();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394444d);
            aVar.e(2, this.f394445e);
            nh5 nh5Var = this.f394446f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f394446f.writeFields(aVar);
            }
            aVar.e(4, this.f394447g);
            String str = this.f394448h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f394449i);
            aVar.h(7, this.f394450m);
            aVar.a(8, this.f394451n);
            com.tencent.mm.protobuf.g gVar = this.f394452o;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394444d) + 0 + gl5.a.e(2, this.f394445e);
            nh5 nh5Var2 = this.f394446f;
            if (nh5Var2 != null) {
                iE += gl5.a.i(3, nh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f394447g);
            String str2 = this.f394448h;
            if (str2 != null) {
                iE2 += gl5.a.j(5, str2);
            }
            int iE3 = iE2 + gl5.a.e(6, this.f394449i) + gl5.a.h(7, this.f394450m) + gl5.a.a(8, this.f394451n);
            com.tencent.mm.protobuf.g gVar2 = this.f394452o;
            return gVar2 != null ? iE3 + gl5.a.b(9, gVar2) : iE3;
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
                this.f394444d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f394445e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    this.f394446f = nh5Var3;
                }
                return 0;
            case 4:
                this.f394447g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f394448h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f394449i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f394450m = aVar3.i(iIntValue);
                return 0;
            case 8:
                this.f394451n = aVar3.c(iIntValue);
                return 0;
            case 9:
                this.f394452o = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a53) super.parseFrom(bArr);
    }
}
