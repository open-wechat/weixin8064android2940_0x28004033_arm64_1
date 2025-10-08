package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ex5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public SnsObject f398592d;

    /* renamed from: e, reason: collision with root package name */
    public String f398593e;

    /* renamed from: f, reason: collision with root package name */
    public zx5 f398594f;

    /* renamed from: g, reason: collision with root package name */
    public int f398595g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f398596h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ex5)) {
            return false;
        }
        ex5 ex5Var = (ex5) fVar;
        return oy0.f.a(this.BaseResponse, ex5Var.BaseResponse) && oy0.f.a(this.f398592d, ex5Var.f398592d) && oy0.f.a(this.f398593e, ex5Var.f398593e) && oy0.f.a(this.f398594f, ex5Var.f398594f) && oy0.f.a(Integer.valueOf(this.f398595g), Integer.valueOf(ex5Var.f398595g)) && oy0.f.a(this.f398596h, ex5Var.f398596h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398596h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            SnsObject snsObject = this.f398592d;
            if (snsObject != null) {
                aVar.i(2, snsObject.computeSize());
                this.f398592d.writeFields(aVar);
            }
            String str = this.f398593e;
            if (str != null) {
                aVar.j(3, str);
            }
            zx5 zx5Var = this.f398594f;
            if (zx5Var != null) {
                aVar.i(4, zx5Var.computeSize());
                this.f398594f.writeFields(aVar);
            }
            aVar.e(5, this.f398595g);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            SnsObject snsObject2 = this.f398592d;
            if (snsObject2 != null) {
                i17 += gl5.a.i(2, snsObject2.computeSize());
            }
            String str2 = this.f398593e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            zx5 zx5Var2 = this.f398594f;
            if (zx5Var2 != null) {
                i17 += gl5.a.i(4, zx5Var2.computeSize());
            }
            return i17 + gl5.a.e(5, this.f398595g) + gl5.a.g(6, 8, linkedList);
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
        ex5 ex5Var = (ex5) objArr[1];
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
                    ex5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    SnsObject snsObject3 = new SnsObject();
                    if (bArr3 != null && bArr3.length > 0) {
                        snsObject3.parseFrom(bArr3);
                    }
                    ex5Var.f398592d = snsObject3;
                }
                return 0;
            case 3:
                ex5Var.f398593e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    zx5 zx5Var3 = new zx5();
                    if (bArr4 != null && bArr4.length > 0) {
                        zx5Var3.parseFrom(bArr4);
                    }
                    ex5Var.f398594f = zx5Var3;
                }
                return 0;
            case 5:
                ex5Var.f398595g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var.b(bArr5);
                    }
                    ex5Var.f398596h.add(oh5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
