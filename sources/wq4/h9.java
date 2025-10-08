package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h9 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400619d;

    /* renamed from: e, reason: collision with root package name */
    public String f400620e;

    /* renamed from: f, reason: collision with root package name */
    public int f400621f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h9)) {
            return false;
        }
        h9 h9Var = (h9) fVar;
        return oy0.f.a(this.BaseRequest, h9Var.BaseRequest) && oy0.f.a(this.f400619d, h9Var.f400619d) && oy0.f.a(this.f400620e, h9Var.f400620e) && oy0.f.a(Integer.valueOf(this.f400621f), Integer.valueOf(h9Var.f400621f));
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
            String str = this.f400619d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400620e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f400621f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f400619d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f400620e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.e(4, this.f400621f);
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
        h9 h9Var = (h9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                h9Var.f400619d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                h9Var.f400620e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            h9Var.f400621f = aVar3.g(iIntValue);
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
            h9Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
