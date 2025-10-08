package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u84 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411404d;

    /* renamed from: e, reason: collision with root package name */
    public String f411405e;

    /* renamed from: f, reason: collision with root package name */
    public String f411406f;

    /* renamed from: g, reason: collision with root package name */
    public int f411407g;

    /* renamed from: h, reason: collision with root package name */
    public String f411408h;

    /* renamed from: i, reason: collision with root package name */
    public qr f411409i;

    /* renamed from: m, reason: collision with root package name */
    public String f411410m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u84)) {
            return false;
        }
        u84 u84Var = (u84) fVar;
        return oy0.f.a(this.f411404d, u84Var.f411404d) && oy0.f.a(this.f411405e, u84Var.f411405e) && oy0.f.a(this.f411406f, u84Var.f411406f) && oy0.f.a(Integer.valueOf(this.f411407g), Integer.valueOf(u84Var.f411407g)) && oy0.f.a(this.f411408h, u84Var.f411408h) && oy0.f.a(this.f411409i, u84Var.f411409i) && oy0.f.a(this.f411410m, u84Var.f411410m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411404d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411405e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f411406f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f411407g);
            String str4 = this.f411408h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            qr qrVar = this.f411409i;
            if (qrVar != null) {
                aVar.i(6, qrVar.computeSize());
                this.f411409i.writeFields(aVar);
            }
            String str5 = this.f411410m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f411404d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f411405e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f411406f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f411407g);
            String str9 = this.f411408h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            qr qrVar2 = this.f411409i;
            if (qrVar2 != null) {
                iE += gl5.a.i(6, qrVar2.computeSize());
            }
            String str10 = this.f411410m;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        u84 u84Var = (u84) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                u84Var.f411404d = aVar3.k(iIntValue);
                return 0;
            case 2:
                u84Var.f411405e = aVar3.k(iIntValue);
                return 0;
            case 3:
                u84Var.f411406f = aVar3.k(iIntValue);
                return 0;
            case 4:
                u84Var.f411407g = aVar3.g(iIntValue);
                return 0;
            case 5:
                u84Var.f411408h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qr qrVar3 = new qr();
                    if (bArr != null && bArr.length > 0) {
                        qrVar3.parseFrom(bArr);
                    }
                    u84Var.f411409i = qrVar3;
                }
                return 0;
            case 7:
                u84Var.f411410m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
