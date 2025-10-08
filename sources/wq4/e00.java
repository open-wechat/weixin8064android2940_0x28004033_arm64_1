package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e00 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397803d;

    /* renamed from: e, reason: collision with root package name */
    public go6 f397804e;

    /* renamed from: f, reason: collision with root package name */
    public yh6 f397805f;

    /* renamed from: g, reason: collision with root package name */
    public n55 f397806g;

    /* renamed from: h, reason: collision with root package name */
    public int f397807h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e00)) {
            return false;
        }
        e00 e00Var = (e00) fVar;
        return oy0.f.a(this.BaseResponse, e00Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f397803d), Integer.valueOf(e00Var.f397803d)) && oy0.f.a(this.f397804e, e00Var.f397804e) && oy0.f.a(this.f397805f, e00Var.f397805f) && oy0.f.a(this.f397806g, e00Var.f397806g) && oy0.f.a(Integer.valueOf(this.f397807h), Integer.valueOf(e00Var.f397807h));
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
            aVar.e(2, this.f397803d);
            go6 go6Var = this.f397804e;
            if (go6Var != null) {
                aVar.i(3, go6Var.computeSize());
                this.f397804e.writeFields(aVar);
            }
            yh6 yh6Var = this.f397805f;
            if (yh6Var != null) {
                aVar.i(4, yh6Var.computeSize());
                this.f397805f.writeFields(aVar);
            }
            n55 n55Var = this.f397806g;
            if (n55Var != null) {
                aVar.i(5, n55Var.computeSize());
                this.f397806g.writeFields(aVar);
            }
            aVar.e(6, this.f397807h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397803d);
            go6 go6Var2 = this.f397804e;
            if (go6Var2 != null) {
                i17 += gl5.a.i(3, go6Var2.computeSize());
            }
            yh6 yh6Var2 = this.f397805f;
            if (yh6Var2 != null) {
                i17 += gl5.a.i(4, yh6Var2.computeSize());
            }
            n55 n55Var2 = this.f397806g;
            if (n55Var2 != null) {
                i17 += gl5.a.i(5, n55Var2.computeSize());
            }
            return i17 + gl5.a.e(6, this.f397807h);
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
        e00 e00Var = (e00) objArr[1];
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
                    e00Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                e00Var.f397803d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    go6 go6Var3 = new go6();
                    if (bArr2 != null && bArr2.length > 0) {
                        go6Var3.parseFrom(bArr2);
                    }
                    e00Var.f397804e = go6Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    yh6 yh6Var3 = new yh6();
                    if (bArr3 != null && bArr3.length > 0) {
                        yh6Var3.parseFrom(bArr3);
                    }
                    e00Var.f397805f = yh6Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    n55 n55Var3 = new n55();
                    if (bArr4 != null && bArr4.length > 0) {
                        n55Var3.parseFrom(bArr4);
                    }
                    e00Var.f397806g = n55Var3;
                }
                return 0;
            case 6:
                e00Var.f397807h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
