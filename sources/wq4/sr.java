package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410114d;

    /* renamed from: e, reason: collision with root package name */
    public String f410115e;

    /* renamed from: f, reason: collision with root package name */
    public String f410116f;

    /* renamed from: g, reason: collision with root package name */
    public String f410117g;

    /* renamed from: h, reason: collision with root package name */
    public int f410118h;

    /* renamed from: i, reason: collision with root package name */
    public String f410119i;

    /* renamed from: m, reason: collision with root package name */
    public qr f410120m;

    /* renamed from: n, reason: collision with root package name */
    public String f410121n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sr)) {
            return false;
        }
        sr srVar = (sr) fVar;
        return oy0.f.a(Integer.valueOf(this.f410114d), Integer.valueOf(srVar.f410114d)) && oy0.f.a(this.f410115e, srVar.f410115e) && oy0.f.a(this.f410116f, srVar.f410116f) && oy0.f.a(this.f410117g, srVar.f410117g) && oy0.f.a(Integer.valueOf(this.f410118h), Integer.valueOf(srVar.f410118h)) && oy0.f.a(this.f410119i, srVar.f410119i) && oy0.f.a(this.f410120m, srVar.f410120m) && oy0.f.a(this.f410121n, srVar.f410121n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410114d);
            String str = this.f410115e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410116f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410117g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f410118h);
            String str4 = this.f410119i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            qr qrVar = this.f410120m;
            if (qrVar != null) {
                aVar.i(7, qrVar.computeSize());
                this.f410120m.writeFields(aVar);
            }
            String str5 = this.f410121n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410114d) + 0;
            String str6 = this.f410115e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f410116f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f410117g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            int iE2 = iE + gl5.a.e(5, this.f410118h);
            String str9 = this.f410119i;
            if (str9 != null) {
                iE2 += gl5.a.j(6, str9);
            }
            qr qrVar2 = this.f410120m;
            if (qrVar2 != null) {
                iE2 += gl5.a.i(7, qrVar2.computeSize());
            }
            String str10 = this.f410121n;
            return str10 != null ? iE2 + gl5.a.j(8, str10) : iE2;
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
        sr srVar = (sr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                srVar.f410114d = aVar3.g(iIntValue);
                return 0;
            case 2:
                srVar.f410115e = aVar3.k(iIntValue);
                return 0;
            case 3:
                srVar.f410116f = aVar3.k(iIntValue);
                return 0;
            case 4:
                srVar.f410117g = aVar3.k(iIntValue);
                return 0;
            case 5:
                srVar.f410118h = aVar3.g(iIntValue);
                return 0;
            case 6:
                srVar.f410119i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    qr qrVar3 = new qr();
                    if (bArr != null && bArr.length > 0) {
                        qrVar3.parseFrom(bArr);
                    }
                    srVar.f410120m = qrVar3;
                }
                return 0;
            case 8:
                srVar.f410121n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
