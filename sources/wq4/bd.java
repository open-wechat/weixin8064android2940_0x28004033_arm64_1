package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class bd extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public nh5 f395454d;

    /* renamed from: e */
    public ws6 f395455e;

    /* renamed from: f */
    public oz6 f395456f;

    /* renamed from: g */
    public nh5 f395457g;

    /* renamed from: h */
    public nh5 f395458h;

    /* renamed from: i */
    public int f395459i;

    /* renamed from: m */
    public String f395460m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bd)) {
            return false;
        }
        bd bdVar = (bd) fVar;
        return oy0.f.a(this.f395454d, bdVar.f395454d) && oy0.f.a(this.f395455e, bdVar.f395455e) && oy0.f.a(this.f395456f, bdVar.f395456f) && oy0.f.a(this.f395457g, bdVar.f395457g) && oy0.f.a(this.f395458h, bdVar.f395458h) && oy0.f.a(Integer.valueOf(this.f395459i), Integer.valueOf(bdVar.f395459i)) && oy0.f.a(this.f395460m, bdVar.f395460m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nh5 nh5Var = this.f395454d;
            if (nh5Var != null) {
                aVar.i(1, nh5Var.computeSize());
                this.f395454d.writeFields(aVar);
            }
            ws6 ws6Var = this.f395455e;
            if (ws6Var != null) {
                aVar.i(2, ws6Var.computeSize());
                this.f395455e.writeFields(aVar);
            }
            oz6 oz6Var = this.f395456f;
            if (oz6Var != null) {
                aVar.i(3, oz6Var.computeSize());
                this.f395456f.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f395457g;
            if (nh5Var2 != null) {
                aVar.i(4, nh5Var2.computeSize());
                this.f395457g.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f395458h;
            if (nh5Var3 != null) {
                aVar.i(5, nh5Var3.computeSize());
                this.f395458h.writeFields(aVar);
            }
            aVar.e(6, this.f395459i);
            String str = this.f395460m;
            if (str != null) {
                aVar.j(7, str);
            }
            return 0;
        }
        if (i16 == 1) {
            nh5 nh5Var4 = this.f395454d;
            int i17 = nh5Var4 != null ? 0 + gl5.a.i(1, nh5Var4.computeSize()) : 0;
            ws6 ws6Var2 = this.f395455e;
            if (ws6Var2 != null) {
                i17 += gl5.a.i(2, ws6Var2.computeSize());
            }
            oz6 oz6Var2 = this.f395456f;
            if (oz6Var2 != null) {
                i17 += gl5.a.i(3, oz6Var2.computeSize());
            }
            nh5 nh5Var5 = this.f395457g;
            if (nh5Var5 != null) {
                i17 += gl5.a.i(4, nh5Var5.computeSize());
            }
            nh5 nh5Var6 = this.f395458h;
            if (nh5Var6 != null) {
                i17 += gl5.a.i(5, nh5Var6.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f395459i);
            String str2 = this.f395460m;
            return str2 != null ? iE + gl5.a.j(7, str2) : iE;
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
        bd bdVar = (bd) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    nh5 nh5Var7 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var7.b(bArr);
                    }
                    bdVar.f395454d = nh5Var7;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ws6 ws6Var3 = new ws6();
                    if (bArr2 != null && bArr2.length > 0) {
                        ws6Var3.parseFrom(bArr2);
                    }
                    bdVar.f395455e = ws6Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oz6 oz6Var3 = new oz6();
                    if (bArr3 != null && bArr3.length > 0) {
                        oz6Var3.parseFrom(bArr3);
                    }
                    bdVar.f395456f = oz6Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var8 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var8.b(bArr4);
                    }
                    bdVar.f395457g = nh5Var8;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var9 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var9.b(bArr5);
                    }
                    bdVar.f395458h = nh5Var9;
                }
                return 0;
            case 6:
                bdVar.f395459i = aVar3.g(iIntValue);
                return 0;
            case 7:
                bdVar.f395460m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
