package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t43 extends yf5 {

    /* renamed from: d */
    public int f410456d;

    /* renamed from: e */
    public String f410457e;

    /* renamed from: f */
    public int f410458f;

    /* renamed from: g */
    public int f410459g;

    /* renamed from: h */
    public ir f410460h;

    /* renamed from: i */
    public qr f410461i;

    /* renamed from: m */
    public String f410462m;

    /* renamed from: n */
    public int f410463n;

    /* renamed from: o */
    public int f410464o;

    /* renamed from: p */
    public zr f410465p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t43)) {
            return false;
        }
        t43 t43Var = (t43) fVar;
        return oy0.f.a(this.BaseResponse, t43Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410456d), Integer.valueOf(t43Var.f410456d)) && oy0.f.a(this.f410457e, t43Var.f410457e) && oy0.f.a(Integer.valueOf(this.f410458f), Integer.valueOf(t43Var.f410458f)) && oy0.f.a(Integer.valueOf(this.f410459g), Integer.valueOf(t43Var.f410459g)) && oy0.f.a(this.f410460h, t43Var.f410460h) && oy0.f.a(this.f410461i, t43Var.f410461i) && oy0.f.a(this.f410462m, t43Var.f410462m) && oy0.f.a(Integer.valueOf(this.f410463n), Integer.valueOf(t43Var.f410463n)) && oy0.f.a(Integer.valueOf(this.f410464o), Integer.valueOf(t43Var.f410464o)) && oy0.f.a(this.f410465p, t43Var.f410465p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f410456d);
            String str = this.f410457e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f410458f);
            aVar.e(5, this.f410459g);
            ir irVar = this.f410460h;
            if (irVar != null) {
                aVar.i(6, irVar.computeSize());
                this.f410460h.writeFields(aVar);
            }
            qr qrVar = this.f410461i;
            if (qrVar != null) {
                aVar.i(7, qrVar.computeSize());
                this.f410461i.writeFields(aVar);
            }
            String str2 = this.f410462m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            aVar.e(9, this.f410463n);
            aVar.e(10, this.f410464o);
            zr zrVar = this.f410465p;
            if (zrVar != null) {
                aVar.i(11, zrVar.computeSize());
                this.f410465p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410456d);
            String str3 = this.f410457e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f410458f) + gl5.a.e(5, this.f410459g);
            ir irVar2 = this.f410460h;
            if (irVar2 != null) {
                iE += gl5.a.i(6, irVar2.computeSize());
            }
            qr qrVar2 = this.f410461i;
            if (qrVar2 != null) {
                iE += gl5.a.i(7, qrVar2.computeSize());
            }
            String str4 = this.f410462m;
            if (str4 != null) {
                iE += gl5.a.j(8, str4);
            }
            int iE2 = iE + gl5.a.e(9, this.f410463n) + gl5.a.e(10, this.f410464o);
            zr zrVar2 = this.f410465p;
            return zrVar2 != null ? iE2 + gl5.a.i(11, zrVar2.computeSize()) : iE2;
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
        t43 t43Var = (t43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    t43Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                t43Var.f410456d = aVar3.g(iIntValue);
                return 0;
            case 3:
                t43Var.f410457e = aVar3.k(iIntValue);
                return 0;
            case 4:
                t43Var.f410458f = aVar3.g(iIntValue);
                return 0;
            case 5:
                t43Var.f410459g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ir irVar3 = new ir();
                    if (bArr2 != null && bArr2.length > 0) {
                        irVar3.parseFrom(bArr2);
                    }
                    t43Var.f410460h = irVar3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    qr qrVar3 = new qr();
                    if (bArr3 != null && bArr3.length > 0) {
                        qrVar3.parseFrom(bArr3);
                    }
                    t43Var.f410461i = qrVar3;
                }
                return 0;
            case 8:
                t43Var.f410462m = aVar3.k(iIntValue);
                return 0;
            case 9:
                t43Var.f410463n = aVar3.g(iIntValue);
                return 0;
            case 10:
                t43Var.f410464o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    zr zrVar3 = new zr();
                    if (bArr4 != null && bArr4.length > 0) {
                        zrVar3.parseFrom(bArr4);
                    }
                    t43Var.f410465p = zrVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
