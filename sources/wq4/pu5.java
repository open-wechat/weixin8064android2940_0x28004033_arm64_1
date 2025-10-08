package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pu5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public SnsObject f407656d;

    /* renamed from: e */
    public oh5 f407657e;

    /* renamed from: f */
    public oh5 f407658f;

    /* renamed from: g */
    public oh5 f407659g;

    /* renamed from: h */
    public oh5 f407660h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pu5)) {
            return false;
        }
        pu5 pu5Var = (pu5) fVar;
        return oy0.f.a(this.f407656d, pu5Var.f407656d) && oy0.f.a(this.f407657e, pu5Var.f407657e) && oy0.f.a(this.f407658f, pu5Var.f407658f) && oy0.f.a(this.f407659g, pu5Var.f407659g) && oy0.f.a(this.f407660h, pu5Var.f407660h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            SnsObject snsObject = this.f407656d;
            if (snsObject != null) {
                aVar.i(1, snsObject.computeSize());
                this.f407656d.writeFields(aVar);
            }
            oh5 oh5Var = this.f407657e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f407657e.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f407658f;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f407658f.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f407659g;
            if (oh5Var3 != null) {
                aVar.i(4, oh5Var3.computeSize());
                this.f407659g.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f407660h;
            if (oh5Var4 != null) {
                aVar.i(5, oh5Var4.computeSize());
                this.f407660h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            SnsObject snsObject2 = this.f407656d;
            int i17 = snsObject2 != null ? 0 + gl5.a.i(1, snsObject2.computeSize()) : 0;
            oh5 oh5Var5 = this.f407657e;
            if (oh5Var5 != null) {
                i17 += gl5.a.i(2, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f407658f;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(3, oh5Var6.computeSize());
            }
            oh5 oh5Var7 = this.f407659g;
            if (oh5Var7 != null) {
                i17 += gl5.a.i(4, oh5Var7.computeSize());
            }
            oh5 oh5Var8 = this.f407660h;
            return oh5Var8 != null ? i17 + gl5.a.i(5, oh5Var8.computeSize()) : i17;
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
        pu5 pu5Var = (pu5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                SnsObject snsObject3 = new SnsObject();
                if (bArr != null && bArr.length > 0) {
                    snsObject3.parseFrom(bArr);
                }
                pu5Var.f407656d = snsObject3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                oh5 oh5Var9 = new oh5();
                if (bArr2 != null && bArr2.length > 0) {
                    oh5Var9.b(bArr2);
                }
                pu5Var.f407657e = oh5Var9;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                oh5 oh5Var10 = new oh5();
                if (bArr3 != null && bArr3.length > 0) {
                    oh5Var10.b(bArr3);
                }
                pu5Var.f407658f = oh5Var10;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                oh5 oh5Var11 = new oh5();
                if (bArr4 != null && bArr4.length > 0) {
                    oh5Var11.b(bArr4);
                }
                pu5Var.f407659g = oh5Var11;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            oh5 oh5Var12 = new oh5();
            if (bArr5 != null && bArr5.length > 0) {
                oh5Var12.b(bArr5);
            }
            pu5Var.f407660h = oh5Var12;
        }
        return 0;
    }
}
