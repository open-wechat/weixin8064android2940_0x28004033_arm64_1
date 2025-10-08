package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ug5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f411592d;

    /* renamed from: e */
    public int f411593e;

    /* renamed from: f */
    public jh5 f411594f;

    /* renamed from: g */
    public g86 f411595g;

    /* renamed from: h */
    public String f411596h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ug5)) {
            return false;
        }
        ug5 ug5Var = (ug5) fVar;
        return oy0.f.a(Integer.valueOf(this.f411592d), Integer.valueOf(ug5Var.f411592d)) && oy0.f.a(Integer.valueOf(this.f411593e), Integer.valueOf(ug5Var.f411593e)) && oy0.f.a(this.f411594f, ug5Var.f411594f) && oy0.f.a(this.f411595g, ug5Var.f411595g) && oy0.f.a(this.f411596h, ug5Var.f411596h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411592d);
            aVar.e(2, this.f411593e);
            jh5 jh5Var = this.f411594f;
            if (jh5Var != null) {
                aVar.i(3, jh5Var.computeSize());
                this.f411594f.writeFields(aVar);
            }
            g86 g86Var = this.f411595g;
            if (g86Var != null) {
                aVar.i(4, g86Var.computeSize());
                this.f411595g.writeFields(aVar);
            }
            String str = this.f411596h;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411592d) + 0 + gl5.a.e(2, this.f411593e);
            jh5 jh5Var2 = this.f411594f;
            if (jh5Var2 != null) {
                iE += gl5.a.i(3, jh5Var2.computeSize());
            }
            g86 g86Var2 = this.f411595g;
            if (g86Var2 != null) {
                iE += gl5.a.i(4, g86Var2.computeSize());
            }
            String str2 = this.f411596h;
            return str2 != null ? iE + gl5.a.j(5, str2) : iE;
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
        ug5 ug5Var = (ug5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ug5Var.f411592d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ug5Var.f411593e = aVar3.g(iIntValue);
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
                ug5Var.f411594f = jh5Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            ug5Var.f411596h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            g86 g86Var3 = new g86();
            if (bArr2 != null && bArr2.length > 0) {
                g86Var3.parseFrom(bArr2);
            }
            ug5Var.f411595g = g86Var3;
        }
        return 0;
    }
}
