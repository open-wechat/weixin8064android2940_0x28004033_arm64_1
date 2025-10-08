package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bh6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395570d;

    /* renamed from: e, reason: collision with root package name */
    public int f395571e;

    /* renamed from: f, reason: collision with root package name */
    public String f395572f;

    /* renamed from: g, reason: collision with root package name */
    public String f395573g;

    /* renamed from: h, reason: collision with root package name */
    public String f395574h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bh6)) {
            return false;
        }
        bh6 bh6Var = (bh6) fVar;
        return oy0.f.a(this.BaseResponse, bh6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395570d), Integer.valueOf(bh6Var.f395570d)) && oy0.f.a(Integer.valueOf(this.f395571e), Integer.valueOf(bh6Var.f395571e)) && oy0.f.a(this.f395572f, bh6Var.f395572f) && oy0.f.a(this.f395573g, bh6Var.f395573g) && oy0.f.a(this.f395574h, bh6Var.f395574h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f395570d);
            aVar.e(3, this.f395571e);
            String str = this.f395572f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f395573g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f395574h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395570d) + gl5.a.e(3, this.f395571e);
            String str4 = this.f395572f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f395573g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            String str6 = this.f395574h;
            return str6 != null ? i17 + gl5.a.j(6, str6) : i17;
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
        bh6 bh6Var = (bh6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    bh6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                bh6Var.f395570d = aVar3.g(iIntValue);
                return 0;
            case 3:
                bh6Var.f395571e = aVar3.g(iIntValue);
                return 0;
            case 4:
                bh6Var.f395572f = aVar3.k(iIntValue);
                return 0;
            case 5:
                bh6Var.f395573g = aVar3.k(iIntValue);
                return 0;
            case 6:
                bh6Var.f395574h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
