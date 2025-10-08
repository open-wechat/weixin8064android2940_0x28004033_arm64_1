package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class kp6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403335d;

    /* renamed from: e, reason: collision with root package name */
    public String f403336e;

    /* renamed from: f, reason: collision with root package name */
    public String f403337f;

    /* renamed from: g, reason: collision with root package name */
    public String f403338g;

    /* renamed from: h, reason: collision with root package name */
    public int f403339h;

    /* renamed from: i, reason: collision with root package name */
    public int f403340i;

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f403341m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public long f403342n;

    /* renamed from: o, reason: collision with root package name */
    public long f403343o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kp6)) {
            return false;
        }
        kp6 kp6Var = (kp6) fVar;
        return oy0.f.a(this.f403335d, kp6Var.f403335d) && oy0.f.a(this.f403336e, kp6Var.f403336e) && oy0.f.a(this.f403337f, kp6Var.f403337f) && oy0.f.a(this.f403338g, kp6Var.f403338g) && oy0.f.a(Integer.valueOf(this.f403339h), Integer.valueOf(kp6Var.f403339h)) && oy0.f.a(Integer.valueOf(this.f403340i), Integer.valueOf(kp6Var.f403340i)) && oy0.f.a(this.f403341m, kp6Var.f403341m) && oy0.f.a(Long.valueOf(this.f403342n), Long.valueOf(kp6Var.f403342n)) && oy0.f.a(Long.valueOf(this.f403343o), Long.valueOf(kp6Var.f403343o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403335d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403336e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403337f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403338g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f403339h);
            aVar.e(7, this.f403340i);
            aVar.g(8, 8, this.f403341m);
            aVar.h(9, this.f403342n);
            aVar.h(10, this.f403343o);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f403335d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f403336e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f403337f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f403338g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f403339h) + gl5.a.e(7, this.f403340i) + gl5.a.g(8, 8, this.f403341m) + gl5.a.h(9, this.f403342n) + gl5.a.h(10, this.f403343o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f403341m.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        kp6 kp6Var = (kp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kp6Var.f403335d = aVar3.k(iIntValue);
                return 0;
            case 2:
                kp6Var.f403336e = aVar3.k(iIntValue);
                return 0;
            case 3:
                kp6Var.f403337f = aVar3.k(iIntValue);
                return 0;
            case 4:
                kp6Var.f403338g = aVar3.k(iIntValue);
                return 0;
            case 5:
                kp6Var.f403339h = aVar3.g(iIntValue);
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                kp6Var.f403340i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kl3 kl3Var = new kl3();
                    if (bArr2 != null && bArr2.length > 0) {
                        kl3Var.parseFrom(bArr2);
                    }
                    kp6Var.f403341m.add(kl3Var);
                }
                return 0;
            case 9:
                kp6Var.f403342n = aVar3.i(iIntValue);
                return 0;
            case 10:
                kp6Var.f403343o = aVar3.i(iIntValue);
                return 0;
        }
    }
}
