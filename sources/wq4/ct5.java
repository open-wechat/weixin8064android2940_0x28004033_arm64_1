package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ct5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396766d;

    /* renamed from: e, reason: collision with root package name */
    public String f396767e;

    /* renamed from: f, reason: collision with root package name */
    public ak6 f396768f;

    /* renamed from: g, reason: collision with root package name */
    public String f396769g;

    /* renamed from: h, reason: collision with root package name */
    public String f396770h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ct5)) {
            return false;
        }
        ct5 ct5Var = (ct5) fVar;
        return oy0.f.a(this.f396766d, ct5Var.f396766d) && oy0.f.a(this.f396767e, ct5Var.f396767e) && oy0.f.a(this.f396768f, ct5Var.f396768f) && oy0.f.a(this.f396769g, ct5Var.f396769g) && oy0.f.a(this.f396770h, ct5Var.f396770h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396766d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396767e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            ak6 ak6Var = this.f396768f;
            if (ak6Var != null) {
                aVar.i(3, ak6Var.computeSize());
                this.f396768f.writeFields(aVar);
            }
            String str3 = this.f396769g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f396770h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f396766d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f396767e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            ak6 ak6Var2 = this.f396768f;
            if (ak6Var2 != null) {
                iJ += gl5.a.i(3, ak6Var2.computeSize());
            }
            String str7 = this.f396769g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f396770h;
            return str8 != null ? iJ + gl5.a.j(5, str8) : iJ;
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
        ct5 ct5Var = (ct5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ct5Var.f396766d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ct5Var.f396767e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                ct5Var.f396769g = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            ct5Var.f396770h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ak6 ak6Var3 = new ak6();
            if (bArr != null && bArr.length > 0) {
                ak6Var3.parseFrom(bArr);
            }
            ct5Var.f396768f = ak6Var3;
        }
        return 0;
    }
}
