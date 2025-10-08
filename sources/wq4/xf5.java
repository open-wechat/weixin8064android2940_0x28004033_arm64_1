package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class xf5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414275d;

    /* renamed from: e, reason: collision with root package name */
    public int f414276e;

    /* renamed from: f, reason: collision with root package name */
    public int f414277f;

    /* renamed from: g, reason: collision with root package name */
    public String f414278g;

    /* renamed from: h, reason: collision with root package name */
    public String f414279h;

    /* renamed from: i, reason: collision with root package name */
    public int f414280i;

    /* renamed from: m, reason: collision with root package name */
    public rg0 f414281m;

    /* renamed from: n, reason: collision with root package name */
    public dj0 f414282n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xf5)) {
            return false;
        }
        xf5 xf5Var = (xf5) fVar;
        return oy0.f.a(Integer.valueOf(this.f414275d), Integer.valueOf(xf5Var.f414275d)) && oy0.f.a(Integer.valueOf(this.f414276e), Integer.valueOf(xf5Var.f414276e)) && oy0.f.a(Integer.valueOf(this.f414277f), Integer.valueOf(xf5Var.f414277f)) && oy0.f.a(this.f414278g, xf5Var.f414278g) && oy0.f.a(this.f414279h, xf5Var.f414279h) && oy0.f.a(Integer.valueOf(this.f414280i), Integer.valueOf(xf5Var.f414280i)) && oy0.f.a(this.f414281m, xf5Var.f414281m) && oy0.f.a(this.f414282n, xf5Var.f414282n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414275d);
            aVar.e(2, this.f414276e);
            aVar.e(3, this.f414277f);
            String str = this.f414278g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f414279h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f414280i);
            rg0 rg0Var = this.f414281m;
            if (rg0Var != null) {
                aVar.i(7, rg0Var.computeSize());
                this.f414281m.writeFields(aVar);
            }
            dj0 dj0Var = this.f414282n;
            if (dj0Var != null) {
                aVar.i(8, dj0Var.computeSize());
                this.f414282n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414275d) + 0 + gl5.a.e(2, this.f414276e) + gl5.a.e(3, this.f414277f);
            String str3 = this.f414278g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f414279h;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            int iE2 = iE + gl5.a.e(6, this.f414280i);
            rg0 rg0Var2 = this.f414281m;
            if (rg0Var2 != null) {
                iE2 += gl5.a.i(7, rg0Var2.computeSize());
            }
            dj0 dj0Var2 = this.f414282n;
            return dj0Var2 != null ? iE2 + gl5.a.i(8, dj0Var2.computeSize()) : iE2;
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
        xf5 xf5Var = (xf5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xf5Var.f414275d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xf5Var.f414276e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xf5Var.f414277f = aVar3.g(iIntValue);
                return 0;
            case 4:
                xf5Var.f414278g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xf5Var.f414279h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xf5Var.f414280i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    rg0 rg0Var3 = new rg0();
                    if (bArr != null && bArr.length > 0) {
                        rg0Var3.parseFrom(bArr);
                    }
                    xf5Var.f414281m = rg0Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    dj0 dj0Var3 = new dj0();
                    if (bArr2 != null && bArr2.length > 0) {
                        dj0Var3.parseFrom(bArr2);
                    }
                    xf5Var.f414282n = dj0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
