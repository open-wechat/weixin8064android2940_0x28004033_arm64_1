package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gj extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f399957d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399958e;

    /* renamed from: f, reason: collision with root package name */
    public int f399959f;

    /* renamed from: g, reason: collision with root package name */
    public int f399960g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gj)) {
            return false;
        }
        gj gjVar = (gj) fVar;
        return oy0.f.a(this.BaseRequest, gjVar.BaseRequest) && oy0.f.a(this.f399957d, gjVar.f399957d) && oy0.f.a(this.f399958e, gjVar.f399958e) && oy0.f.a(Integer.valueOf(this.f399959f), Integer.valueOf(gjVar.f399959f)) && oy0.f.a(Integer.valueOf(this.f399960g), Integer.valueOf(gjVar.f399960g));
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
            aVar.g(2, 1, this.f399957d);
            com.tencent.mm.protobuf.g gVar = this.f399958e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f399959f);
            aVar.e(5, this.f399960g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 1, this.f399957d);
            com.tencent.mm.protobuf.g gVar2 = this.f399958e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.e(4, this.f399959f) + gl5.a.e(5, this.f399960g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f399957d.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        gj gjVar = (gj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                gjVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            gjVar.f399957d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            gjVar.f399958e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            gjVar.f399959f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        gjVar.f399960g = aVar3.g(iIntValue);
        return 0;
    }
}
