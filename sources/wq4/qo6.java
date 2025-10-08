package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qo6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408417d;

    /* renamed from: e, reason: collision with root package name */
    public long f408418e;

    /* renamed from: f, reason: collision with root package name */
    public long f408419f;

    /* renamed from: g, reason: collision with root package name */
    public String f408420g;

    /* renamed from: h, reason: collision with root package name */
    public long f408421h;

    /* renamed from: i, reason: collision with root package name */
    public int f408422i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qo6)) {
            return false;
        }
        qo6 qo6Var = (qo6) fVar;
        return oy0.f.a(this.BaseRequest, qo6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f408417d), Integer.valueOf(qo6Var.f408417d)) && oy0.f.a(Long.valueOf(this.f408418e), Long.valueOf(qo6Var.f408418e)) && oy0.f.a(Long.valueOf(this.f408419f), Long.valueOf(qo6Var.f408419f)) && oy0.f.a(this.f408420g, qo6Var.f408420g) && oy0.f.a(Long.valueOf(this.f408421h), Long.valueOf(qo6Var.f408421h)) && oy0.f.a(Integer.valueOf(this.f408422i), Integer.valueOf(qo6Var.f408422i));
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
            aVar.e(2, this.f408417d);
            aVar.h(3, this.f408418e);
            aVar.h(4, this.f408419f);
            String str = this.f408420g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.h(6, this.f408421h);
            aVar.e(7, this.f408422i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408417d) + gl5.a.h(3, this.f408418e) + gl5.a.h(4, this.f408419f);
            String str2 = this.f408420g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            return i17 + gl5.a.h(6, this.f408421h) + gl5.a.e(7, this.f408422i);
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
        qo6 qo6Var = (qo6) objArr[1];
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
                    qo6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                qo6Var.f408417d = aVar3.g(iIntValue);
                return 0;
            case 3:
                qo6Var.f408418e = aVar3.i(iIntValue);
                return 0;
            case 4:
                qo6Var.f408419f = aVar3.i(iIntValue);
                return 0;
            case 5:
                qo6Var.f408420g = aVar3.k(iIntValue);
                return 0;
            case 6:
                qo6Var.f408421h = aVar3.i(iIntValue);
                return 0;
            case 7:
                qo6Var.f408422i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
