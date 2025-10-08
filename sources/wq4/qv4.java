package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class qv4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f408546d;

    /* renamed from: e, reason: collision with root package name */
    public int f408547e;

    /* renamed from: f, reason: collision with root package name */
    public String f408548f;

    /* renamed from: g, reason: collision with root package name */
    public int f408549g;

    /* renamed from: h, reason: collision with root package name */
    public int f408550h;

    /* renamed from: i, reason: collision with root package name */
    public String f408551i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qv4)) {
            return false;
        }
        qv4 qv4Var = (qv4) fVar;
        return oy0.f.a(this.BaseResponse, qv4Var.BaseResponse) && oy0.f.a(this.f408546d, qv4Var.f408546d) && oy0.f.a(Integer.valueOf(this.f408547e), Integer.valueOf(qv4Var.f408547e)) && oy0.f.a(this.f408548f, qv4Var.f408548f) && oy0.f.a(Integer.valueOf(this.f408549g), Integer.valueOf(qv4Var.f408549g)) && oy0.f.a(Integer.valueOf(this.f408550h), Integer.valueOf(qv4Var.f408550h)) && oy0.f.a(this.f408551i, qv4Var.f408551i);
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
            nh5 nh5Var = this.f408546d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f408546d.writeFields(aVar);
            }
            aVar.e(3, this.f408547e);
            String str = this.f408548f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f408549g);
            aVar.e(6, this.f408550h);
            String str2 = this.f408551i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f408546d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f408547e);
            String str3 = this.f408548f;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            int iE2 = iE + gl5.a.e(5, this.f408549g) + gl5.a.e(6, this.f408550h);
            String str4 = this.f408551i;
            return str4 != null ? iE2 + gl5.a.j(7, str4) : iE2;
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
        qv4 qv4Var = (qv4) objArr[1];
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
                    qv4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    qv4Var.f408546d = nh5Var3;
                }
                return 0;
            case 3:
                qv4Var.f408547e = aVar3.g(iIntValue);
                return 0;
            case 4:
                qv4Var.f408548f = aVar3.k(iIntValue);
                return 0;
            case 5:
                qv4Var.f408549g = aVar3.g(iIntValue);
                return 0;
            case 6:
                qv4Var.f408550h = aVar3.g(iIntValue);
                return 0;
            case 7:
                qv4Var.f408551i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
