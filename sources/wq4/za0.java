package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class za0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415877d;

    /* renamed from: e, reason: collision with root package name */
    public String f415878e;

    /* renamed from: f, reason: collision with root package name */
    public g86 f415879f;

    /* renamed from: g, reason: collision with root package name */
    public ww3 f415880g;

    /* renamed from: h, reason: collision with root package name */
    public bs4 f415881h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof za0)) {
            return false;
        }
        za0 za0Var = (za0) fVar;
        return oy0.f.a(Integer.valueOf(this.f415877d), Integer.valueOf(za0Var.f415877d)) && oy0.f.a(this.f415878e, za0Var.f415878e) && oy0.f.a(this.f415879f, za0Var.f415879f) && oy0.f.a(this.f415880g, za0Var.f415880g) && oy0.f.a(this.f415881h, za0Var.f415881h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415877d);
            String str = this.f415878e;
            if (str != null) {
                aVar.j(2, str);
            }
            g86 g86Var = this.f415879f;
            if (g86Var != null) {
                aVar.i(3, g86Var.computeSize());
                this.f415879f.writeFields(aVar);
            }
            ww3 ww3Var = this.f415880g;
            if (ww3Var != null) {
                aVar.i(4, ww3Var.computeSize());
                this.f415880g.writeFields(aVar);
            }
            bs4 bs4Var = this.f415881h;
            if (bs4Var != null) {
                aVar.i(5, bs4Var.computeSize());
                this.f415881h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415877d) + 0;
            String str2 = this.f415878e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            g86 g86Var2 = this.f415879f;
            if (g86Var2 != null) {
                iE += gl5.a.i(3, g86Var2.computeSize());
            }
            ww3 ww3Var2 = this.f415880g;
            if (ww3Var2 != null) {
                iE += gl5.a.i(4, ww3Var2.computeSize());
            }
            bs4 bs4Var2 = this.f415881h;
            return bs4Var2 != null ? iE + gl5.a.i(5, bs4Var2.computeSize()) : iE;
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
        za0 za0Var = (za0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            za0Var.f415877d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            za0Var.f415878e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                g86 g86Var3 = new g86();
                if (bArr != null && bArr.length > 0) {
                    g86Var3.parseFrom(bArr);
                }
                za0Var.f415879f = g86Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                ww3 ww3Var3 = new ww3();
                if (bArr2 != null && bArr2.length > 0) {
                    ww3Var3.parseFrom(bArr2);
                }
                za0Var.f415880g = ww3Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            bs4 bs4Var3 = new bs4();
            if (bArr3 != null && bArr3.length > 0) {
                bs4Var3.parseFrom(bArr3);
            }
            za0Var.f415881h = bs4Var3;
        }
        return 0;
    }
}
