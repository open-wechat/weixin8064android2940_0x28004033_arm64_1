package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wr extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413653d;

    /* renamed from: e, reason: collision with root package name */
    public float f413654e;

    /* renamed from: f, reason: collision with root package name */
    public float f413655f;

    /* renamed from: g, reason: collision with root package name */
    public String f413656g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wr)) {
            return false;
        }
        wr wrVar = (wr) fVar;
        return oy0.f.a(this.BaseRequest, wrVar.BaseRequest) && oy0.f.a(this.f413653d, wrVar.f413653d) && oy0.f.a(Float.valueOf(this.f413654e), Float.valueOf(wrVar.f413654e)) && oy0.f.a(Float.valueOf(this.f413655f), Float.valueOf(wrVar.f413655f)) && oy0.f.a(this.f413656g, wrVar.f413656g);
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
            String str = this.f413653d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.d(3, this.f413654e);
            aVar.d(4, this.f413655f);
            String str2 = this.f413656g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f413653d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iD = i17 + gl5.a.d(3, this.f413654e) + gl5.a.d(4, this.f413655f);
            String str4 = this.f413656g;
            return str4 != null ? iD + gl5.a.j(5, str4) : iD;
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
        wr wrVar = (wr) objArr[1];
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
                wrVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            wrVar.f413653d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wrVar.f413654e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            wrVar.f413655f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        wrVar.f413656g = aVar3.k(iIntValue);
        return 0;
    }
}
