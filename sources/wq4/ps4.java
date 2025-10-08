package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ps4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407604d;

    /* renamed from: e, reason: collision with root package name */
    public String f407605e;

    /* renamed from: f, reason: collision with root package name */
    public String f407606f;

    /* renamed from: g, reason: collision with root package name */
    public int f407607g;

    /* renamed from: h, reason: collision with root package name */
    public String f407608h;

    /* renamed from: i, reason: collision with root package name */
    public qr f407609i;

    /* renamed from: m, reason: collision with root package name */
    public String f407610m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ps4)) {
            return false;
        }
        ps4 ps4Var = (ps4) fVar;
        return oy0.f.a(this.f407604d, ps4Var.f407604d) && oy0.f.a(this.f407605e, ps4Var.f407605e) && oy0.f.a(this.f407606f, ps4Var.f407606f) && oy0.f.a(Integer.valueOf(this.f407607g), Integer.valueOf(ps4Var.f407607g)) && oy0.f.a(this.f407608h, ps4Var.f407608h) && oy0.f.a(this.f407609i, ps4Var.f407609i) && oy0.f.a(this.f407610m, ps4Var.f407610m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407604d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407605e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407606f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f407607g);
            String str4 = this.f407608h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            qr qrVar = this.f407609i;
            if (qrVar != null) {
                aVar.i(6, qrVar.computeSize());
                this.f407609i.writeFields(aVar);
            }
            String str5 = this.f407610m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f407604d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f407605e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f407606f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f407607g);
            String str9 = this.f407608h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            qr qrVar2 = this.f407609i;
            if (qrVar2 != null) {
                iE += gl5.a.i(6, qrVar2.computeSize());
            }
            String str10 = this.f407610m;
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
        ps4 ps4Var = (ps4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ps4Var.f407604d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ps4Var.f407605e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ps4Var.f407606f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ps4Var.f407607g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ps4Var.f407608h = aVar3.k(iIntValue);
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
                    ps4Var.f407609i = qrVar3;
                }
                return 0;
            case 7:
                ps4Var.f407610m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
