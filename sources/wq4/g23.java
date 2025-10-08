package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g23 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399573d;

    /* renamed from: e, reason: collision with root package name */
    public int f399574e;

    /* renamed from: f, reason: collision with root package name */
    public int f399575f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g23)) {
            return false;
        }
        g23 g23Var = (g23) fVar;
        return oy0.f.a(this.BaseRequest, g23Var.BaseRequest) && oy0.f.a(this.f399573d, g23Var.f399573d) && oy0.f.a(Integer.valueOf(this.f399574e), Integer.valueOf(g23Var.f399574e)) && oy0.f.a(Integer.valueOf(this.f399575f), Integer.valueOf(g23Var.f399575f));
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
            String str = this.f399573d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f399574e);
            aVar.e(4, this.f399575f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f399573d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f399574e) + gl5.a.e(4, this.f399575f);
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
        g23 g23Var = (g23) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                g23Var.f399573d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                g23Var.f399574e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            g23Var.f399575f = aVar3.g(iIntValue);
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
            g23Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
