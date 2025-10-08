package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class oy4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406887d;

    /* renamed from: e, reason: collision with root package name */
    public int f406888e;

    /* renamed from: f, reason: collision with root package name */
    public int f406889f;

    /* renamed from: g, reason: collision with root package name */
    public int f406890g;

    /* renamed from: h, reason: collision with root package name */
    public x50 f406891h;

    /* renamed from: i, reason: collision with root package name */
    public x50 f406892i;

    /* renamed from: m, reason: collision with root package name */
    public x50 f406893m;

    /* renamed from: n, reason: collision with root package name */
    public x50 f406894n;

    /* renamed from: o, reason: collision with root package name */
    public int f406895o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oy4)) {
            return false;
        }
        oy4 oy4Var = (oy4) fVar;
        return oy0.f.a(Integer.valueOf(this.f406887d), Integer.valueOf(oy4Var.f406887d)) && oy0.f.a(Integer.valueOf(this.f406888e), Integer.valueOf(oy4Var.f406888e)) && oy0.f.a(Integer.valueOf(this.f406889f), Integer.valueOf(oy4Var.f406889f)) && oy0.f.a(Integer.valueOf(this.f406890g), Integer.valueOf(oy4Var.f406890g)) && oy0.f.a(this.f406891h, oy4Var.f406891h) && oy0.f.a(this.f406892i, oy4Var.f406892i) && oy0.f.a(this.f406893m, oy4Var.f406893m) && oy0.f.a(this.f406894n, oy4Var.f406894n) && oy0.f.a(Integer.valueOf(this.f406895o), Integer.valueOf(oy4Var.f406895o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406887d);
            aVar.e(2, this.f406888e);
            aVar.e(3, this.f406889f);
            aVar.e(4, this.f406890g);
            x50 x50Var = this.f406891h;
            if (x50Var != null) {
                aVar.i(5, x50Var.computeSize());
                this.f406891h.writeFields(aVar);
            }
            x50 x50Var2 = this.f406892i;
            if (x50Var2 != null) {
                aVar.i(6, x50Var2.computeSize());
                this.f406892i.writeFields(aVar);
            }
            x50 x50Var3 = this.f406893m;
            if (x50Var3 != null) {
                aVar.i(7, x50Var3.computeSize());
                this.f406893m.writeFields(aVar);
            }
            x50 x50Var4 = this.f406894n;
            if (x50Var4 != null) {
                aVar.i(8, x50Var4.computeSize());
                this.f406894n.writeFields(aVar);
            }
            aVar.e(100, this.f406895o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406887d) + 0 + gl5.a.e(2, this.f406888e) + gl5.a.e(3, this.f406889f) + gl5.a.e(4, this.f406890g);
            x50 x50Var5 = this.f406891h;
            if (x50Var5 != null) {
                iE += gl5.a.i(5, x50Var5.computeSize());
            }
            x50 x50Var6 = this.f406892i;
            if (x50Var6 != null) {
                iE += gl5.a.i(6, x50Var6.computeSize());
            }
            x50 x50Var7 = this.f406893m;
            if (x50Var7 != null) {
                iE += gl5.a.i(7, x50Var7.computeSize());
            }
            x50 x50Var8 = this.f406894n;
            if (x50Var8 != null) {
                iE += gl5.a.i(8, x50Var8.computeSize());
            }
            return iE + gl5.a.e(100, this.f406895o);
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
        oy4 oy4Var = (oy4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            oy4Var.f406895o = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                oy4Var.f406887d = aVar3.g(iIntValue);
                return 0;
            case 2:
                oy4Var.f406888e = aVar3.g(iIntValue);
                return 0;
            case 3:
                oy4Var.f406889f = aVar3.g(iIntValue);
                return 0;
            case 4:
                oy4Var.f406890g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    x50 x50Var9 = new x50();
                    if (bArr != null && bArr.length > 0) {
                        x50Var9.parseFrom(bArr);
                    }
                    oy4Var.f406891h = x50Var9;
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    x50 x50Var10 = new x50();
                    if (bArr2 != null && bArr2.length > 0) {
                        x50Var10.parseFrom(bArr2);
                    }
                    oy4Var.f406892i = x50Var10;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    x50 x50Var11 = new x50();
                    if (bArr3 != null && bArr3.length > 0) {
                        x50Var11.parseFrom(bArr3);
                    }
                    oy4Var.f406893m = x50Var11;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    x50 x50Var12 = new x50();
                    if (bArr4 != null && bArr4.length > 0) {
                        x50Var12.parseFrom(bArr4);
                    }
                    oy4Var.f406894n = x50Var12;
                }
                return 0;
            default:
                return -1;
        }
    }
}
