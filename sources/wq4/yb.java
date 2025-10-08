package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class yb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415070d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f415071e;

    /* renamed from: f, reason: collision with root package name */
    public sn3 f415072f;

    /* renamed from: g, reason: collision with root package name */
    public int f415073g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f415074h;

    /* renamed from: i, reason: collision with root package name */
    public String f415075i;

    /* renamed from: m, reason: collision with root package name */
    public int f415076m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yb)) {
            return false;
        }
        yb ybVar = (yb) fVar;
        return oy0.f.a(Integer.valueOf(this.f415070d), Integer.valueOf(ybVar.f415070d)) && oy0.f.a(this.f415071e, ybVar.f415071e) && oy0.f.a(this.f415072f, ybVar.f415072f) && oy0.f.a(Integer.valueOf(this.f415073g), Integer.valueOf(ybVar.f415073g)) && oy0.f.a(this.f415074h, ybVar.f415074h) && oy0.f.a(this.f415075i, ybVar.f415075i) && oy0.f.a(Integer.valueOf(this.f415076m), Integer.valueOf(ybVar.f415076m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415070d);
            nh5 nh5Var = this.f415071e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f415071e.writeFields(aVar);
            }
            sn3 sn3Var = this.f415072f;
            if (sn3Var != null) {
                aVar.i(3, sn3Var.computeSize());
                this.f415072f.writeFields(aVar);
            }
            aVar.e(4, this.f415073g);
            nh5 nh5Var2 = this.f415074h;
            if (nh5Var2 != null) {
                aVar.i(5, nh5Var2.computeSize());
                this.f415074h.writeFields(aVar);
            }
            String str = this.f415075i;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f415076m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415070d) + 0;
            nh5 nh5Var3 = this.f415071e;
            if (nh5Var3 != null) {
                iE += gl5.a.i(2, nh5Var3.computeSize());
            }
            sn3 sn3Var2 = this.f415072f;
            if (sn3Var2 != null) {
                iE += gl5.a.i(3, sn3Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f415073g);
            nh5 nh5Var4 = this.f415074h;
            if (nh5Var4 != null) {
                iE2 += gl5.a.i(5, nh5Var4.computeSize());
            }
            String str2 = this.f415075i;
            if (str2 != null) {
                iE2 += gl5.a.j(6, str2);
            }
            return iE2 + gl5.a.e(7, this.f415076m);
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
        yb ybVar = (yb) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ybVar.f415070d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var5 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var5.b(bArr);
                    }
                    ybVar.f415071e = nh5Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    sn3 sn3Var3 = new sn3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sn3Var3.parseFrom(bArr2);
                    }
                    ybVar.f415072f = sn3Var3;
                }
                return 0;
            case 4:
                ybVar.f415073g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    ybVar.f415074h = nh5Var6;
                }
                return 0;
            case 6:
                ybVar.f415075i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ybVar.f415076m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
