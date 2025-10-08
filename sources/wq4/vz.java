package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vz extends df5 {

    /* renamed from: e, reason: collision with root package name */
    public int f412972e;

    /* renamed from: f, reason: collision with root package name */
    public String f412973f;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f412971d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f412974g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vz)) {
            return false;
        }
        vz vzVar = (vz) fVar;
        return oy0.f.a(this.BaseRequest, vzVar.BaseRequest) && oy0.f.a(this.f412971d, vzVar.f412971d) && oy0.f.a(Integer.valueOf(this.f412972e), Integer.valueOf(vzVar.f412972e)) && oy0.f.a(this.f412973f, vzVar.f412973f) && oy0.f.a(this.f412974g, vzVar.f412974g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412971d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 2, linkedList);
            aVar.e(3, this.f412972e);
            String str = this.f412973f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.g(5, 8, this.f412974g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 2, linkedList) + gl5.a.e(3, this.f412972e);
            String str2 = this.f412973f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.g(5, 8, this.f412974g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f412974g.clear();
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
        vz vzVar = (vz) objArr[1];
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
                vzVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            vzVar.f412971d.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 3) {
            vzVar.f412972e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            vzVar.f412973f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            uz uzVar = new uz();
            if (bArr3 != null && bArr3.length > 0) {
                uzVar.parseFrom(bArr3);
            }
            vzVar.f412974g.add(uzVar);
        }
        return 0;
    }
}
