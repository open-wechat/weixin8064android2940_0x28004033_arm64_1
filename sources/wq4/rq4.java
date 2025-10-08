package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rq4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g86 f409222d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f409223e;

    /* renamed from: f, reason: collision with root package name */
    public t56 f409224f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f409225g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f409226h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rq4)) {
            return false;
        }
        rq4 rq4Var = (rq4) fVar;
        return oy0.f.a(this.f409222d, rq4Var.f409222d) && oy0.f.a(this.f409223e, rq4Var.f409223e) && oy0.f.a(this.f409224f, rq4Var.f409224f) && oy0.f.a(Boolean.valueOf(this.f409225g), Boolean.valueOf(rq4Var.f409225g)) && oy0.f.a(Boolean.valueOf(this.f409226h), Boolean.valueOf(rq4Var.f409226h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f409222d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f409222d.writeFields(aVar);
            }
            g86 g86Var2 = this.f409223e;
            if (g86Var2 != null) {
                aVar.i(2, g86Var2.computeSize());
                this.f409223e.writeFields(aVar);
            }
            t56 t56Var = this.f409224f;
            if (t56Var != null) {
                aVar.i(3, t56Var.computeSize());
                this.f409224f.writeFields(aVar);
            }
            aVar.a(4, this.f409225g);
            aVar.a(5, this.f409226h);
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var3 = this.f409222d;
            int i17 = g86Var3 != null ? 0 + gl5.a.i(1, g86Var3.computeSize()) : 0;
            g86 g86Var4 = this.f409223e;
            if (g86Var4 != null) {
                i17 += gl5.a.i(2, g86Var4.computeSize());
            }
            t56 t56Var2 = this.f409224f;
            if (t56Var2 != null) {
                i17 += gl5.a.i(3, t56Var2.computeSize());
            }
            return i17 + gl5.a.a(4, this.f409225g) + gl5.a.a(5, this.f409226h);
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
        rq4 rq4Var = (rq4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                g86 g86Var5 = new g86();
                if (bArr != null && bArr.length > 0) {
                    g86Var5.parseFrom(bArr);
                }
                rq4Var.f409222d = g86Var5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                g86 g86Var6 = new g86();
                if (bArr2 != null && bArr2.length > 0) {
                    g86Var6.parseFrom(bArr2);
                }
                rq4Var.f409223e = g86Var6;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                rq4Var.f409225g = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            rq4Var.f409226h = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            t56 t56Var3 = new t56();
            if (bArr3 != null && bArr3.length > 0) {
                t56Var3.parseFrom(bArr3);
            }
            rq4Var.f409224f = t56Var3;
        }
        return 0;
    }
}
