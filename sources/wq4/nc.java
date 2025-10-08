package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405568d;

    /* renamed from: e, reason: collision with root package name */
    public im4 f405569e;

    /* renamed from: f, reason: collision with root package name */
    public im4 f405570f;

    /* renamed from: g, reason: collision with root package name */
    public im4 f405571g;

    /* renamed from: h, reason: collision with root package name */
    public im4 f405572h;

    /* renamed from: i, reason: collision with root package name */
    public int f405573i;

    /* renamed from: m, reason: collision with root package name */
    public int f405574m;

    /* renamed from: n, reason: collision with root package name */
    public int f405575n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nc)) {
            return false;
        }
        nc ncVar = (nc) fVar;
        return oy0.f.a(Integer.valueOf(this.f405568d), Integer.valueOf(ncVar.f405568d)) && oy0.f.a(this.f405569e, ncVar.f405569e) && oy0.f.a(this.f405570f, ncVar.f405570f) && oy0.f.a(this.f405571g, ncVar.f405571g) && oy0.f.a(this.f405572h, ncVar.f405572h) && oy0.f.a(Integer.valueOf(this.f405573i), Integer.valueOf(ncVar.f405573i)) && oy0.f.a(Integer.valueOf(this.f405574m), Integer.valueOf(ncVar.f405574m)) && oy0.f.a(Integer.valueOf(this.f405575n), Integer.valueOf(ncVar.f405575n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405568d);
            im4 im4Var = this.f405569e;
            if (im4Var != null) {
                aVar.i(2, im4Var.computeSize());
                this.f405569e.writeFields(aVar);
            }
            im4 im4Var2 = this.f405570f;
            if (im4Var2 != null) {
                aVar.i(3, im4Var2.computeSize());
                this.f405570f.writeFields(aVar);
            }
            im4 im4Var3 = this.f405571g;
            if (im4Var3 != null) {
                aVar.i(4, im4Var3.computeSize());
                this.f405571g.writeFields(aVar);
            }
            im4 im4Var4 = this.f405572h;
            if (im4Var4 != null) {
                aVar.i(11, im4Var4.computeSize());
                this.f405572h.writeFields(aVar);
            }
            aVar.e(100, this.f405573i);
            aVar.e(101, this.f405574m);
            aVar.e(102, this.f405575n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405568d) + 0;
            im4 im4Var5 = this.f405569e;
            if (im4Var5 != null) {
                iE += gl5.a.i(2, im4Var5.computeSize());
            }
            im4 im4Var6 = this.f405570f;
            if (im4Var6 != null) {
                iE += gl5.a.i(3, im4Var6.computeSize());
            }
            im4 im4Var7 = this.f405571g;
            if (im4Var7 != null) {
                iE += gl5.a.i(4, im4Var7.computeSize());
            }
            im4 im4Var8 = this.f405572h;
            if (im4Var8 != null) {
                iE += gl5.a.i(11, im4Var8.computeSize());
            }
            return iE + gl5.a.e(100, this.f405573i) + gl5.a.e(101, this.f405574m) + gl5.a.e(102, this.f405575n);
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
        nc ncVar = (nc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ncVar.f405568d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                im4 im4Var9 = new im4();
                if (bArr != null && bArr.length > 0) {
                    im4Var9.parseFrom(bArr);
                }
                ncVar.f405569e = im4Var9;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                im4 im4Var10 = new im4();
                if (bArr2 != null && bArr2.length > 0) {
                    im4Var10.parseFrom(bArr2);
                }
                ncVar.f405570f = im4Var10;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                im4 im4Var11 = new im4();
                if (bArr3 != null && bArr3.length > 0) {
                    im4Var11.parseFrom(bArr3);
                }
                ncVar.f405571g = im4Var11;
            }
            return 0;
        }
        if (iIntValue != 11) {
            switch (iIntValue) {
                case 100:
                    ncVar.f405573i = aVar3.g(iIntValue);
                    return 0;
                case 101:
                    ncVar.f405574m = aVar3.g(iIntValue);
                    return 0;
                case 102:
                    ncVar.f405575n = aVar3.g(iIntValue);
                    return 0;
                default:
                    return -1;
            }
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
            im4 im4Var12 = new im4();
            if (bArr4 != null && bArr4.length > 0) {
                im4Var12.parseFrom(bArr4);
            }
            ncVar.f405572h = im4Var12;
        }
        return 0;
    }
}
