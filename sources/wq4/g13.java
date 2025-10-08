package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g13 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399557d;

    /* renamed from: e, reason: collision with root package name */
    public String f399558e;

    /* renamed from: f, reason: collision with root package name */
    public int f399559f;

    /* renamed from: g, reason: collision with root package name */
    public String f399560g;

    /* renamed from: h, reason: collision with root package name */
    public String f399561h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g13)) {
            return false;
        }
        g13 g13Var = (g13) fVar;
        return oy0.f.a(this.BaseResponse, g13Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399557d), Integer.valueOf(g13Var.f399557d)) && oy0.f.a(this.f399558e, g13Var.f399558e) && oy0.f.a(Integer.valueOf(this.f399559f), Integer.valueOf(g13Var.f399559f)) && oy0.f.a(this.f399560g, g13Var.f399560g) && oy0.f.a(this.f399561h, g13Var.f399561h);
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
            aVar.e(2, this.f399557d);
            String str = this.f399558e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f399559f);
            String str2 = this.f399560g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f399561h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399557d);
            String str4 = this.f399558e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f399559f);
            String str5 = this.f399560g;
            if (str5 != null) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f399561h;
            return str6 != null ? iE + gl5.a.j(6, str6) : iE;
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
        g13 g13Var = (g13) objArr[1];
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
                    g13Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                g13Var.f399557d = aVar3.g(iIntValue);
                return 0;
            case 3:
                g13Var.f399558e = aVar3.k(iIntValue);
                return 0;
            case 4:
                g13Var.f399559f = aVar3.g(iIntValue);
                return 0;
            case 5:
                g13Var.f399560g = aVar3.k(iIntValue);
                return 0;
            case 6:
                g13Var.f399561h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
