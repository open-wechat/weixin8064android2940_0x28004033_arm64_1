package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class w35 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413131d;

    /* renamed from: e, reason: collision with root package name */
    public int f413132e;

    /* renamed from: f, reason: collision with root package name */
    public String f413133f;

    /* renamed from: g, reason: collision with root package name */
    public wb4 f413134g;

    /* renamed from: h, reason: collision with root package name */
    public c60 f413135h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w35)) {
            return false;
        }
        w35 w35Var = (w35) fVar;
        return oy0.f.a(this.f413131d, w35Var.f413131d) && oy0.f.a(Integer.valueOf(this.f413132e), Integer.valueOf(w35Var.f413132e)) && oy0.f.a(this.f413133f, w35Var.f413133f) && oy0.f.a(this.f413134g, w35Var.f413134g) && oy0.f.a(this.f413135h, w35Var.f413135h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413131d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413132e);
            String str2 = this.f413133f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            wb4 wb4Var = this.f413134g;
            if (wb4Var != null) {
                aVar.i(4, wb4Var.computeSize());
                this.f413134g.writeFields(aVar);
            }
            c60 c60Var = this.f413135h;
            if (c60Var != null) {
                aVar.i(5, c60Var.computeSize());
                this.f413135h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f413131d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f413132e);
            String str4 = this.f413133f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            wb4 wb4Var2 = this.f413134g;
            if (wb4Var2 != null) {
                iJ += gl5.a.i(4, wb4Var2.computeSize());
            }
            c60 c60Var2 = this.f413135h;
            return c60Var2 != null ? iJ + gl5.a.i(5, c60Var2.computeSize()) : iJ;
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
        w35 w35Var = (w35) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            w35Var.f413131d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            w35Var.f413132e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            w35Var.f413133f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                wb4 wb4Var3 = new wb4();
                if (bArr != null && bArr.length > 0) {
                    wb4Var3.parseFrom(bArr);
                }
                w35Var.f413134g = wb4Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            c60 c60Var3 = new c60();
            if (bArr2 != null && bArr2.length > 0) {
                c60Var3.parseFrom(bArr2);
            }
            w35Var.f413135h = c60Var3;
        }
        return 0;
    }
}
