package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class wl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f413518d;

    /* renamed from: e, reason: collision with root package name */
    public ba4 f413519e;

    /* renamed from: f, reason: collision with root package name */
    public String f413520f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wl)) {
            return false;
        }
        wl wlVar = (wl) fVar;
        return oy0.f.a(Boolean.valueOf(this.f413518d), Boolean.valueOf(wlVar.f413518d)) && oy0.f.a(this.f413519e, wlVar.f413519e) && oy0.f.a(this.f413520f, wlVar.f413520f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f413518d);
            ba4 ba4Var = this.f413519e;
            if (ba4Var != null) {
                aVar.i(2, ba4Var.computeSize());
                this.f413519e.writeFields(aVar);
            }
            String str = this.f413520f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f413518d) + 0;
            ba4 ba4Var2 = this.f413519e;
            if (ba4Var2 != null) {
                iA += gl5.a.i(2, ba4Var2.computeSize());
            }
            String str2 = this.f413520f;
            return str2 != null ? iA + gl5.a.j(3, str2) : iA;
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
        wl wlVar = (wl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wlVar.f413518d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            wlVar.f413520f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ba4 ba4Var3 = new ba4();
            if (bArr != null && bArr.length > 0) {
                ba4Var3.parseFrom(bArr);
            }
            wlVar.f413519e = ba4Var3;
        }
        return 0;
    }
}
