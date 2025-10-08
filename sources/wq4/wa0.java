package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413231d;

    /* renamed from: e, reason: collision with root package name */
    public String f413232e;

    /* renamed from: f, reason: collision with root package name */
    public jh5 f413233f;

    /* renamed from: g, reason: collision with root package name */
    public a20 f413234g;

    /* renamed from: h, reason: collision with root package name */
    public String f413235h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wa0)) {
            return false;
        }
        wa0 wa0Var = (wa0) fVar;
        return oy0.f.a(Integer.valueOf(this.f413231d), Integer.valueOf(wa0Var.f413231d)) && oy0.f.a(this.f413232e, wa0Var.f413232e) && oy0.f.a(this.f413233f, wa0Var.f413233f) && oy0.f.a(this.f413234g, wa0Var.f413234g) && oy0.f.a(this.f413235h, wa0Var.f413235h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413231d);
            String str = this.f413232e;
            if (str != null) {
                aVar.j(2, str);
            }
            jh5 jh5Var = this.f413233f;
            if (jh5Var != null) {
                aVar.i(3, jh5Var.computeSize());
                this.f413233f.writeFields(aVar);
            }
            a20 a20Var = this.f413234g;
            if (a20Var != null) {
                aVar.i(4, a20Var.computeSize());
                this.f413234g.writeFields(aVar);
            }
            String str2 = this.f413235h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413231d) + 0;
            String str3 = this.f413232e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            jh5 jh5Var2 = this.f413233f;
            if (jh5Var2 != null) {
                iE += gl5.a.i(3, jh5Var2.computeSize());
            }
            a20 a20Var2 = this.f413234g;
            if (a20Var2 != null) {
                iE += gl5.a.i(4, a20Var2.computeSize());
            }
            String str4 = this.f413235h;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
        wa0 wa0Var = (wa0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wa0Var.f413231d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wa0Var.f413232e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                jh5 jh5Var3 = new jh5();
                if (bArr != null && bArr.length > 0) {
                    jh5Var3.parseFrom(bArr);
                }
                wa0Var.f413233f = jh5Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            wa0Var.f413235h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            a20 a20Var3 = new a20();
            if (bArr2 != null && bArr2.length > 0) {
                a20Var3.parseFrom(bArr2);
            }
            wa0Var.f413234g = a20Var3;
        }
        return 0;
    }
}
