package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h6 f386427d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f386428e;

    /* renamed from: f, reason: collision with root package name */
    public String f386429f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g6)) {
            return false;
        }
        g6 g6Var = (g6) fVar;
        return oy0.f.a(this.f386427d, g6Var.f386427d) && oy0.f.a(this.f386428e, g6Var.f386428e) && oy0.f.a(this.f386429f, g6Var.f386429f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h6 h6Var = this.f386427d;
            if (h6Var != null) {
                aVar.i(1, h6Var.computeSize());
                this.f386427d.writeFields(aVar);
            }
            u0 u0Var = this.f386428e;
            if (u0Var != null) {
                aVar.i(2, u0Var.computeSize());
                this.f386428e.writeFields(aVar);
            }
            String str = this.f386429f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            h6 h6Var2 = this.f386427d;
            int i17 = h6Var2 != null ? 0 + gl5.a.i(1, h6Var2.computeSize()) : 0;
            u0 u0Var2 = this.f386428e;
            if (u0Var2 != null) {
                i17 += gl5.a.i(2, u0Var2.computeSize());
            }
            String str2 = this.f386429f;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        g6 g6Var = (g6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                h6 h6Var3 = new h6();
                if (bArr != null && bArr.length > 0) {
                    h6Var3.parseFrom(bArr);
                }
                g6Var.f386427d = h6Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            g6Var.f386429f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            u0 u0Var3 = new u0();
            if (bArr2 != null && bArr2.length > 0) {
                u0Var3.parseFrom(bArr2);
            }
            g6Var.f386428e = u0Var3;
        }
        return 0;
    }
}
