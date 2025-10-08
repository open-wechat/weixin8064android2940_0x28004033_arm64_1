package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vu5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f412866d;

    /* renamed from: e, reason: collision with root package name */
    public long f412867e;

    /* renamed from: f, reason: collision with root package name */
    public uu5 f412868f;

    /* renamed from: g, reason: collision with root package name */
    public uu5 f412869g;

    /* renamed from: h, reason: collision with root package name */
    public String f412870h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vu5)) {
            return false;
        }
        vu5 vu5Var = (vu5) fVar;
        return oy0.f.a(Long.valueOf(this.f412866d), Long.valueOf(vu5Var.f412866d)) && oy0.f.a(Long.valueOf(this.f412867e), Long.valueOf(vu5Var.f412867e)) && oy0.f.a(this.f412868f, vu5Var.f412868f) && oy0.f.a(this.f412869g, vu5Var.f412869g) && oy0.f.a(this.f412870h, vu5Var.f412870h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f412866d);
            aVar.h(2, this.f412867e);
            uu5 uu5Var = this.f412868f;
            if (uu5Var != null) {
                aVar.i(3, uu5Var.computeSize());
                this.f412868f.writeFields(aVar);
            }
            uu5 uu5Var2 = this.f412869g;
            if (uu5Var2 != null) {
                aVar.i(4, uu5Var2.computeSize());
                this.f412869g.writeFields(aVar);
            }
            String str = this.f412870h;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f412866d) + 0 + gl5.a.h(2, this.f412867e);
            uu5 uu5Var3 = this.f412868f;
            if (uu5Var3 != null) {
                iH += gl5.a.i(3, uu5Var3.computeSize());
            }
            uu5 uu5Var4 = this.f412869g;
            if (uu5Var4 != null) {
                iH += gl5.a.i(4, uu5Var4.computeSize());
            }
            String str2 = this.f412870h;
            return str2 != null ? iH + gl5.a.j(5, str2) : iH;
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
        vu5 vu5Var = (vu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vu5Var.f412866d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vu5Var.f412867e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                uu5 uu5Var5 = new uu5();
                if (bArr != null && bArr.length > 0) {
                    uu5Var5.parseFrom(bArr);
                }
                vu5Var.f412868f = uu5Var5;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            vu5Var.f412870h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            uu5 uu5Var6 = new uu5();
            if (bArr2 != null && bArr2.length > 0) {
                uu5Var6.parseFrom(bArr2);
            }
            vu5Var.f412869g = uu5Var6;
        }
        return 0;
    }
}
