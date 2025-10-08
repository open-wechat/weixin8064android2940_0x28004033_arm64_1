package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class ac5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394633d;

    /* renamed from: e, reason: collision with root package name */
    public String f394634e;

    /* renamed from: f, reason: collision with root package name */
    public String f394635f;

    /* renamed from: g, reason: collision with root package name */
    public int f394636g;

    /* renamed from: h, reason: collision with root package name */
    public int f394637h;

    /* renamed from: i, reason: collision with root package name */
    public int f394638i;

    /* renamed from: m, reason: collision with root package name */
    public lo6 f394639m;

    /* renamed from: n, reason: collision with root package name */
    public lo6 f394640n;

    /* renamed from: o, reason: collision with root package name */
    public int f394641o;

    /* renamed from: p, reason: collision with root package name */
    public int f394642p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ac5)) {
            return false;
        }
        ac5 ac5Var = (ac5) fVar;
        return oy0.f.a(Integer.valueOf(this.f394633d), Integer.valueOf(ac5Var.f394633d)) && oy0.f.a(this.f394634e, ac5Var.f394634e) && oy0.f.a(this.f394635f, ac5Var.f394635f) && oy0.f.a(Integer.valueOf(this.f394636g), Integer.valueOf(ac5Var.f394636g)) && oy0.f.a(Integer.valueOf(this.f394637h), Integer.valueOf(ac5Var.f394637h)) && oy0.f.a(Integer.valueOf(this.f394638i), Integer.valueOf(ac5Var.f394638i)) && oy0.f.a(this.f394639m, ac5Var.f394639m) && oy0.f.a(this.f394640n, ac5Var.f394640n) && oy0.f.a(Integer.valueOf(this.f394641o), Integer.valueOf(ac5Var.f394641o)) && oy0.f.a(Integer.valueOf(this.f394642p), Integer.valueOf(ac5Var.f394642p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394633d);
            String str = this.f394634e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394635f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f394636g);
            aVar.e(5, this.f394637h);
            aVar.e(6, this.f394638i);
            lo6 lo6Var = this.f394639m;
            if (lo6Var != null) {
                aVar.i(7, lo6Var.computeSize());
                this.f394639m.writeFields(aVar);
            }
            lo6 lo6Var2 = this.f394640n;
            if (lo6Var2 != null) {
                aVar.i(8, lo6Var2.computeSize());
                this.f394640n.writeFields(aVar);
            }
            aVar.e(9, this.f394641o);
            aVar.e(10, this.f394642p);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394633d) + 0;
            String str3 = this.f394634e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f394635f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            int iE2 = iE + gl5.a.e(4, this.f394636g) + gl5.a.e(5, this.f394637h) + gl5.a.e(6, this.f394638i);
            lo6 lo6Var3 = this.f394639m;
            if (lo6Var3 != null) {
                iE2 += gl5.a.i(7, lo6Var3.computeSize());
            }
            lo6 lo6Var4 = this.f394640n;
            if (lo6Var4 != null) {
                iE2 += gl5.a.i(8, lo6Var4.computeSize());
            }
            return iE2 + gl5.a.e(9, this.f394641o) + gl5.a.e(10, this.f394642p);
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
        ac5 ac5Var = (ac5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ac5Var.f394633d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ac5Var.f394634e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ac5Var.f394635f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ac5Var.f394636g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ac5Var.f394637h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ac5Var.f394638i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    lo6 lo6Var5 = new lo6();
                    if (bArr != null && bArr.length > 0) {
                        lo6Var5.parseFrom(bArr);
                    }
                    ac5Var.f394639m = lo6Var5;
                }
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    lo6 lo6Var6 = new lo6();
                    if (bArr2 != null && bArr2.length > 0) {
                        lo6Var6.parseFrom(bArr2);
                    }
                    ac5Var.f394640n = lo6Var6;
                }
                return 0;
            case 9:
                ac5Var.f394641o = aVar3.g(iIntValue);
                return 0;
            case 10:
                ac5Var.f394642p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
