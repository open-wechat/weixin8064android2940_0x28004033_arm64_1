package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399314d;

    /* renamed from: e, reason: collision with root package name */
    public int f399315e;

    /* renamed from: f, reason: collision with root package name */
    public String f399316f;

    /* renamed from: g, reason: collision with root package name */
    public qr f399317g;

    /* renamed from: h, reason: collision with root package name */
    public String f399318h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fr)) {
            return false;
        }
        fr frVar = (fr) fVar;
        return oy0.f.a(this.f399314d, frVar.f399314d) && oy0.f.a(Integer.valueOf(this.f399315e), Integer.valueOf(frVar.f399315e)) && oy0.f.a(this.f399316f, frVar.f399316f) && oy0.f.a(this.f399317g, frVar.f399317g) && oy0.f.a(this.f399318h, frVar.f399318h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399314d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f399315e);
            String str2 = this.f399316f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            qr qrVar = this.f399317g;
            if (qrVar != null) {
                aVar.i(4, qrVar.computeSize());
                this.f399317g.writeFields(aVar);
            }
            String str3 = this.f399318h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f399314d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f399315e);
            String str5 = this.f399316f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            qr qrVar2 = this.f399317g;
            if (qrVar2 != null) {
                iJ += gl5.a.i(4, qrVar2.computeSize());
            }
            String str6 = this.f399318h;
            return str6 != null ? iJ + gl5.a.j(5, str6) : iJ;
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
        fr frVar = (fr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            frVar.f399314d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            frVar.f399315e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            frVar.f399316f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            frVar.f399318h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            qr qrVar3 = new qr();
            if (bArr != null && bArr.length > 0) {
                qrVar3.parseFrom(bArr);
            }
            frVar.f399317g = qrVar3;
        }
        return 0;
    }
}
