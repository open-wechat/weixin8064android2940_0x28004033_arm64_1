package wq4;

/* loaded from: classes4.dex */
public class qr extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f408458d;

    /* renamed from: e */
    public String f408459e;

    /* renamed from: f */
    public int f408460f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qr)) {
            return false;
        }
        qr qrVar = (qr) fVar;
        return oy0.f.a(this.f408458d, qrVar.f408458d) && oy0.f.a(this.f408459e, qrVar.f408459e) && oy0.f.a(Integer.valueOf(this.f408460f), Integer.valueOf(qrVar.f408460f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408458d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408459e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f408460f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f408458d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f408459e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f408460f);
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
        qr qrVar = (qr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qrVar.f408458d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            qrVar.f408459e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        qrVar.f408460f = aVar3.g(iIntValue);
        return 0;
    }
}
