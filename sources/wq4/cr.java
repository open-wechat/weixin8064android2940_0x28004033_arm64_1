package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class cr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396681d;

    /* renamed from: e, reason: collision with root package name */
    public String f396682e;

    /* renamed from: f, reason: collision with root package name */
    public String f396683f;

    /* renamed from: g, reason: collision with root package name */
    public int f396684g;

    /* renamed from: h, reason: collision with root package name */
    public qr f396685h;

    /* renamed from: i, reason: collision with root package name */
    public int f396686i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cr)) {
            return false;
        }
        cr crVar = (cr) fVar;
        return oy0.f.a(this.f396681d, crVar.f396681d) && oy0.f.a(this.f396682e, crVar.f396682e) && oy0.f.a(this.f396683f, crVar.f396683f) && oy0.f.a(Integer.valueOf(this.f396684g), Integer.valueOf(crVar.f396684g)) && oy0.f.a(this.f396685h, crVar.f396685h) && oy0.f.a(Integer.valueOf(this.f396686i), Integer.valueOf(crVar.f396686i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396681d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396682e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396683f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f396684g);
            qr qrVar = this.f396685h;
            if (qrVar != null) {
                aVar.i(5, qrVar.computeSize());
                this.f396685h.writeFields(aVar);
            }
            aVar.e(6, this.f396686i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f396681d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f396682e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f396683f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            int iE = iJ + gl5.a.e(4, this.f396684g);
            qr qrVar2 = this.f396685h;
            if (qrVar2 != null) {
                iE += gl5.a.i(5, qrVar2.computeSize());
            }
            return iE + gl5.a.e(6, this.f396686i);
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
        cr crVar = (cr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                crVar.f396681d = aVar3.k(iIntValue);
                return 0;
            case 2:
                crVar.f396682e = aVar3.k(iIntValue);
                return 0;
            case 3:
                crVar.f396683f = aVar3.k(iIntValue);
                return 0;
            case 4:
                crVar.f396684g = aVar3.g(iIntValue);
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
                    crVar.f396685h = qrVar3;
                }
                return 0;
            case 6:
                crVar.f396686i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
