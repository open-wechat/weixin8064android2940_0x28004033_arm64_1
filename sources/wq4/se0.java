package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class se0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public float f409825d;

    /* renamed from: e */
    public float f409826e;

    /* renamed from: f */
    public float f409827f;

    /* renamed from: g */
    public int f409828g;

    /* renamed from: h */
    public String f409829h;

    /* renamed from: i */
    public String f409830i;

    /* renamed from: m */
    public int f409831m;

    /* renamed from: n */
    public int f409832n;

    /* renamed from: o */
    public pe0 f409833o;

    /* renamed from: p */
    public on f409834p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof se0)) {
            return false;
        }
        se0 se0Var = (se0) fVar;
        return oy0.f.a(Float.valueOf(this.f409825d), Float.valueOf(se0Var.f409825d)) && oy0.f.a(Float.valueOf(this.f409826e), Float.valueOf(se0Var.f409826e)) && oy0.f.a(Float.valueOf(this.f409827f), Float.valueOf(se0Var.f409827f)) && oy0.f.a(Integer.valueOf(this.f409828g), Integer.valueOf(se0Var.f409828g)) && oy0.f.a(this.f409829h, se0Var.f409829h) && oy0.f.a(this.f409830i, se0Var.f409830i) && oy0.f.a(Integer.valueOf(this.f409831m), Integer.valueOf(se0Var.f409831m)) && oy0.f.a(Integer.valueOf(this.f409832n), Integer.valueOf(se0Var.f409832n)) && oy0.f.a(this.f409833o, se0Var.f409833o) && oy0.f.a(this.f409834p, se0Var.f409834p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f409825d);
            aVar.d(2, this.f409826e);
            aVar.d(3, this.f409827f);
            aVar.e(4, this.f409828g);
            String str = this.f409829h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f409830i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f409831m);
            aVar.e(8, this.f409832n);
            pe0 pe0Var = this.f409833o;
            if (pe0Var != null) {
                aVar.i(9, pe0Var.computeSize());
                this.f409833o.writeFields(aVar);
            }
            on onVar = this.f409834p;
            if (onVar != null) {
                aVar.i(10, onVar.computeSize());
                this.f409834p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f409825d) + 0 + gl5.a.d(2, this.f409826e) + gl5.a.d(3, this.f409827f) + gl5.a.e(4, this.f409828g);
            String str3 = this.f409829h;
            if (str3 != null) {
                iD += gl5.a.j(5, str3);
            }
            String str4 = this.f409830i;
            if (str4 != null) {
                iD += gl5.a.j(6, str4);
            }
            int iE = iD + gl5.a.e(7, this.f409831m) + gl5.a.e(8, this.f409832n);
            pe0 pe0Var2 = this.f409833o;
            if (pe0Var2 != null) {
                iE += gl5.a.i(9, pe0Var2.computeSize());
            }
            on onVar2 = this.f409834p;
            return onVar2 != null ? iE + gl5.a.i(10, onVar2.computeSize()) : iE;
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
        se0 se0Var = (se0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                se0Var.f409825d = aVar3.f(iIntValue);
                return 0;
            case 2:
                se0Var.f409826e = aVar3.f(iIntValue);
                return 0;
            case 3:
                se0Var.f409827f = aVar3.f(iIntValue);
                return 0;
            case 4:
                se0Var.f409828g = aVar3.g(iIntValue);
                return 0;
            case 5:
                se0Var.f409829h = aVar3.k(iIntValue);
                return 0;
            case 6:
                se0Var.f409830i = aVar3.k(iIntValue);
                return 0;
            case 7:
                se0Var.f409831m = aVar3.g(iIntValue);
                return 0;
            case 8:
                se0Var.f409832n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    pe0 pe0Var3 = new pe0();
                    if (bArr != null && bArr.length > 0) {
                        pe0Var3.parseFrom(bArr);
                    }
                    se0Var.f409833o = pe0Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    on onVar3 = new on();
                    if (bArr2 != null && bArr2.length > 0) {
                        onVar3.parseFrom(bArr2);
                    }
                    se0Var.f409834p = onVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
