package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hb5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400715d;

    /* renamed from: e, reason: collision with root package name */
    public String f400716e;

    /* renamed from: f, reason: collision with root package name */
    public int f400717f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f400718g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hb5)) {
            return false;
        }
        hb5 hb5Var = (hb5) fVar;
        return oy0.f.a(this.BaseResponse, hb5Var.BaseResponse) && oy0.f.a(this.f400715d, hb5Var.f400715d) && oy0.f.a(this.f400716e, hb5Var.f400716e) && oy0.f.a(Integer.valueOf(this.f400717f), Integer.valueOf(hb5Var.f400717f)) && oy0.f.a(this.f400718g, hb5Var.f400718g);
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
            String str = this.f400715d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400716e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f400717f);
            nh5 nh5Var = this.f400718g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f400718g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f400715d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f400716e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f400717f);
            nh5 nh5Var2 = this.f400718g;
            return nh5Var2 != null ? iE + gl5.a.i(5, nh5Var2.computeSize()) : iE;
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
        hb5 hb5Var = (hb5) objArr[1];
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
                hb5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            hb5Var.f400715d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hb5Var.f400716e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            hb5Var.f400717f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nh5 nh5Var3 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var3.b(bArr2);
            }
            hb5Var.f400718g = nh5Var3;
        }
        return 0;
    }
}
