package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mi5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404920d;

    /* renamed from: e, reason: collision with root package name */
    public String f404921e;

    /* renamed from: f, reason: collision with root package name */
    public int f404922f;

    /* renamed from: g, reason: collision with root package name */
    public String f404923g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mi5)) {
            return false;
        }
        mi5 mi5Var = (mi5) fVar;
        return oy0.f.a(this.BaseResponse, mi5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404920d), Integer.valueOf(mi5Var.f404920d)) && oy0.f.a(this.f404921e, mi5Var.f404921e) && oy0.f.a(Integer.valueOf(this.f404922f), Integer.valueOf(mi5Var.f404922f)) && oy0.f.a(this.f404923g, mi5Var.f404923g);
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
            aVar.e(2, this.f404920d);
            String str = this.f404921e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f404922f);
            String str2 = this.f404923g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404920d);
            String str3 = this.f404921e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f404922f);
            String str4 = this.f404923g;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
        mi5 mi5Var = (mi5) objArr[1];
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
                mi5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            mi5Var.f404920d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mi5Var.f404921e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            mi5Var.f404922f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        mi5Var.f404923g = aVar3.k(iIntValue);
        return 0;
    }
}
