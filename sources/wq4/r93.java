package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408886d;

    /* renamed from: e, reason: collision with root package name */
    public String f408887e;

    /* renamed from: f, reason: collision with root package name */
    public int f408888f;

    /* renamed from: g, reason: collision with root package name */
    public int f408889g;

    /* renamed from: h, reason: collision with root package name */
    public qs4 f408890h;

    /* renamed from: i, reason: collision with root package name */
    public rs4 f408891i;

    /* renamed from: m, reason: collision with root package name */
    public rs4 f408892m;

    /* renamed from: n, reason: collision with root package name */
    public ss4 f408893n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r93)) {
            return false;
        }
        r93 r93Var = (r93) fVar;
        return oy0.f.a(this.BaseResponse, r93Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408886d), Integer.valueOf(r93Var.f408886d)) && oy0.f.a(this.f408887e, r93Var.f408887e) && oy0.f.a(Integer.valueOf(this.f408888f), Integer.valueOf(r93Var.f408888f)) && oy0.f.a(Integer.valueOf(this.f408889g), Integer.valueOf(r93Var.f408889g)) && oy0.f.a(this.f408890h, r93Var.f408890h) && oy0.f.a(this.f408891i, r93Var.f408891i) && oy0.f.a(this.f408892m, r93Var.f408892m) && oy0.f.a(this.f408893n, r93Var.f408893n);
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
            aVar.e(2, this.f408886d);
            String str = this.f408887e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f408888f);
            aVar.e(5, this.f408889g);
            qs4 qs4Var = this.f408890h;
            if (qs4Var != null) {
                aVar.i(6, qs4Var.computeSize());
                this.f408890h.writeFields(aVar);
            }
            rs4 rs4Var = this.f408891i;
            if (rs4Var != null) {
                aVar.i(7, rs4Var.computeSize());
                this.f408891i.writeFields(aVar);
            }
            rs4 rs4Var2 = this.f408892m;
            if (rs4Var2 != null) {
                aVar.i(8, rs4Var2.computeSize());
                this.f408892m.writeFields(aVar);
            }
            ss4 ss4Var = this.f408893n;
            if (ss4Var != null) {
                aVar.i(9, ss4Var.computeSize());
                this.f408893n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408886d);
            String str2 = this.f408887e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iE = i17 + gl5.a.e(4, this.f408888f) + gl5.a.e(5, this.f408889g);
            qs4 qs4Var2 = this.f408890h;
            if (qs4Var2 != null) {
                iE += gl5.a.i(6, qs4Var2.computeSize());
            }
            rs4 rs4Var3 = this.f408891i;
            if (rs4Var3 != null) {
                iE += gl5.a.i(7, rs4Var3.computeSize());
            }
            rs4 rs4Var4 = this.f408892m;
            if (rs4Var4 != null) {
                iE += gl5.a.i(8, rs4Var4.computeSize());
            }
            ss4 ss4Var2 = this.f408893n;
            return ss4Var2 != null ? iE + gl5.a.i(9, ss4Var2.computeSize()) : iE;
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
        r93 r93Var = (r93) objArr[1];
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
                    r93Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                r93Var.f408886d = aVar3.g(iIntValue);
                return 0;
            case 3:
                r93Var.f408887e = aVar3.k(iIntValue);
                return 0;
            case 4:
                r93Var.f408888f = aVar3.g(iIntValue);
                return 0;
            case 5:
                r93Var.f408889g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    qs4 qs4Var3 = new qs4();
                    if (bArr2 != null && bArr2.length > 0) {
                        qs4Var3.parseFrom(bArr2);
                    }
                    r93Var.f408890h = qs4Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    rs4 rs4Var5 = new rs4();
                    if (bArr3 != null && bArr3.length > 0) {
                        rs4Var5.parseFrom(bArr3);
                    }
                    r93Var.f408891i = rs4Var5;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    rs4 rs4Var6 = new rs4();
                    if (bArr4 != null && bArr4.length > 0) {
                        rs4Var6.parseFrom(bArr4);
                    }
                    r93Var.f408892m = rs4Var6;
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ss4 ss4Var3 = new ss4();
                    if (bArr5 != null && bArr5.length > 0) {
                        ss4Var3.parseFrom(bArr5);
                    }
                    r93Var.f408893n = ss4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
