package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ar extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f395021d;

    /* renamed from: e */
    public String f395022e;

    /* renamed from: f */
    public String f395023f;

    /* renamed from: g */
    public int f395024g;

    /* renamed from: h */
    public qr f395025h;

    /* renamed from: i */
    public int f395026i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ar)) {
            return false;
        }
        ar arVar = (ar) fVar;
        return oy0.f.a(this.f395021d, arVar.f395021d) && oy0.f.a(this.f395022e, arVar.f395022e) && oy0.f.a(this.f395023f, arVar.f395023f) && oy0.f.a(Integer.valueOf(this.f395024g), Integer.valueOf(arVar.f395024g)) && oy0.f.a(this.f395025h, arVar.f395025h) && oy0.f.a(Integer.valueOf(this.f395026i), Integer.valueOf(arVar.f395026i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395021d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395022e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f395023f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f395024g);
            qr qrVar = this.f395025h;
            if (qrVar != null) {
                aVar.i(5, qrVar.computeSize());
                this.f395025h.writeFields(aVar);
            }
            aVar.e(6, this.f395026i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f395021d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f395022e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f395023f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            int iE = iJ + gl5.a.e(4, this.f395024g);
            qr qrVar2 = this.f395025h;
            if (qrVar2 != null) {
                iE += gl5.a.i(5, qrVar2.computeSize());
            }
            return iE + gl5.a.e(6, this.f395026i);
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
        ar arVar = (ar) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                arVar.f395021d = aVar3.k(iIntValue);
                return 0;
            case 2:
                arVar.f395022e = aVar3.k(iIntValue);
                return 0;
            case 3:
                arVar.f395023f = aVar3.k(iIntValue);
                return 0;
            case 4:
                arVar.f395024g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qr qrVar3 = new qr();
                    if (bArr != null && bArr.length > 0) {
                        qrVar3.parseFrom(bArr);
                    }
                    arVar.f395025h = qrVar3;
                }
                return 0;
            case 6:
                arVar.f395026i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
