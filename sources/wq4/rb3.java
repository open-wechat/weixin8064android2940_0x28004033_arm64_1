package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class rb3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408936d;

    /* renamed from: e, reason: collision with root package name */
    public int f408937e;

    /* renamed from: f, reason: collision with root package name */
    public String f408938f;

    /* renamed from: g, reason: collision with root package name */
    public int f408939g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rb3)) {
            return false;
        }
        rb3 rb3Var = (rb3) fVar;
        return oy0.f.a(this.BaseResponse, rb3Var.BaseResponse) && oy0.f.a(this.f408936d, rb3Var.f408936d) && oy0.f.a(Integer.valueOf(this.f408937e), Integer.valueOf(rb3Var.f408937e)) && oy0.f.a(this.f408938f, rb3Var.f408938f) && oy0.f.a(Integer.valueOf(this.f408939g), Integer.valueOf(rb3Var.f408939g));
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
            String str = this.f408936d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f408937e);
            String str2 = this.f408938f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f408939g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f408936d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f408937e);
            String str4 = this.f408938f;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            return iE + gl5.a.e(5, this.f408939g);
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
        rb3 rb3Var = (rb3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                rb3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rb3Var.f408936d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rb3Var.f408937e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            rb3Var.f408938f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        rb3Var.f408939g = aVar3.g(iIntValue);
        return 0;
    }
}
