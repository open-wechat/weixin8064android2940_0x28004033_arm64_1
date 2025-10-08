package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zt5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g86 f416376d;

    /* renamed from: e, reason: collision with root package name */
    public ug5 f416377e;

    /* renamed from: f, reason: collision with root package name */
    public int f416378f;

    /* renamed from: g, reason: collision with root package name */
    public String f416379g;

    /* renamed from: h, reason: collision with root package name */
    public jh5 f416380h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zt5)) {
            return false;
        }
        zt5 zt5Var = (zt5) fVar;
        return oy0.f.a(this.f416376d, zt5Var.f416376d) && oy0.f.a(this.f416377e, zt5Var.f416377e) && oy0.f.a(Integer.valueOf(this.f416378f), Integer.valueOf(zt5Var.f416378f)) && oy0.f.a(this.f416379g, zt5Var.f416379g) && oy0.f.a(this.f416380h, zt5Var.f416380h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f416376d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f416376d.writeFields(aVar);
            }
            ug5 ug5Var = this.f416377e;
            if (ug5Var != null) {
                aVar.i(2, ug5Var.computeSize());
                this.f416377e.writeFields(aVar);
            }
            aVar.e(3, this.f416378f);
            String str = this.f416379g;
            if (str != null) {
                aVar.j(4, str);
            }
            jh5 jh5Var = this.f416380h;
            if (jh5Var != null) {
                aVar.i(5, jh5Var.computeSize());
                this.f416380h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var2 = this.f416376d;
            int i17 = g86Var2 != null ? 0 + gl5.a.i(1, g86Var2.computeSize()) : 0;
            ug5 ug5Var2 = this.f416377e;
            if (ug5Var2 != null) {
                i17 += gl5.a.i(2, ug5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f416378f);
            String str2 = this.f416379g;
            if (str2 != null) {
                iE += gl5.a.j(4, str2);
            }
            jh5 jh5Var2 = this.f416380h;
            return jh5Var2 != null ? iE + gl5.a.i(5, jh5Var2.computeSize()) : iE;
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
        zt5 zt5Var = (zt5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                g86 g86Var3 = new g86();
                if (bArr != null && bArr.length > 0) {
                    g86Var3.parseFrom(bArr);
                }
                zt5Var.f416376d = g86Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ug5 ug5Var3 = new ug5();
                if (bArr2 != null && bArr2.length > 0) {
                    ug5Var3.parseFrom(bArr2);
                }
                zt5Var.f416377e = ug5Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            zt5Var.f416378f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            zt5Var.f416379g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            jh5 jh5Var3 = new jh5();
            if (bArr3 != null && bArr3.length > 0) {
                jh5Var3.parseFrom(bArr3);
            }
            zt5Var.f416380h = jh5Var3;
        }
        return 0;
    }
}
