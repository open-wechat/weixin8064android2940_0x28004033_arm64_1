package vv2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes8.dex */
public class a2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public z0 f386264d;

    /* renamed from: e, reason: collision with root package name */
    public c1 f386265e;

    /* renamed from: f, reason: collision with root package name */
    public d1 f386266f;

    /* renamed from: g, reason: collision with root package name */
    public j3 f386267g;

    /* renamed from: h, reason: collision with root package name */
    public w5 f386268h;

    /* renamed from: i, reason: collision with root package name */
    public h1 f386269i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) fVar;
        return oy0.f.a(this.BaseResponse, a2Var.BaseResponse) && oy0.f.a(this.f386264d, a2Var.f386264d) && oy0.f.a(this.f386265e, a2Var.f386265e) && oy0.f.a(this.f386266f, a2Var.f386266f) && oy0.f.a(this.f386267g, a2Var.f386267g) && oy0.f.a(this.f386268h, a2Var.f386268h) && oy0.f.a(this.f386269i, a2Var.f386269i);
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
            z0 z0Var = this.f386264d;
            if (z0Var != null) {
                aVar.i(3, z0Var.computeSize());
                this.f386264d.writeFields(aVar);
            }
            c1 c1Var = this.f386265e;
            if (c1Var != null) {
                aVar.i(4, c1Var.computeSize());
                this.f386265e.writeFields(aVar);
            }
            d1 d1Var = this.f386266f;
            if (d1Var != null) {
                aVar.i(5, d1Var.computeSize());
                this.f386266f.writeFields(aVar);
            }
            j3 j3Var = this.f386267g;
            if (j3Var != null) {
                aVar.i(6, j3Var.computeSize());
                this.f386267g.writeFields(aVar);
            }
            w5 w5Var = this.f386268h;
            if (w5Var != null) {
                aVar.i(8, w5Var.computeSize());
                this.f386268h.writeFields(aVar);
            }
            h1 h1Var = this.f386269i;
            if (h1Var != null) {
                aVar.i(9, h1Var.computeSize());
                this.f386269i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            z0 z0Var2 = this.f386264d;
            if (z0Var2 != null) {
                i17 += gl5.a.i(3, z0Var2.computeSize());
            }
            c1 c1Var2 = this.f386265e;
            if (c1Var2 != null) {
                i17 += gl5.a.i(4, c1Var2.computeSize());
            }
            d1 d1Var2 = this.f386266f;
            if (d1Var2 != null) {
                i17 += gl5.a.i(5, d1Var2.computeSize());
            }
            j3 j3Var2 = this.f386267g;
            if (j3Var2 != null) {
                i17 += gl5.a.i(6, j3Var2.computeSize());
            }
            w5 w5Var2 = this.f386268h;
            if (w5Var2 != null) {
                i17 += gl5.a.i(8, w5Var2.computeSize());
            }
            h1 h1Var2 = this.f386269i;
            return h1Var2 != null ? i17 + gl5.a.i(9, h1Var2.computeSize()) : i17;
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
        a2 a2Var = (a2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                a2Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                z0 z0Var3 = new z0();
                if (bArr2 != null && bArr2.length > 0) {
                    z0Var3.parseFrom(bArr2);
                }
                a2Var.f386264d = z0Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                c1 c1Var3 = new c1();
                if (bArr3 != null && bArr3.length > 0) {
                    c1Var3.parseFrom(bArr3);
                }
                a2Var.f386265e = c1Var3;
            }
            return 0;
        }
        if (iIntValue == 5) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                d1 d1Var3 = new d1();
                if (bArr4 != null && bArr4.length > 0) {
                    d1Var3.parseFrom(bArr4);
                }
                a2Var.f386266f = d1Var3;
            }
            return 0;
        }
        if (iIntValue == 6) {
            LinkedList linkedListJ5 = aVar3.j(iIntValue);
            int size5 = linkedListJ5.size();
            for (int i28 = 0; i28 < size5; i28++) {
                byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                j3 j3Var3 = new j3();
                if (bArr5 != null && bArr5.length > 0) {
                    j3Var3.parseFrom(bArr5);
                }
                a2Var.f386267g = j3Var3;
            }
            return 0;
        }
        if (iIntValue == 8) {
            LinkedList linkedListJ6 = aVar3.j(iIntValue);
            int size6 = linkedListJ6.size();
            for (int i29 = 0; i29 < size6; i29++) {
                byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                w5 w5Var3 = new w5();
                if (bArr6 != null && bArr6.length > 0) {
                    w5Var3.parseFrom(bArr6);
                }
                a2Var.f386268h = w5Var3;
            }
            return 0;
        }
        if (iIntValue != 9) {
            return -1;
        }
        LinkedList linkedListJ7 = aVar3.j(iIntValue);
        int size7 = linkedListJ7.size();
        for (int i36 = 0; i36 < size7; i36++) {
            byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
            h1 h1Var3 = new h1();
            if (bArr7 != null && bArr7.length > 0) {
                h1Var3.parseFrom(bArr7);
            }
            a2Var.f386269i = h1Var3;
        }
        return 0;
    }
}
