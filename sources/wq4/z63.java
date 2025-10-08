package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class z63 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f415758d;

    /* renamed from: e, reason: collision with root package name */
    public long f415759e;

    /* renamed from: f, reason: collision with root package name */
    public b4 f415760f;

    /* renamed from: g, reason: collision with root package name */
    public String f415761g;

    /* renamed from: h, reason: collision with root package name */
    public int f415762h;

    /* renamed from: i, reason: collision with root package name */
    public xn f415763i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f415764m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z63)) {
            return false;
        }
        z63 z63Var = (z63) fVar;
        return oy0.f.a(this.BaseResponse, z63Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415758d), Integer.valueOf(z63Var.f415758d)) && oy0.f.a(Long.valueOf(this.f415759e), Long.valueOf(z63Var.f415759e)) && oy0.f.a(this.f415760f, z63Var.f415760f) && oy0.f.a(this.f415761g, z63Var.f415761g) && oy0.f.a(Integer.valueOf(this.f415762h), Integer.valueOf(z63Var.f415762h)) && oy0.f.a(this.f415763i, z63Var.f415763i) && oy0.f.a(this.f415764m, z63Var.f415764m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415764m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f415758d);
            aVar.h(3, this.f415759e);
            b4 b4Var = this.f415760f;
            if (b4Var != null) {
                aVar.i(4, b4Var.computeSize());
                this.f415760f.writeFields(aVar);
            }
            String str = this.f415761g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f415762h);
            xn xnVar = this.f415763i;
            if (xnVar != null) {
                aVar.i(7, xnVar.computeSize());
                this.f415763i.writeFields(aVar);
            }
            aVar.g(8, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f415758d) + gl5.a.h(3, this.f415759e);
            b4 b4Var2 = this.f415760f;
            if (b4Var2 != null) {
                i17 += gl5.a.i(4, b4Var2.computeSize());
            }
            String str2 = this.f415761g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            int iE = i17 + gl5.a.e(6, this.f415762h);
            xn xnVar2 = this.f415763i;
            if (xnVar2 != null) {
                iE += gl5.a.i(7, xnVar2.computeSize());
            }
            return iE + gl5.a.g(8, 8, linkedList);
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
        z63 z63Var = (z63) objArr[1];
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
                    z63Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                z63Var.f415758d = aVar3.g(iIntValue);
                return 0;
            case 3:
                z63Var.f415759e = aVar3.i(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    b4 b4Var3 = new b4();
                    if (bArr3 != null && bArr3.length > 0) {
                        b4Var3.parseFrom(bArr3);
                    }
                    z63Var.f415760f = b4Var3;
                }
                return 0;
            case 5:
                z63Var.f415761g = aVar3.k(iIntValue);
                return 0;
            case 6:
                z63Var.f415762h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    xn xnVar3 = new xn();
                    if (bArr4 != null && bArr4.length > 0) {
                        xnVar3.parseFrom(bArr4);
                    }
                    z63Var.f415763i = xnVar3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    b4 b4Var4 = new b4();
                    if (bArr5 != null && bArr5.length > 0) {
                        b4Var4.parseFrom(bArr5);
                    }
                    z63Var.f415764m.add(b4Var4);
                }
                return 0;
            default:
                return -1;
        }
    }
}
