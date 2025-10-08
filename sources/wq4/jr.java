package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402637d;

    /* renamed from: e, reason: collision with root package name */
    public String f402638e;

    /* renamed from: f, reason: collision with root package name */
    public String f402639f;

    /* renamed from: g, reason: collision with root package name */
    public int f402640g;

    /* renamed from: h, reason: collision with root package name */
    public String f402641h;

    /* renamed from: i, reason: collision with root package name */
    public qr f402642i;

    /* renamed from: m, reason: collision with root package name */
    public String f402643m;

    /* renamed from: n, reason: collision with root package name */
    public int f402644n;

    /* renamed from: o, reason: collision with root package name */
    public int f402645o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jr)) {
            return false;
        }
        jr jrVar = (jr) fVar;
        return oy0.f.a(this.f402637d, jrVar.f402637d) && oy0.f.a(this.f402638e, jrVar.f402638e) && oy0.f.a(this.f402639f, jrVar.f402639f) && oy0.f.a(Integer.valueOf(this.f402640g), Integer.valueOf(jrVar.f402640g)) && oy0.f.a(this.f402641h, jrVar.f402641h) && oy0.f.a(this.f402642i, jrVar.f402642i) && oy0.f.a(this.f402643m, jrVar.f402643m) && oy0.f.a(Integer.valueOf(this.f402644n), Integer.valueOf(jrVar.f402644n)) && oy0.f.a(Integer.valueOf(this.f402645o), Integer.valueOf(jrVar.f402645o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402637d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402638e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402639f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f402640g);
            String str4 = this.f402641h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            qr qrVar = this.f402642i;
            if (qrVar != null) {
                aVar.i(6, qrVar.computeSize());
                this.f402642i.writeFields(aVar);
            }
            String str5 = this.f402643m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f402644n);
            aVar.e(9, this.f402645o);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f402637d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f402638e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f402639f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f402640g);
            String str9 = this.f402641h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            qr qrVar2 = this.f402642i;
            if (qrVar2 != null) {
                iE += gl5.a.i(6, qrVar2.computeSize());
            }
            String str10 = this.f402643m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            return iE + gl5.a.e(8, this.f402644n) + gl5.a.e(9, this.f402645o);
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
        jr jrVar = (jr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jrVar.f402637d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jrVar.f402638e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jrVar.f402639f = aVar3.k(iIntValue);
                return 0;
            case 4:
                jrVar.f402640g = aVar3.g(iIntValue);
                return 0;
            case 5:
                jrVar.f402641h = aVar3.k(iIntValue);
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
                    jrVar.f402642i = qrVar3;
                }
                return 0;
            case 7:
                jrVar.f402643m = aVar3.k(iIntValue);
                return 0;
            case 8:
                jrVar.f402644n = aVar3.g(iIntValue);
                return 0;
            case 9:
                jrVar.f402645o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
