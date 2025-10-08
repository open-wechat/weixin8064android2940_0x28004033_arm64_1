package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bh3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f395563d;

    /* renamed from: e, reason: collision with root package name */
    public String f395564e;

    /* renamed from: f, reason: collision with root package name */
    public String f395565f;

    /* renamed from: g, reason: collision with root package name */
    public String f395566g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bh3)) {
            return false;
        }
        bh3 bh3Var = (bh3) fVar;
        return oy0.f.a(this.BaseRequest, bh3Var.BaseRequest) && oy0.f.a(Boolean.valueOf(this.f395563d), Boolean.valueOf(bh3Var.f395563d)) && oy0.f.a(this.f395564e, bh3Var.f395564e) && oy0.f.a(this.f395565f, bh3Var.f395565f) && oy0.f.a(this.f395566g, bh3Var.f395566g);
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
            aVar.a(2, this.f395563d);
            String str = this.f395564e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f395565f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f395566g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.a(2, this.f395563d);
            String str4 = this.f395564e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f395565f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f395566g;
            return str6 != null ? i17 + gl5.a.j(5, str6) : i17;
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
        bh3 bh3Var = (bh3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                bh3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            bh3Var.f395563d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bh3Var.f395564e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            bh3Var.f395565f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        bh3Var.f395566g = aVar3.k(iIntValue);
        return 0;
    }
}
