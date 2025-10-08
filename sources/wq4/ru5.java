package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ru5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public pu5 f409305d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f409306e;

    /* renamed from: f, reason: collision with root package name */
    public gx5 f409307f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f409308g;

    /* renamed from: h, reason: collision with root package name */
    public x4 f409309h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ru5)) {
            return false;
        }
        ru5 ru5Var = (ru5) fVar;
        return oy0.f.a(this.BaseResponse, ru5Var.BaseResponse) && oy0.f.a(this.f409305d, ru5Var.f409305d) && oy0.f.a(this.f409306e, ru5Var.f409306e) && oy0.f.a(this.f409307f, ru5Var.f409307f) && oy0.f.a(this.f409308g, ru5Var.f409308g) && oy0.f.a(this.f409309h, ru5Var.f409309h);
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
            pu5 pu5Var = this.f409305d;
            if (pu5Var != null) {
                aVar.i(2, pu5Var.computeSize());
                this.f409305d.writeFields(aVar);
            }
            nh5 nh5Var = this.f409306e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f409306e.writeFields(aVar);
            }
            gx5 gx5Var = this.f409307f;
            if (gx5Var != null) {
                aVar.i(4, gx5Var.computeSize());
                this.f409307f.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f409308g;
            if (nh5Var2 != null) {
                aVar.i(5, nh5Var2.computeSize());
                this.f409308g.writeFields(aVar);
            }
            x4 x4Var = this.f409309h;
            if (x4Var != null) {
                aVar.i(6, x4Var.computeSize());
                this.f409309h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            pu5 pu5Var2 = this.f409305d;
            if (pu5Var2 != null) {
                i17 += gl5.a.i(2, pu5Var2.computeSize());
            }
            nh5 nh5Var3 = this.f409306e;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(3, nh5Var3.computeSize());
            }
            gx5 gx5Var2 = this.f409307f;
            if (gx5Var2 != null) {
                i17 += gl5.a.i(4, gx5Var2.computeSize());
            }
            nh5 nh5Var4 = this.f409308g;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(5, nh5Var4.computeSize());
            }
            x4 x4Var2 = this.f409309h;
            return x4Var2 != null ? i17 + gl5.a.i(6, x4Var2.computeSize()) : i17;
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
        ru5 ru5Var = (ru5) objArr[1];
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
                    ru5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    pu5 pu5Var3 = new pu5();
                    if (bArr2 != null && bArr2.length > 0) {
                        pu5Var3.parseFrom(bArr2);
                    }
                    ru5Var.f409305d = pu5Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var5 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var5.b(bArr3);
                    }
                    ru5Var.f409306e = nh5Var5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    gx5 gx5Var3 = new gx5();
                    if (bArr4 != null && bArr4.length > 0) {
                        gx5Var3.parseFrom(bArr4);
                    }
                    ru5Var.f409307f = gx5Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var6 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var6.b(bArr5);
                    }
                    ru5Var.f409308g = nh5Var6;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    x4 x4Var3 = new x4();
                    if (bArr6 != null && bArr6.length > 0) {
                        x4Var3.parseFrom(bArr6);
                    }
                    ru5Var.f409309h = x4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
