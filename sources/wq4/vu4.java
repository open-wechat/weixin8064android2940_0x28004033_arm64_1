package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vu4 extends yf5 {

    /* renamed from: d */
    public int f412861d;

    /* renamed from: e */
    public String f412862e;

    /* renamed from: f */
    public String f412863f;

    /* renamed from: g */
    public int f412864g;

    /* renamed from: h */
    public long f412865h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vu4)) {
            return false;
        }
        vu4 vu4Var = (vu4) fVar;
        return oy0.f.a(this.BaseResponse, vu4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f412861d), Integer.valueOf(vu4Var.f412861d)) && oy0.f.a(this.f412862e, vu4Var.f412862e) && oy0.f.a(this.f412863f, vu4Var.f412863f) && oy0.f.a(Integer.valueOf(this.f412864g), Integer.valueOf(vu4Var.f412864g)) && oy0.f.a(Long.valueOf(this.f412865h), Long.valueOf(vu4Var.f412865h));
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
            aVar.e(2, this.f412861d);
            String str = this.f412862e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f412863f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f412864g);
            aVar.h(100, this.f412865h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412861d);
            String str3 = this.f412862e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f412863f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.e(5, this.f412864g) + gl5.a.h(100, this.f412865h);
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
        vu4 vu4Var = (vu4) objArr[1];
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
                vu4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            vu4Var.f412861d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vu4Var.f412862e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            vu4Var.f412863f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            vu4Var.f412864g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        vu4Var.f412865h = aVar3.i(iIntValue);
        return 0;
    }
}
