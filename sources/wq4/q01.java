package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q01 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f407854d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407855e;

    /* renamed from: f, reason: collision with root package name */
    public int f407856f;

    /* renamed from: g, reason: collision with root package name */
    public int f407857g;

    /* renamed from: h, reason: collision with root package name */
    public int f407858h;

    /* renamed from: i, reason: collision with root package name */
    public int f407859i;

    /* renamed from: m, reason: collision with root package name */
    public int f407860m;

    /* renamed from: n, reason: collision with root package name */
    public i86 f407861n;

    /* renamed from: o, reason: collision with root package name */
    public int f407862o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q01)) {
            return false;
        }
        q01 q01Var = (q01) fVar;
        return oy0.f.a(this.BaseResponse, q01Var.BaseResponse) && oy0.f.a(this.f407854d, q01Var.f407854d) && oy0.f.a(this.f407855e, q01Var.f407855e) && oy0.f.a(Integer.valueOf(this.f407856f), Integer.valueOf(q01Var.f407856f)) && oy0.f.a(Integer.valueOf(this.f407857g), Integer.valueOf(q01Var.f407857g)) && oy0.f.a(Integer.valueOf(this.f407858h), Integer.valueOf(q01Var.f407858h)) && oy0.f.a(Integer.valueOf(this.f407859i), Integer.valueOf(q01Var.f407859i)) && oy0.f.a(Integer.valueOf(this.f407860m), Integer.valueOf(q01Var.f407860m)) && oy0.f.a(this.f407861n, q01Var.f407861n) && oy0.f.a(Integer.valueOf(this.f407862o), Integer.valueOf(q01Var.f407862o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407854d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f407855e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f407856f);
            aVar.e(5, this.f407857g);
            aVar.e(6, this.f407858h);
            aVar.e(7, this.f407859i);
            aVar.e(8, this.f407860m);
            i86 i86Var = this.f407861n;
            if (i86Var != null) {
                aVar.i(9, i86Var.computeSize());
                this.f407861n.writeFields(aVar);
            }
            aVar.e(10, this.f407862o);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f407855e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iE = i17 + gl5.a.e(4, this.f407856f) + gl5.a.e(5, this.f407857g) + gl5.a.e(6, this.f407858h) + gl5.a.e(7, this.f407859i) + gl5.a.e(8, this.f407860m);
            i86 i86Var2 = this.f407861n;
            if (i86Var2 != null) {
                iE += gl5.a.i(9, i86Var2.computeSize());
            }
            return iE + gl5.a.e(10, this.f407862o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        q01 q01Var = (q01) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    q01Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ix0 ix0Var = new ix0();
                    if (bArr3 != null && bArr3.length > 0) {
                        ix0Var.parseFrom(bArr3);
                    }
                    q01Var.f407854d.add(ix0Var);
                }
                return 0;
            case 3:
                q01Var.f407855e = aVar3.d(iIntValue);
                return 0;
            case 4:
                q01Var.f407856f = aVar3.g(iIntValue);
                return 0;
            case 5:
                q01Var.f407857g = aVar3.g(iIntValue);
                return 0;
            case 6:
                q01Var.f407858h = aVar3.g(iIntValue);
                return 0;
            case 7:
                q01Var.f407859i = aVar3.g(iIntValue);
                return 0;
            case 8:
                q01Var.f407860m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    i86 i86Var3 = new i86();
                    if (bArr4 != null && bArr4.length > 0) {
                        i86Var3.parseFrom(bArr4);
                    }
                    q01Var.f407861n = i86Var3;
                }
                return 0;
            case 10:
                q01Var.f407862o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
