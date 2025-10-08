package vv2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class p3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f386675d;

    /* renamed from: e */
    public String f386676e;

    /* renamed from: f */
    public c6 f386677f;

    /* renamed from: g */
    public f3 f386678g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) fVar;
        return oy0.f.a(Integer.valueOf(this.f386675d), Integer.valueOf(p3Var.f386675d)) && oy0.f.a(this.f386676e, p3Var.f386676e) && oy0.f.a(this.f386677f, p3Var.f386677f) && oy0.f.a(this.f386678g, p3Var.f386678g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386675d);
            String str = this.f386676e;
            if (str != null) {
                aVar.j(2, str);
            }
            c6 c6Var = this.f386677f;
            if (c6Var != null) {
                aVar.i(3, c6Var.computeSize());
                this.f386677f.writeFields(aVar);
            }
            f3 f3Var = this.f386678g;
            if (f3Var != null) {
                aVar.i(4, f3Var.computeSize());
                this.f386678g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386675d) + 0;
            String str2 = this.f386676e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            c6 c6Var2 = this.f386677f;
            if (c6Var2 != null) {
                iE += gl5.a.i(3, c6Var2.computeSize());
            }
            f3 f3Var2 = this.f386678g;
            return f3Var2 != null ? iE + gl5.a.i(4, f3Var2.computeSize()) : iE;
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
        p3 p3Var = (p3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p3Var.f386675d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            p3Var.f386676e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                c6 c6Var3 = new c6();
                if (bArr != null && bArr.length > 0) {
                    c6Var3.parseFrom(bArr);
                }
                p3Var.f386677f = c6Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            f3 f3Var3 = new f3();
            if (bArr2 != null && bArr2.length > 0) {
                f3Var3.parseFrom(bArr2);
            }
            p3Var.f386678g = f3Var3;
        }
        return 0;
    }
}
