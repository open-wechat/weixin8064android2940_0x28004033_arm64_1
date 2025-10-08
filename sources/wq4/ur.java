package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ur extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411889d;

    /* renamed from: e, reason: collision with root package name */
    public String f411890e;

    /* renamed from: f, reason: collision with root package name */
    public String f411891f;

    /* renamed from: g, reason: collision with root package name */
    public int f411892g;

    /* renamed from: h, reason: collision with root package name */
    public String f411893h;

    /* renamed from: i, reason: collision with root package name */
    public qr f411894i;

    /* renamed from: m, reason: collision with root package name */
    public String f411895m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ur)) {
            return false;
        }
        ur urVar = (ur) fVar;
        return oy0.f.a(this.f411889d, urVar.f411889d) && oy0.f.a(this.f411890e, urVar.f411890e) && oy0.f.a(this.f411891f, urVar.f411891f) && oy0.f.a(Integer.valueOf(this.f411892g), Integer.valueOf(urVar.f411892g)) && oy0.f.a(this.f411893h, urVar.f411893h) && oy0.f.a(this.f411894i, urVar.f411894i) && oy0.f.a(this.f411895m, urVar.f411895m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411889d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411890e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f411891f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f411892g);
            String str4 = this.f411893h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            qr qrVar = this.f411894i;
            if (qrVar != null) {
                aVar.i(6, qrVar.computeSize());
                this.f411894i.writeFields(aVar);
            }
            String str5 = this.f411895m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f411889d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f411890e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f411891f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f411892g);
            String str9 = this.f411893h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            qr qrVar2 = this.f411894i;
            if (qrVar2 != null) {
                iE += gl5.a.i(6, qrVar2.computeSize());
            }
            String str10 = this.f411895m;
            return str10 != null ? iE + gl5.a.j(7, str10) : iE;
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
        ur urVar = (ur) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                urVar.f411889d = aVar3.k(iIntValue);
                return 0;
            case 2:
                urVar.f411890e = aVar3.k(iIntValue);
                return 0;
            case 3:
                urVar.f411891f = aVar3.k(iIntValue);
                return 0;
            case 4:
                urVar.f411892g = aVar3.g(iIntValue);
                return 0;
            case 5:
                urVar.f411893h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qr qrVar3 = new qr();
                    if (bArr != null && bArr.length > 0) {
                        qrVar3.parseFrom(bArr);
                    }
                    urVar.f411894i = qrVar3;
                }
                return 0;
            case 7:
                urVar.f411895m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
