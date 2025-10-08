package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mu5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public vu5 f405179d;

    /* renamed from: e, reason: collision with root package name */
    public String f405180e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f405181f;

    /* renamed from: g, reason: collision with root package name */
    public int f405182g;

    /* renamed from: h, reason: collision with root package name */
    public oh5 f405183h;

    /* renamed from: i, reason: collision with root package name */
    public int f405184i;

    /* renamed from: m, reason: collision with root package name */
    public int f405185m;

    /* renamed from: n, reason: collision with root package name */
    public int f405186n;

    /* renamed from: o, reason: collision with root package name */
    public String f405187o;

    /* renamed from: p, reason: collision with root package name */
    public String f405188p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mu5)) {
            return false;
        }
        mu5 mu5Var = (mu5) fVar;
        return oy0.f.a(this.BaseRequest, mu5Var.BaseRequest) && oy0.f.a(this.f405179d, mu5Var.f405179d) && oy0.f.a(this.f405180e, mu5Var.f405180e) && oy0.f.a(this.f405181f, mu5Var.f405181f) && oy0.f.a(Integer.valueOf(this.f405182g), Integer.valueOf(mu5Var.f405182g)) && oy0.f.a(this.f405183h, mu5Var.f405183h) && oy0.f.a(Integer.valueOf(this.f405184i), Integer.valueOf(mu5Var.f405184i)) && oy0.f.a(Integer.valueOf(this.f405185m), Integer.valueOf(mu5Var.f405185m)) && oy0.f.a(Integer.valueOf(this.f405186n), Integer.valueOf(mu5Var.f405186n)) && oy0.f.a(this.f405187o, mu5Var.f405187o) && oy0.f.a(this.f405188p, mu5Var.f405188p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            vu5 vu5Var = this.f405179d;
            if (vu5Var != null) {
                aVar.i(2, vu5Var.computeSize());
                this.f405179d.writeFields(aVar);
            }
            String str = this.f405180e;
            if (str != null) {
                aVar.j(3, str);
            }
            oh5 oh5Var = this.f405181f;
            if (oh5Var != null) {
                aVar.i(4, oh5Var.computeSize());
                this.f405181f.writeFields(aVar);
            }
            aVar.e(5, this.f405182g);
            oh5 oh5Var2 = this.f405183h;
            if (oh5Var2 != null) {
                aVar.i(6, oh5Var2.computeSize());
                this.f405183h.writeFields(aVar);
            }
            aVar.e(7, this.f405184i);
            aVar.e(8, this.f405185m);
            aVar.e(9, this.f405186n);
            String str2 = this.f405187o;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            String str3 = this.f405188p;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            vu5 vu5Var2 = this.f405179d;
            if (vu5Var2 != null) {
                i17 += gl5.a.i(2, vu5Var2.computeSize());
            }
            String str4 = this.f405180e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            oh5 oh5Var3 = this.f405181f;
            if (oh5Var3 != null) {
                i17 += gl5.a.i(4, oh5Var3.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f405182g);
            oh5 oh5Var4 = this.f405183h;
            if (oh5Var4 != null) {
                iE += gl5.a.i(6, oh5Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(7, this.f405184i) + gl5.a.e(8, this.f405185m) + gl5.a.e(9, this.f405186n);
            String str5 = this.f405187o;
            if (str5 != null) {
                iE2 += gl5.a.j(10, str5);
            }
            String str6 = this.f405188p;
            return str6 != null ? iE2 + gl5.a.j(11, str6) : iE2;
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
        mu5 mu5Var = (mu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    mu5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    vu5 vu5Var3 = new vu5();
                    if (bArr2 != null && bArr2.length > 0) {
                        vu5Var3.parseFrom(bArr2);
                    }
                    mu5Var.f405179d = vu5Var3;
                }
                return 0;
            case 3:
                mu5Var.f405180e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var5 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var5.b(bArr3);
                    }
                    mu5Var.f405181f = oh5Var5;
                }
                return 0;
            case 5:
                mu5Var.f405182g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var6 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var6.b(bArr4);
                    }
                    mu5Var.f405183h = oh5Var6;
                }
                return 0;
            case 7:
                mu5Var.f405184i = aVar3.g(iIntValue);
                return 0;
            case 8:
                mu5Var.f405185m = aVar3.g(iIntValue);
                return 0;
            case 9:
                mu5Var.f405186n = aVar3.g(iIntValue);
                return 0;
            case 10:
                mu5Var.f405187o = aVar3.k(iIntValue);
                return 0;
            case 11:
                mu5Var.f405188p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
