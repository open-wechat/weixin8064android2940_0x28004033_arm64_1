package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o43 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f406262d;

    /* renamed from: e, reason: collision with root package name */
    public long f406263e;

    /* renamed from: f, reason: collision with root package name */
    public int f406264f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o43)) {
            return false;
        }
        o43 o43Var = (o43) fVar;
        return oy0.f.a(this.BaseRequest, o43Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f406262d), Long.valueOf(o43Var.f406262d)) && oy0.f.a(Long.valueOf(this.f406263e), Long.valueOf(o43Var.f406263e)) && oy0.f.a(Integer.valueOf(this.f406264f), Integer.valueOf(o43Var.f406264f));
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
            aVar.h(2, this.f406262d);
            aVar.h(3, this.f406263e);
            aVar.e(4, this.f406264f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f406262d) + gl5.a.h(3, this.f406263e) + gl5.a.e(4, this.f406264f);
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
        o43 o43Var = (o43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                o43Var.f406262d = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                o43Var.f406263e = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            o43Var.f406264f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            o43Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
