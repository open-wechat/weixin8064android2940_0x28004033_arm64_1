package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405515d;

    /* renamed from: e, reason: collision with root package name */
    public String f405516e;

    /* renamed from: f, reason: collision with root package name */
    public kr f405517f;

    /* renamed from: g, reason: collision with root package name */
    public int f405518g;

    /* renamed from: h, reason: collision with root package name */
    public int f405519h;

    /* renamed from: i, reason: collision with root package name */
    public hr f405520i;

    /* renamed from: m, reason: collision with root package name */
    public fr f405521m;

    /* renamed from: n, reason: collision with root package name */
    public String f405522n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n93)) {
            return false;
        }
        n93 n93Var = (n93) fVar;
        return oy0.f.a(this.BaseResponse, n93Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405515d), Integer.valueOf(n93Var.f405515d)) && oy0.f.a(this.f405516e, n93Var.f405516e) && oy0.f.a(this.f405517f, n93Var.f405517f) && oy0.f.a(Integer.valueOf(this.f405518g), Integer.valueOf(n93Var.f405518g)) && oy0.f.a(Integer.valueOf(this.f405519h), Integer.valueOf(n93Var.f405519h)) && oy0.f.a(this.f405520i, n93Var.f405520i) && oy0.f.a(this.f405521m, n93Var.f405521m) && oy0.f.a(this.f405522n, n93Var.f405522n);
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
            aVar.e(2, this.f405515d);
            String str = this.f405516e;
            if (str != null) {
                aVar.j(3, str);
            }
            kr krVar = this.f405517f;
            if (krVar != null) {
                aVar.i(4, krVar.computeSize());
                this.f405517f.writeFields(aVar);
            }
            aVar.e(5, this.f405518g);
            aVar.e(6, this.f405519h);
            hr hrVar = this.f405520i;
            if (hrVar != null) {
                aVar.i(7, hrVar.computeSize());
                this.f405520i.writeFields(aVar);
            }
            fr frVar = this.f405521m;
            if (frVar != null) {
                aVar.i(8, frVar.computeSize());
                this.f405521m.writeFields(aVar);
            }
            String str2 = this.f405522n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405515d);
            String str3 = this.f405516e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            kr krVar2 = this.f405517f;
            if (krVar2 != null) {
                i17 += gl5.a.i(4, krVar2.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f405518g) + gl5.a.e(6, this.f405519h);
            hr hrVar2 = this.f405520i;
            if (hrVar2 != null) {
                iE += gl5.a.i(7, hrVar2.computeSize());
            }
            fr frVar2 = this.f405521m;
            if (frVar2 != null) {
                iE += gl5.a.i(8, frVar2.computeSize());
            }
            String str4 = this.f405522n;
            return str4 != null ? iE + gl5.a.j(9, str4) : iE;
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
        n93 n93Var = (n93) objArr[1];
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
                    n93Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                n93Var.f405515d = aVar3.g(iIntValue);
                return 0;
            case 3:
                n93Var.f405516e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    kr krVar3 = new kr();
                    if (bArr2 != null && bArr2.length > 0) {
                        krVar3.parseFrom(bArr2);
                    }
                    n93Var.f405517f = krVar3;
                }
                return 0;
            case 5:
                n93Var.f405518g = aVar3.g(iIntValue);
                return 0;
            case 6:
                n93Var.f405519h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    hr hrVar3 = new hr();
                    if (bArr3 != null && bArr3.length > 0) {
                        hrVar3.parseFrom(bArr3);
                    }
                    n93Var.f405520i = hrVar3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    fr frVar3 = new fr();
                    if (bArr4 != null && bArr4.length > 0) {
                        frVar3.parseFrom(bArr4);
                    }
                    n93Var.f405521m = frVar3;
                }
                return 0;
            case 9:
                n93Var.f405522n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
