package vv2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f386355d;

    /* renamed from: e */
    public String f386356e;

    /* renamed from: f */
    public int f386357f;

    /* renamed from: g */
    public String f386358g;

    /* renamed from: h */
    public boolean f386359h;

    /* renamed from: i */
    public f1 f386360i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) fVar;
        return oy0.f.a(Integer.valueOf(this.f386355d), Integer.valueOf(e1Var.f386355d)) && oy0.f.a(this.f386356e, e1Var.f386356e) && oy0.f.a(Integer.valueOf(this.f386357f), Integer.valueOf(e1Var.f386357f)) && oy0.f.a(this.f386358g, e1Var.f386358g) && oy0.f.a(Boolean.valueOf(this.f386359h), Boolean.valueOf(e1Var.f386359h)) && oy0.f.a(this.f386360i, e1Var.f386360i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386355d);
            String str = this.f386356e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f386357f);
            String str2 = this.f386358g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f386359h);
            f1 f1Var = this.f386360i;
            if (f1Var != null) {
                aVar.i(6, f1Var.computeSize());
                this.f386360i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386355d) + 0;
            String str3 = this.f386356e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iE2 = iE + gl5.a.e(3, this.f386357f);
            String str4 = this.f386358g;
            if (str4 != null) {
                iE2 += gl5.a.j(4, str4);
            }
            int iA = iE2 + gl5.a.a(5, this.f386359h);
            f1 f1Var2 = this.f386360i;
            return f1Var2 != null ? iA + gl5.a.i(6, f1Var2.computeSize()) : iA;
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
        e1 e1Var = (e1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e1Var.f386355d = aVar3.g(iIntValue);
                return 0;
            case 2:
                e1Var.f386356e = aVar3.k(iIntValue);
                return 0;
            case 3:
                e1Var.f386357f = aVar3.g(iIntValue);
                return 0;
            case 4:
                e1Var.f386358g = aVar3.k(iIntValue);
                return 0;
            case 5:
                e1Var.f386359h = aVar3.c(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f1 f1Var3 = new f1();
                    if (bArr != null && bArr.length > 0) {
                        f1Var3.parseFrom(bArr);
                    }
                    e1Var.f386360i = f1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
