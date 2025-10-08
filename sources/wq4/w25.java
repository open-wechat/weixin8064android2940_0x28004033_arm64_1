package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class w25 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413098d;

    /* renamed from: e, reason: collision with root package name */
    public int f413099e;

    /* renamed from: f, reason: collision with root package name */
    public long f413100f;

    /* renamed from: g, reason: collision with root package name */
    public long f413101g;

    /* renamed from: h, reason: collision with root package name */
    public int f413102h;

    /* renamed from: i, reason: collision with root package name */
    public long f413103i;

    /* renamed from: m, reason: collision with root package name */
    public int f413104m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w25)) {
            return false;
        }
        w25 w25Var = (w25) fVar;
        return oy0.f.a(this.BaseRequest, w25Var.BaseRequest) && oy0.f.a(this.f413098d, w25Var.f413098d) && oy0.f.a(Integer.valueOf(this.f413099e), Integer.valueOf(w25Var.f413099e)) && oy0.f.a(Long.valueOf(this.f413100f), Long.valueOf(w25Var.f413100f)) && oy0.f.a(Long.valueOf(this.f413101g), Long.valueOf(w25Var.f413101g)) && oy0.f.a(Integer.valueOf(this.f413102h), Integer.valueOf(w25Var.f413102h)) && oy0.f.a(Long.valueOf(this.f413103i), Long.valueOf(w25Var.f413103i)) && oy0.f.a(Integer.valueOf(this.f413104m), Integer.valueOf(w25Var.f413104m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f413098d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f413099e);
            aVar.h(4, this.f413100f);
            aVar.h(5, this.f413101g);
            aVar.e(6, this.f413102h);
            aVar.h(7, this.f413103i);
            aVar.e(8, this.f413104m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f413098d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f413099e) + gl5.a.h(4, this.f413100f) + gl5.a.h(5, this.f413101g) + gl5.a.e(6, this.f413102h) + gl5.a.h(7, this.f413103i) + gl5.a.e(8, this.f413104m);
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
        w25 w25Var = (w25) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    w25Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                w25Var.f413098d = aVar3.k(iIntValue);
                return 0;
            case 3:
                w25Var.f413099e = aVar3.g(iIntValue);
                return 0;
            case 4:
                w25Var.f413100f = aVar3.i(iIntValue);
                return 0;
            case 5:
                w25Var.f413101g = aVar3.i(iIntValue);
                return 0;
            case 6:
                w25Var.f413102h = aVar3.g(iIntValue);
                return 0;
            case 7:
                w25Var.f413103i = aVar3.i(iIntValue);
                return 0;
            case 8:
                w25Var.f413104m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
