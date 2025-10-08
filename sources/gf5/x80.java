package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes4.dex */
public class x80 extends yf5 {

    /* renamed from: i, reason: collision with root package name */
    public static final x80 f246052i = new x80();

    /* renamed from: d, reason: collision with root package name */
    public e90 f246053d;

    /* renamed from: e, reason: collision with root package name */
    public m80 f246054e;

    /* renamed from: f, reason: collision with root package name */
    public u90 f246055f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f246056g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246057h = new boolean[6];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x80)) {
            return false;
        }
        x80 x80Var = (x80) fVar;
        return oy0.f.a(this.BaseResponse, x80Var.BaseResponse) && oy0.f.a(this.f246053d, x80Var.f246053d) && oy0.f.a(this.f246054e, x80Var.f246054e) && oy0.f.a(this.f246055f, x80Var.f246055f) && oy0.f.a(this.f246056g, x80Var.f246056g);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f246057h[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246056g;
        boolean[] zArr = this.f246057h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            e90 e90Var = this.f246053d;
            if (e90Var != null && zArr[2]) {
                aVar.i(2, e90Var.computeSize());
                this.f246053d.writeFields(aVar);
            }
            m80 m80Var = this.f246054e;
            if (m80Var != null && zArr[3]) {
                aVar.i(3, m80Var.computeSize());
                this.f246054e.writeFields(aVar);
            }
            u90 u90Var = this.f246055f;
            if (u90Var != null && zArr[4]) {
                aVar.i(4, u90Var.computeSize());
                this.f246055f.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            e90 e90Var2 = this.f246053d;
            if (e90Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, e90Var2.computeSize());
            }
            m80 m80Var2 = this.f246054e;
            if (m80Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, m80Var2.computeSize());
            }
            u90 u90Var2 = this.f246055f;
            if (u90Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, u90Var2.computeSize());
            }
            return i17 + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                wq4.kd kdVar3 = new wq4.kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                this.BaseResponse = kdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                e90 e90Var3 = new e90();
                if (bArr2 != null && bArr2.length > 0) {
                    e90Var3.parseFrom(bArr2);
                }
                this.f246053d = e90Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                m80 m80Var3 = new m80();
                if (bArr3 != null && bArr3.length > 0) {
                    m80Var3.parseFrom(bArr3);
                }
                this.f246054e = m80Var3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                u90 u90Var3 = new u90();
                if (bArr4 != null && bArr4.length > 0) {
                    u90Var3.parseFrom(bArr4);
                }
                this.f246055f = u90Var3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            e90 e90Var4 = new e90();
            if (bArr5 != null && bArr5.length > 0) {
                e90Var4.parseFrom(bArr5);
            }
            linkedList.add(e90Var4);
        }
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (x80) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f246057h[1] = true;
        return this;
    }
}
