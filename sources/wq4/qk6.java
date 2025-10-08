package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class qk6 extends yf5 {

    /* renamed from: d */
    public oh5 f408368d;

    /* renamed from: e */
    public nh5 f408369e;

    /* renamed from: f */
    public String f408370f;

    /* renamed from: g */
    public oh5 f408371g;

    /* renamed from: h */
    public nh5 f408372h;

    /* renamed from: i */
    public nh5 f408373i;

    /* renamed from: m */
    public String f408374m;

    /* renamed from: n */
    public nh5 f408375n;

    /* renamed from: o */
    public nh5 f408376o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qk6)) {
            return false;
        }
        qk6 qk6Var = (qk6) fVar;
        return oy0.f.a(this.BaseResponse, qk6Var.BaseResponse) && oy0.f.a(this.f408368d, qk6Var.f408368d) && oy0.f.a(this.f408369e, qk6Var.f408369e) && oy0.f.a(this.f408370f, qk6Var.f408370f) && oy0.f.a(this.f408371g, qk6Var.f408371g) && oy0.f.a(this.f408372h, qk6Var.f408372h) && oy0.f.a(this.f408373i, qk6Var.f408373i) && oy0.f.a(this.f408374m, qk6Var.f408374m) && oy0.f.a(this.f408375n, qk6Var.f408375n) && oy0.f.a(this.f408376o, qk6Var.f408376o);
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
            oh5 oh5Var = this.f408368d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f408368d.writeFields(aVar);
            }
            nh5 nh5Var = this.f408369e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f408369e.writeFields(aVar);
            }
            String str = this.f408370f;
            if (str != null) {
                aVar.j(4, str);
            }
            oh5 oh5Var2 = this.f408371g;
            if (oh5Var2 != null) {
                aVar.i(5, oh5Var2.computeSize());
                this.f408371g.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f408372h;
            if (nh5Var2 != null) {
                aVar.i(6, nh5Var2.computeSize());
                this.f408372h.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f408373i;
            if (nh5Var3 != null) {
                aVar.i(7, nh5Var3.computeSize());
                this.f408373i.writeFields(aVar);
            }
            String str2 = this.f408374m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            nh5 nh5Var4 = this.f408375n;
            if (nh5Var4 != null) {
                aVar.i(9, nh5Var4.computeSize());
                this.f408375n.writeFields(aVar);
            }
            nh5 nh5Var5 = this.f408376o;
            if (nh5Var5 != null) {
                aVar.i(10, nh5Var5.computeSize());
                this.f408376o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            oh5 oh5Var3 = this.f408368d;
            if (oh5Var3 != null) {
                i17 += gl5.a.i(2, oh5Var3.computeSize());
            }
            nh5 nh5Var6 = this.f408369e;
            if (nh5Var6 != null) {
                i17 += gl5.a.i(3, nh5Var6.computeSize());
            }
            String str3 = this.f408370f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            oh5 oh5Var4 = this.f408371g;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(5, oh5Var4.computeSize());
            }
            nh5 nh5Var7 = this.f408372h;
            if (nh5Var7 != null) {
                i17 += gl5.a.i(6, nh5Var7.computeSize());
            }
            nh5 nh5Var8 = this.f408373i;
            if (nh5Var8 != null) {
                i17 += gl5.a.i(7, nh5Var8.computeSize());
            }
            String str4 = this.f408374m;
            if (str4 != null) {
                i17 += gl5.a.j(8, str4);
            }
            nh5 nh5Var9 = this.f408375n;
            if (nh5Var9 != null) {
                i17 += gl5.a.i(9, nh5Var9.computeSize());
            }
            nh5 nh5Var10 = this.f408376o;
            return nh5Var10 != null ? i17 + gl5.a.i(10, nh5Var10.computeSize()) : i17;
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
        qk6 qk6Var = (qk6) objArr[1];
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
                    qk6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var5 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var5.b(bArr2);
                    }
                    qk6Var.f408368d = oh5Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var11 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var11.b(bArr3);
                    }
                    qk6Var.f408369e = nh5Var11;
                }
                return 0;
            case 4:
                qk6Var.f408370f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var6 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var6.b(bArr4);
                    }
                    qk6Var.f408371g = oh5Var6;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var12 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var12.b(bArr5);
                    }
                    qk6Var.f408372h = nh5Var12;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var13 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var13.b(bArr6);
                    }
                    qk6Var.f408373i = nh5Var13;
                }
                return 0;
            case 8:
                qk6Var.f408374m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var14 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var14.b(bArr7);
                    }
                    qk6Var.f408375n = nh5Var14;
                }
                return 0;
            case 10:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    nh5 nh5Var15 = new nh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        nh5Var15.b(bArr8);
                    }
                    qk6Var.f408376o = nh5Var15;
                }
                return 0;
            default:
                return -1;
        }
    }
}
