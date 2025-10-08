package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class xy2 extends yf5 {

    /* renamed from: d */
    public String f414730d;

    /* renamed from: e */
    public String f414731e;

    /* renamed from: f */
    public int f414732f;

    /* renamed from: g */
    public String f414733g;

    /* renamed from: h */
    public st6 f414734h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xy2)) {
            return false;
        }
        xy2 xy2Var = (xy2) fVar;
        return oy0.f.a(this.BaseResponse, xy2Var.BaseResponse) && oy0.f.a(this.f414730d, xy2Var.f414730d) && oy0.f.a(this.f414731e, xy2Var.f414731e) && oy0.f.a(Integer.valueOf(this.f414732f), Integer.valueOf(xy2Var.f414732f)) && oy0.f.a(this.f414733g, xy2Var.f414733g) && oy0.f.a(this.f414734h, xy2Var.f414734h);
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
            String str = this.f414730d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414731e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f414732f);
            String str3 = this.f414733g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            st6 st6Var = this.f414734h;
            if (st6Var != null) {
                aVar.i(6, st6Var.computeSize());
                this.f414734h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f414730d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f414731e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f414732f);
            String str6 = this.f414733g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            st6 st6Var2 = this.f414734h;
            return st6Var2 != null ? iE + gl5.a.i(6, st6Var2.computeSize()) : iE;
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
        xy2 xy2Var = (xy2) objArr[1];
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
                    xy2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                xy2Var.f414730d = aVar3.k(iIntValue);
                return 0;
            case 3:
                xy2Var.f414731e = aVar3.k(iIntValue);
                return 0;
            case 4:
                xy2Var.f414732f = aVar3.g(iIntValue);
                return 0;
            case 5:
                xy2Var.f414733g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    st6 st6Var3 = new st6();
                    if (bArr2 != null && bArr2.length > 0) {
                        st6Var3.parseFrom(bArr2);
                    }
                    xy2Var.f414734h = st6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
