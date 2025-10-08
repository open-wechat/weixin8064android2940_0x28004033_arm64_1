package xg3;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class o1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f423496d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f423497e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f423498f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public long f423499g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f423500h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) fVar;
        return oy0.f.a(this.BaseResponse, o1Var.BaseResponse) && oy0.f.a(this.f423496d, o1Var.f423496d) && oy0.f.a(this.f423497e, o1Var.f423497e) && oy0.f.a(this.f423498f, o1Var.f423498f) && oy0.f.a(Long.valueOf(this.f423499g), Long.valueOf(o1Var.f423499g)) && oy0.f.a(Boolean.valueOf(this.f423500h), Boolean.valueOf(o1Var.f423500h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f423498f;
        LinkedList linkedList2 = this.f423497e;
        LinkedList linkedList3 = this.f423496d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList3);
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            aVar.h(5, this.f423499g);
            aVar.a(6, this.f423500h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList3) + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList) + gl5.a.h(5, this.f423499g) + gl5.a.a(6, this.f423500h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        o1 o1Var = (o1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    o1Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    x0 x0Var = new x0();
                    if (bArr3 != null && bArr3.length > 0) {
                        x0Var.parseFrom(bArr3);
                    }
                    o1Var.f423496d.add(x0Var);
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    x0 x0Var2 = new x0();
                    if (bArr4 != null && bArr4.length > 0) {
                        x0Var2.parseFrom(bArr4);
                    }
                    o1Var.f423497e.add(x0Var2);
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    x0 x0Var3 = new x0();
                    if (bArr5 != null && bArr5.length > 0) {
                        x0Var3.parseFrom(bArr5);
                    }
                    o1Var.f423498f.add(x0Var3);
                }
                return 0;
            case 5:
                o1Var.f423499g = aVar3.i(iIntValue);
                return 0;
            case 6:
                o1Var.f423500h = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
