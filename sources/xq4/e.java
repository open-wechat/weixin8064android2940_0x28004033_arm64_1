package xq4;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class e extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f427088d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f427089e;

    /* renamed from: f, reason: collision with root package name */
    public g f427090f;

    /* renamed from: g, reason: collision with root package name */
    public int f427091g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.BaseRequest, eVar.BaseRequest) && oy0.f.a(this.f427088d, eVar.f427088d) && oy0.f.a(Integer.valueOf(this.f427089e), Integer.valueOf(eVar.f427089e)) && oy0.f.a(this.f427090f, eVar.f427090f) && oy0.f.a(Integer.valueOf(this.f427091g), Integer.valueOf(eVar.f427091g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f427088d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            aVar.e(3, this.f427089e);
            g gVar = this.f427090f;
            if (gVar != null) {
                aVar.i(4, gVar.computeSize());
                this.f427090f.writeFields(aVar);
            }
            aVar.e(5, this.f427091g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 1, linkedList) + gl5.a.e(3, this.f427089e);
            g gVar2 = this.f427090f;
            if (gVar2 != null) {
                i17 += gl5.a.i(4, gVar2.computeSize());
            }
            return i17 + gl5.a.e(5, this.f427091g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        e eVar = (e) objArr[1];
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
                eVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            eVar.f427088d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            eVar.f427089e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            eVar.f427091g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            g gVar3 = new g();
            if (bArr3 != null && bArr3.length > 0) {
                gVar3.parseFrom(bArr3);
            }
            eVar.f427090f = gVar3;
        }
        return 0;
    }
}
