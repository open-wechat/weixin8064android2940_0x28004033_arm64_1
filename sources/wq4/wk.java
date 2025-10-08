package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class wk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xk f413497d;

    /* renamed from: e, reason: collision with root package name */
    public int f413498e;

    /* renamed from: f, reason: collision with root package name */
    public String f413499f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wk)) {
            return false;
        }
        wk wkVar = (wk) fVar;
        return oy0.f.a(this.f413497d, wkVar.f413497d) && oy0.f.a(Integer.valueOf(this.f413498e), Integer.valueOf(wkVar.f413498e)) && oy0.f.a(this.f413499f, wkVar.f413499f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xk xkVar = this.f413497d;
            if (xkVar != null) {
                aVar.i(1, xkVar.computeSize());
                this.f413497d.writeFields(aVar);
            }
            aVar.e(2, this.f413498e);
            String str = this.f413499f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            xk xkVar2 = this.f413497d;
            int i17 = (xkVar2 != null ? 0 + gl5.a.i(1, xkVar2.computeSize()) : 0) + gl5.a.e(2, this.f413498e);
            String str2 = this.f413499f;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        wk wkVar = (wk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                wkVar.f413498e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            wkVar.f413499f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            xk xkVar3 = new xk();
            if (bArr != null && bArr.length > 0) {
                xkVar3.parseFrom(bArr);
            }
            wkVar.f413497d = xkVar3;
        }
        return 0;
    }
}
