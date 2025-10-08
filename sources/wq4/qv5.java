package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qv5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408552d;

    /* renamed from: e, reason: collision with root package name */
    public int f408553e;

    /* renamed from: f, reason: collision with root package name */
    public String f408554f;

    /* renamed from: g, reason: collision with root package name */
    public int f408555g;

    /* renamed from: h, reason: collision with root package name */
    public int f408556h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qv5)) {
            return false;
        }
        qv5 qv5Var = (qv5) fVar;
        return oy0.f.a(this.BaseRequest, qv5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f408552d), Integer.valueOf(qv5Var.f408552d)) && oy0.f.a(Integer.valueOf(this.f408553e), Integer.valueOf(qv5Var.f408553e)) && oy0.f.a(this.f408554f, qv5Var.f408554f) && oy0.f.a(Integer.valueOf(this.f408555g), Integer.valueOf(qv5Var.f408555g)) && oy0.f.a(Integer.valueOf(this.f408556h), Integer.valueOf(qv5Var.f408556h));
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
            aVar.e(2, this.f408552d);
            aVar.e(3, this.f408553e);
            String str = this.f408554f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f408555g);
            aVar.e(6, this.f408556h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408552d) + gl5.a.e(3, this.f408553e);
            String str2 = this.f408554f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.e(5, this.f408555g) + gl5.a.e(6, this.f408556h);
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
        qv5 qv5Var = (qv5) objArr[1];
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
                    qv5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                qv5Var.f408552d = aVar3.g(iIntValue);
                return 0;
            case 3:
                qv5Var.f408553e = aVar3.g(iIntValue);
                return 0;
            case 4:
                qv5Var.f408554f = aVar3.k(iIntValue);
                return 0;
            case 5:
                qv5Var.f408555g = aVar3.g(iIntValue);
                return 0;
            case 6:
                qv5Var.f408556h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
