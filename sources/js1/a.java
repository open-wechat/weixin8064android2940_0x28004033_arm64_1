package js1;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes2.dex */
public class a extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f283838d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f283839e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f283840f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f283841g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.BaseRequest, aVar.BaseRequest) && oy0.f.a(this.f283838d, aVar.f283838d) && oy0.f.a(Boolean.valueOf(this.f283839e), Boolean.valueOf(aVar.f283839e)) && oy0.f.a(Boolean.valueOf(this.f283840f), Boolean.valueOf(aVar.f283840f)) && oy0.f.a(Boolean.valueOf(this.f283841g), Boolean.valueOf(aVar.f283841g));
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
            aVar.g(2, 1, this.f283838d);
            aVar.a(3, this.f283839e);
            aVar.a(4, this.f283840f);
            aVar.a(5, this.f283841g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 1, this.f283838d) + gl5.a.a(3, this.f283839e) + gl5.a.a(4, this.f283840f) + gl5.a.a(5, this.f283841g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f283838d.clear();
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                aVar4.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            aVar4.f283838d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            aVar4.f283839e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            aVar4.f283840f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        aVar4.f283841g = aVar3.c(iIntValue);
        return 0;
    }
}
