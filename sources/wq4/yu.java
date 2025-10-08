package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class yu extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f415532d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f415533e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f415534f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f415535g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yu)) {
            return false;
        }
        yu yuVar = (yu) fVar;
        return oy0.f.a(this.BaseRequest, yuVar.BaseRequest) && oy0.f.a(this.f415532d, yuVar.f415532d) && oy0.f.a(this.f415533e, yuVar.f415533e) && oy0.f.a(Boolean.valueOf(this.f415534f), Boolean.valueOf(yuVar.f415534f)) && oy0.f.a(Boolean.valueOf(this.f415535g), Boolean.valueOf(yuVar.f415535g));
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
            aVar.g(2, 2, this.f415532d);
            String str = this.f415533e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f415534f);
            aVar.a(5, this.f415535g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 2, this.f415532d);
            String str2 = this.f415533e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.a(4, this.f415534f) + gl5.a.a(5, this.f415535g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f415532d.clear();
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
        yu yuVar = (yu) objArr[1];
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
                yuVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            yuVar.f415532d.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 3) {
            yuVar.f415533e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            yuVar.f415534f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        yuVar.f415535g = aVar3.c(iIntValue);
        return 0;
    }
}
