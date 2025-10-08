package ew2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes2.dex */
public class r extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f224399d;

    /* renamed from: e, reason: collision with root package name */
    public long f224400e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f224401f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r)) {
            return false;
        }
        r rVar = (r) fVar;
        return oy0.f.a(this.BaseRequest, rVar.BaseRequest) && oy0.f.a(this.f224399d, rVar.f224399d) && oy0.f.a(Long.valueOf(this.f224400e), Long.valueOf(rVar.f224400e)) && oy0.f.a(Boolean.valueOf(this.f224401f), Boolean.valueOf(rVar.f224401f));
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
            String str = this.f224399d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f224400e);
            aVar.a(4, this.f224401f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f224399d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.h(3, this.f224400e) + gl5.a.a(4, this.f224401f);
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
        r rVar = (r) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                rVar.f224399d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                rVar.f224400e = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            rVar.f224401f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            rVar.BaseRequest = jdVar3;
        }
        return 0;
    }
}
