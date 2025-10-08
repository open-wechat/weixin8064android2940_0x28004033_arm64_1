package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v73 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f412313d;

    /* renamed from: e, reason: collision with root package name */
    public String f412314e;

    /* renamed from: f, reason: collision with root package name */
    public hl3 f412315f;

    /* renamed from: g, reason: collision with root package name */
    public op f412316g;

    /* renamed from: h, reason: collision with root package name */
    public m74 f412317h;

    /* renamed from: i, reason: collision with root package name */
    public fl3 f412318i;

    /* renamed from: m, reason: collision with root package name */
    public ln3 f412319m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v73)) {
            return false;
        }
        v73 v73Var = (v73) fVar;
        return oy0.f.a(this.BaseResponse, v73Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f412313d), Integer.valueOf(v73Var.f412313d)) && oy0.f.a(this.f412314e, v73Var.f412314e) && oy0.f.a(this.f412315f, v73Var.f412315f) && oy0.f.a(this.f412316g, v73Var.f412316g) && oy0.f.a(this.f412317h, v73Var.f412317h) && oy0.f.a(this.f412318i, v73Var.f412318i) && oy0.f.a(this.f412319m, v73Var.f412319m);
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
            aVar.e(2, this.f412313d);
            String str = this.f412314e;
            if (str != null) {
                aVar.j(3, str);
            }
            hl3 hl3Var = this.f412315f;
            if (hl3Var != null) {
                aVar.i(4, hl3Var.computeSize());
                this.f412315f.writeFields(aVar);
            }
            op opVar = this.f412316g;
            if (opVar != null) {
                aVar.i(8, opVar.computeSize());
                this.f412316g.writeFields(aVar);
            }
            m74 m74Var = this.f412317h;
            if (m74Var != null) {
                aVar.i(9, m74Var.computeSize());
                this.f412317h.writeFields(aVar);
            }
            fl3 fl3Var = this.f412318i;
            if (fl3Var != null) {
                aVar.i(10, fl3Var.computeSize());
                this.f412318i.writeFields(aVar);
            }
            ln3 ln3Var = this.f412319m;
            if (ln3Var != null) {
                aVar.i(11, ln3Var.computeSize());
                this.f412319m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412313d);
            String str2 = this.f412314e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            hl3 hl3Var2 = this.f412315f;
            if (hl3Var2 != null) {
                i17 += gl5.a.i(4, hl3Var2.computeSize());
            }
            op opVar2 = this.f412316g;
            if (opVar2 != null) {
                i17 += gl5.a.i(8, opVar2.computeSize());
            }
            m74 m74Var2 = this.f412317h;
            if (m74Var2 != null) {
                i17 += gl5.a.i(9, m74Var2.computeSize());
            }
            fl3 fl3Var2 = this.f412318i;
            if (fl3Var2 != null) {
                i17 += gl5.a.i(10, fl3Var2.computeSize());
            }
            ln3 ln3Var2 = this.f412319m;
            return ln3Var2 != null ? i17 + gl5.a.i(11, ln3Var2.computeSize()) : i17;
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
        v73 v73Var = (v73) objArr[1];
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
                v73Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            v73Var.f412313d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            v73Var.f412314e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                hl3 hl3Var3 = new hl3();
                if (bArr2 != null && bArr2.length > 0) {
                    hl3Var3.parseFrom(bArr2);
                }
                v73Var.f412315f = hl3Var3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    op opVar3 = new op();
                    if (bArr3 != null && bArr3.length > 0) {
                        opVar3.parseFrom(bArr3);
                    }
                    v73Var.f412316g = opVar3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    m74 m74Var3 = new m74();
                    if (bArr4 != null && bArr4.length > 0) {
                        m74Var3.parseFrom(bArr4);
                    }
                    v73Var.f412317h = m74Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    fl3 fl3Var3 = new fl3();
                    if (bArr5 != null && bArr5.length > 0) {
                        fl3Var3.parseFrom(bArr5);
                    }
                    v73Var.f412318i = fl3Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    ln3 ln3Var3 = new ln3();
                    if (bArr6 != null && bArr6.length > 0) {
                        ln3Var3.parseFrom(bArr6);
                    }
                    v73Var.f412319m = ln3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
