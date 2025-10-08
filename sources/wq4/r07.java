package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class r07 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408617d;

    /* renamed from: e, reason: collision with root package name */
    public String f408618e;

    /* renamed from: f, reason: collision with root package name */
    public sr5 f408619f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f408620g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f408621h;

    /* renamed from: i, reason: collision with root package name */
    public o96 f408622i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f408623m;

    /* renamed from: n, reason: collision with root package name */
    public int f408624n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f408625o;

    /* renamed from: p, reason: collision with root package name */
    public kw f408626p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r07)) {
            return false;
        }
        r07 r07Var = (r07) fVar;
        return oy0.f.a(this.f408617d, r07Var.f408617d) && oy0.f.a(this.f408618e, r07Var.f408618e) && oy0.f.a(this.f408619f, r07Var.f408619f) && oy0.f.a(Boolean.valueOf(this.f408620g), Boolean.valueOf(r07Var.f408620g)) && oy0.f.a(Boolean.valueOf(this.f408621h), Boolean.valueOf(r07Var.f408621h)) && oy0.f.a(this.f408622i, r07Var.f408622i) && oy0.f.a(Boolean.valueOf(this.f408623m), Boolean.valueOf(r07Var.f408623m)) && oy0.f.a(Integer.valueOf(this.f408624n), Integer.valueOf(r07Var.f408624n)) && oy0.f.a(Boolean.valueOf(this.f408625o), Boolean.valueOf(r07Var.f408625o)) && oy0.f.a(this.f408626p, r07Var.f408626p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408617d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408618e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            sr5 sr5Var = this.f408619f;
            if (sr5Var != null) {
                aVar.i(3, sr5Var.computeSize());
                this.f408619f.writeFields(aVar);
            }
            aVar.a(4, this.f408620g);
            aVar.a(5, this.f408621h);
            o96 o96Var = this.f408622i;
            if (o96Var != null) {
                aVar.i(6, o96Var.computeSize());
                this.f408622i.writeFields(aVar);
            }
            aVar.a(7, this.f408623m);
            aVar.e(8, this.f408624n);
            aVar.a(9, this.f408625o);
            kw kwVar = this.f408626p;
            if (kwVar != null) {
                aVar.i(10, kwVar.computeSize());
                this.f408626p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f408617d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f408618e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            sr5 sr5Var2 = this.f408619f;
            if (sr5Var2 != null) {
                iJ += gl5.a.i(3, sr5Var2.computeSize());
            }
            int iA = iJ + gl5.a.a(4, this.f408620g) + gl5.a.a(5, this.f408621h);
            o96 o96Var2 = this.f408622i;
            if (o96Var2 != null) {
                iA += gl5.a.i(6, o96Var2.computeSize());
            }
            int iA2 = iA + gl5.a.a(7, this.f408623m) + gl5.a.e(8, this.f408624n) + gl5.a.a(9, this.f408625o);
            kw kwVar2 = this.f408626p;
            return kwVar2 != null ? iA2 + gl5.a.i(10, kwVar2.computeSize()) : iA2;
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
        r07 r07Var = (r07) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r07Var.f408617d = aVar3.k(iIntValue);
                return 0;
            case 2:
                r07Var.f408618e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sr5 sr5Var3 = new sr5();
                    if (bArr != null && bArr.length > 0) {
                        sr5Var3.parseFrom(bArr);
                    }
                    r07Var.f408619f = sr5Var3;
                }
                return 0;
            case 4:
                r07Var.f408620g = aVar3.c(iIntValue);
                return 0;
            case 5:
                r07Var.f408621h = aVar3.c(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    o96 o96Var3 = new o96();
                    if (bArr2 != null && bArr2.length > 0) {
                        o96Var3.parseFrom(bArr2);
                    }
                    r07Var.f408622i = o96Var3;
                }
                return 0;
            case 7:
                r07Var.f408623m = aVar3.c(iIntValue);
                return 0;
            case 8:
                r07Var.f408624n = aVar3.g(iIntValue);
                return 0;
            case 9:
                r07Var.f408625o = aVar3.c(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    kw kwVar3 = new kw();
                    if (bArr3 != null && bArr3.length > 0) {
                        kwVar3.parseFrom(bArr3);
                    }
                    r07Var.f408626p = kwVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
