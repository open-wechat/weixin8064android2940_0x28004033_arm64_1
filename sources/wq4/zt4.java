package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class zt4 extends yf5 {

    /* renamed from: d */
    public String f416370d;

    /* renamed from: e */
    public int f416371e;

    /* renamed from: f */
    public String f416372f;

    /* renamed from: g */
    public String f416373g;

    /* renamed from: h */
    public String f416374h;

    /* renamed from: i */
    public st6 f416375i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zt4)) {
            return false;
        }
        zt4 zt4Var = (zt4) fVar;
        return oy0.f.a(this.BaseResponse, zt4Var.BaseResponse) && oy0.f.a(this.f416370d, zt4Var.f416370d) && oy0.f.a(Integer.valueOf(this.f416371e), Integer.valueOf(zt4Var.f416371e)) && oy0.f.a(this.f416372f, zt4Var.f416372f) && oy0.f.a(this.f416373g, zt4Var.f416373g) && oy0.f.a(this.f416374h, zt4Var.f416374h) && oy0.f.a(this.f416375i, zt4Var.f416375i);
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
            String str = this.f416370d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f416371e);
            String str2 = this.f416372f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f416373g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f416374h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            st6 st6Var = this.f416375i;
            if (st6Var != null) {
                aVar.i(7, st6Var.computeSize());
                this.f416375i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f416370d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f416371e);
            String str6 = this.f416372f;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f416373g;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f416374h;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            st6 st6Var2 = this.f416375i;
            return st6Var2 != null ? iE + gl5.a.i(7, st6Var2.computeSize()) : iE;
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
        zt4 zt4Var = (zt4) objArr[1];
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
                    zt4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                zt4Var.f416370d = aVar3.k(iIntValue);
                return 0;
            case 3:
                zt4Var.f416371e = aVar3.g(iIntValue);
                return 0;
            case 4:
                zt4Var.f416372f = aVar3.k(iIntValue);
                return 0;
            case 5:
                zt4Var.f416373g = aVar3.k(iIntValue);
                return 0;
            case 6:
                zt4Var.f416374h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    st6 st6Var3 = new st6();
                    if (bArr2 != null && bArr2.length > 0) {
                        st6Var3.parseFrom(bArr2);
                    }
                    zt4Var.f416375i = st6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
