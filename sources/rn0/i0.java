package rn0;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f347305d;

    /* renamed from: e, reason: collision with root package name */
    public String f347306e;

    /* renamed from: f, reason: collision with root package name */
    public String f347307f;

    /* renamed from: g, reason: collision with root package name */
    public h0 f347308g;

    /* renamed from: h, reason: collision with root package name */
    public g0 f347309h;

    /* renamed from: i, reason: collision with root package name */
    public String f347310i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(this.f347305d, i0Var.f347305d) && oy0.f.a(this.f347306e, i0Var.f347306e) && oy0.f.a(this.f347307f, i0Var.f347307f) && oy0.f.a(this.f347308g, i0Var.f347308g) && oy0.f.a(this.f347309h, i0Var.f347309h) && oy0.f.a(this.f347310i, i0Var.f347310i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f347305d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f347306e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f347307f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            h0 h0Var = this.f347308g;
            if (h0Var != null) {
                aVar.i(4, h0Var.computeSize());
                this.f347308g.writeFields(aVar);
            }
            g0 g0Var = this.f347309h;
            if (g0Var != null) {
                aVar.i(5, g0Var.computeSize());
                this.f347309h.writeFields(aVar);
            }
            String str4 = this.f347310i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f347305d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f347306e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f347307f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            h0 h0Var2 = this.f347308g;
            if (h0Var2 != null) {
                iJ += gl5.a.i(4, h0Var2.computeSize());
            }
            g0 g0Var2 = this.f347309h;
            if (g0Var2 != null) {
                iJ += gl5.a.i(5, g0Var2.computeSize());
            }
            String str8 = this.f347310i;
            return str8 != null ? iJ + gl5.a.j(6, str8) : iJ;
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
        i0 i0Var = (i0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                i0Var.f347305d = aVar3.k(iIntValue);
                return 0;
            case 2:
                i0Var.f347306e = aVar3.k(iIntValue);
                return 0;
            case 3:
                i0Var.f347307f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    h0 h0Var3 = new h0();
                    if (bArr != null && bArr.length > 0) {
                        h0Var3.parseFrom(bArr);
                    }
                    i0Var.f347308g = h0Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    g0 g0Var3 = new g0();
                    if (bArr2 != null && bArr2.length > 0) {
                        g0Var3.parseFrom(bArr2);
                    }
                    i0Var.f347309h = g0Var3;
                }
                return 0;
            case 6:
                i0Var.f347310i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
