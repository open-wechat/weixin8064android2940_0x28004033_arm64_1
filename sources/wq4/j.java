package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class j extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401994d = 268513600;

    /* renamed from: e, reason: collision with root package name */
    public String f401995e = "\u8bf7\u6c42\u4e0d\u6210\u529f\uff0c\u8bf7\u7a0d\u5019\u518d\u8bd5";

    /* renamed from: f, reason: collision with root package name */
    public String f401996f;

    /* renamed from: g, reason: collision with root package name */
    public String f401997g;

    /* renamed from: h, reason: collision with root package name */
    public g0 f401998h;

    /* renamed from: i, reason: collision with root package name */
    public a f401999i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.BaseResponse, jVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f401994d), Integer.valueOf(jVar.f401994d)) && oy0.f.a(this.f401995e, jVar.f401995e) && oy0.f.a(this.f401996f, jVar.f401996f) && oy0.f.a(this.f401997g, jVar.f401997g) && oy0.f.a(this.f401998h, jVar.f401998h) && oy0.f.a(this.f401999i, jVar.f401999i);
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
            aVar.e(2, this.f401994d);
            String str = this.f401995e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f401996f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f401997g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            g0 g0Var = this.f401998h;
            if (g0Var != null) {
                aVar.i(6, g0Var.computeSize());
                this.f401998h.writeFields(aVar);
            }
            a aVar2 = this.f401999i;
            if (aVar2 != null) {
                aVar.i(7, aVar2.computeSize());
                this.f401999i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401994d);
            String str4 = this.f401995e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f401996f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f401997g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            g0 g0Var2 = this.f401998h;
            if (g0Var2 != null) {
                i17 += gl5.a.i(6, g0Var2.computeSize());
            }
            a aVar3 = this.f401999i;
            return aVar3 != null ? i17 + gl5.a.i(7, aVar3.computeSize()) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    jVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                jVar.f401994d = aVar5.g(iIntValue);
                return 0;
            case 3:
                jVar.f401995e = aVar5.k(iIntValue);
                return 0;
            case 4:
                jVar.f401996f = aVar5.k(iIntValue);
                return 0;
            case 5:
                jVar.f401997g = aVar5.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    g0 g0Var3 = new g0();
                    if (bArr2 != null && bArr2.length > 0) {
                        g0Var3.parseFrom(bArr2);
                    }
                    jVar.f401998h = g0Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    a aVar6 = new a();
                    if (bArr3 != null && bArr3.length > 0) {
                        aVar6.parseFrom(bArr3);
                    }
                    jVar.f401999i = aVar6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
