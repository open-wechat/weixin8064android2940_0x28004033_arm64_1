package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x74 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414068d;

    /* renamed from: e, reason: collision with root package name */
    public int f414069e;

    /* renamed from: f, reason: collision with root package name */
    public int f414070f;

    /* renamed from: g, reason: collision with root package name */
    public int f414071g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x74)) {
            return false;
        }
        x74 x74Var = (x74) fVar;
        return oy0.f.a(this.BaseRequest, x74Var.BaseRequest) && oy0.f.a(this.f414068d, x74Var.f414068d) && oy0.f.a(Integer.valueOf(this.f414069e), Integer.valueOf(x74Var.f414069e)) && oy0.f.a(Integer.valueOf(this.f414070f), Integer.valueOf(x74Var.f414070f)) && oy0.f.a(Integer.valueOf(this.f414071g), Integer.valueOf(x74Var.f414071g));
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
            String str = this.f414068d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414069e);
            aVar.e(4, this.f414070f);
            aVar.e(5, this.f414071g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f414068d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f414069e) + gl5.a.e(4, this.f414070f) + gl5.a.e(5, this.f414071g);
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
        x74 x74Var = (x74) objArr[1];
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
                x74Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            x74Var.f414068d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            x74Var.f414069e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            x74Var.f414070f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        x74Var.f414071g = aVar3.g(iIntValue);
        return 0;
    }
}
