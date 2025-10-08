package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397222d;

    /* renamed from: e, reason: collision with root package name */
    public int f397223e;

    /* renamed from: f, reason: collision with root package name */
    public int f397224f;

    /* renamed from: g, reason: collision with root package name */
    public om6 f397225g;

    /* renamed from: h, reason: collision with root package name */
    public int f397226h;

    /* renamed from: i, reason: collision with root package name */
    public ne0 f397227i;

    /* renamed from: m, reason: collision with root package name */
    public String f397228m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d86)) {
            return false;
        }
        d86 d86Var = (d86) fVar;
        return oy0.f.a(this.f397222d, d86Var.f397222d) && oy0.f.a(Integer.valueOf(this.f397223e), Integer.valueOf(d86Var.f397223e)) && oy0.f.a(Integer.valueOf(this.f397224f), Integer.valueOf(d86Var.f397224f)) && oy0.f.a(this.f397225g, d86Var.f397225g) && oy0.f.a(Integer.valueOf(this.f397226h), Integer.valueOf(d86Var.f397226h)) && oy0.f.a(this.f397227i, d86Var.f397227i) && oy0.f.a(this.f397228m, d86Var.f397228m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397222d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f397223e);
            aVar.e(3, this.f397224f);
            om6 om6Var = this.f397225g;
            if (om6Var != null) {
                aVar.i(4, om6Var.computeSize());
                this.f397225g.writeFields(aVar);
            }
            aVar.e(5, this.f397226h);
            ne0 ne0Var = this.f397227i;
            if (ne0Var != null) {
                aVar.i(6, ne0Var.computeSize());
                this.f397227i.writeFields(aVar);
            }
            String str2 = this.f397228m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f397222d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f397223e) + gl5.a.e(3, this.f397224f);
            om6 om6Var2 = this.f397225g;
            if (om6Var2 != null) {
                iJ += gl5.a.i(4, om6Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(5, this.f397226h);
            ne0 ne0Var2 = this.f397227i;
            if (ne0Var2 != null) {
                iE += gl5.a.i(6, ne0Var2.computeSize());
            }
            String str4 = this.f397228m;
            return str4 != null ? iE + gl5.a.j(7, str4) : iE;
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
        d86 d86Var = (d86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d86Var.f397222d = aVar3.k(iIntValue);
                return 0;
            case 2:
                d86Var.f397223e = aVar3.g(iIntValue);
                return 0;
            case 3:
                d86Var.f397224f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    om6 om6Var3 = new om6();
                    if (bArr != null && bArr.length > 0) {
                        om6Var3.parseFrom(bArr);
                    }
                    d86Var.f397225g = om6Var3;
                }
                return 0;
            case 5:
                d86Var.f397226h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ne0 ne0Var3 = new ne0();
                    if (bArr2 != null && bArr2.length > 0) {
                        ne0Var3.parseFrom(bArr2);
                    }
                    d86Var.f397227i = ne0Var3;
                }
                return 0;
            case 7:
                d86Var.f397228m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
