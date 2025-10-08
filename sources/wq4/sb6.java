package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sb6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409775d;

    /* renamed from: e, reason: collision with root package name */
    public String f409776e;

    /* renamed from: f, reason: collision with root package name */
    public String f409777f;

    /* renamed from: g, reason: collision with root package name */
    public String f409778g;

    /* renamed from: h, reason: collision with root package name */
    public mc5 f409779h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sb6)) {
            return false;
        }
        sb6 sb6Var = (sb6) fVar;
        return oy0.f.a(this.BaseResponse, sb6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409775d), Integer.valueOf(sb6Var.f409775d)) && oy0.f.a(this.f409776e, sb6Var.f409776e) && oy0.f.a(this.f409777f, sb6Var.f409777f) && oy0.f.a(this.f409778g, sb6Var.f409778g) && oy0.f.a(this.f409779h, sb6Var.f409779h);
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
            aVar.e(2, this.f409775d);
            String str = this.f409776e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f409777f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f409778g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            mc5 mc5Var = this.f409779h;
            if (mc5Var != null) {
                aVar.i(6, mc5Var.computeSize());
                this.f409779h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409775d);
            String str4 = this.f409776e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f409777f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f409778g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            mc5 mc5Var2 = this.f409779h;
            return mc5Var2 != null ? i17 + gl5.a.i(6, mc5Var2.computeSize()) : i17;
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
        sb6 sb6Var = (sb6) objArr[1];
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
                    sb6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                sb6Var.f409775d = aVar3.g(iIntValue);
                return 0;
            case 3:
                sb6Var.f409776e = aVar3.k(iIntValue);
                return 0;
            case 4:
                sb6Var.f409777f = aVar3.k(iIntValue);
                return 0;
            case 5:
                sb6Var.f409778g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    mc5 mc5Var3 = new mc5();
                    if (bArr2 != null && bArr2.length > 0) {
                        mc5Var3.parseFrom(bArr2);
                    }
                    sb6Var.f409779h = mc5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
