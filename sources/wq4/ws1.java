package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ws1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f413671d;

    /* renamed from: e */
    public xa4 f413672e;

    /* renamed from: f */
    public jb4 f413673f;

    /* renamed from: g */
    public int f413674g;

    /* renamed from: h */
    public wa4 f413675h;

    /* renamed from: i */
    public ob4 f413676i;

    /* renamed from: m */
    public ib4 f413677m;

    /* renamed from: n */
    public ya4 f413678n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ws1)) {
            return false;
        }
        ws1 ws1Var = (ws1) fVar;
        return oy0.f.a(this.f413671d, ws1Var.f413671d) && oy0.f.a(this.f413672e, ws1Var.f413672e) && oy0.f.a(this.f413673f, ws1Var.f413673f) && oy0.f.a(Integer.valueOf(this.f413674g), Integer.valueOf(ws1Var.f413674g)) && oy0.f.a(this.f413675h, ws1Var.f413675h) && oy0.f.a(this.f413676i, ws1Var.f413676i) && oy0.f.a(this.f413677m, ws1Var.f413677m) && oy0.f.a(this.f413678n, ws1Var.f413678n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413671d;
            if (str != null) {
                aVar.j(1, str);
            }
            xa4 xa4Var = this.f413672e;
            if (xa4Var != null) {
                aVar.i(2, xa4Var.computeSize());
                this.f413672e.writeFields(aVar);
            }
            jb4 jb4Var = this.f413673f;
            if (jb4Var != null) {
                aVar.i(3, jb4Var.computeSize());
                this.f413673f.writeFields(aVar);
            }
            aVar.e(4, this.f413674g);
            wa4 wa4Var = this.f413675h;
            if (wa4Var != null) {
                aVar.i(5, wa4Var.computeSize());
                this.f413675h.writeFields(aVar);
            }
            ob4 ob4Var = this.f413676i;
            if (ob4Var != null) {
                aVar.i(6, ob4Var.computeSize());
                this.f413676i.writeFields(aVar);
            }
            ib4 ib4Var = this.f413677m;
            if (ib4Var != null) {
                aVar.i(7, ib4Var.computeSize());
                this.f413677m.writeFields(aVar);
            }
            ya4 ya4Var = this.f413678n;
            if (ya4Var != null) {
                aVar.i(8, ya4Var.computeSize());
                this.f413678n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f413671d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            xa4 xa4Var2 = this.f413672e;
            if (xa4Var2 != null) {
                iJ += gl5.a.i(2, xa4Var2.computeSize());
            }
            jb4 jb4Var2 = this.f413673f;
            if (jb4Var2 != null) {
                iJ += gl5.a.i(3, jb4Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(4, this.f413674g);
            wa4 wa4Var2 = this.f413675h;
            if (wa4Var2 != null) {
                iE += gl5.a.i(5, wa4Var2.computeSize());
            }
            ob4 ob4Var2 = this.f413676i;
            if (ob4Var2 != null) {
                iE += gl5.a.i(6, ob4Var2.computeSize());
            }
            ib4 ib4Var2 = this.f413677m;
            if (ib4Var2 != null) {
                iE += gl5.a.i(7, ib4Var2.computeSize());
            }
            ya4 ya4Var2 = this.f413678n;
            return ya4Var2 != null ? iE + gl5.a.i(8, ya4Var2.computeSize()) : iE;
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
        ws1 ws1Var = (ws1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ws1Var.f413671d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xa4 xa4Var3 = new xa4();
                    if (bArr != null && bArr.length > 0) {
                        xa4Var3.parseFrom(bArr);
                    }
                    ws1Var.f413672e = xa4Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    jb4 jb4Var3 = new jb4();
                    if (bArr2 != null && bArr2.length > 0) {
                        jb4Var3.parseFrom(bArr2);
                    }
                    ws1Var.f413673f = jb4Var3;
                }
                return 0;
            case 4:
                ws1Var.f413674g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    wa4 wa4Var3 = new wa4();
                    if (bArr3 != null && bArr3.length > 0) {
                        wa4Var3.parseFrom(bArr3);
                    }
                    ws1Var.f413675h = wa4Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ob4 ob4Var3 = new ob4();
                    if (bArr4 != null && bArr4.length > 0) {
                        ob4Var3.parseFrom(bArr4);
                    }
                    ws1Var.f413676i = ob4Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    ib4 ib4Var3 = new ib4();
                    if (bArr5 != null && bArr5.length > 0) {
                        ib4Var3.parseFrom(bArr5);
                    }
                    ws1Var.f413677m = ib4Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    ya4 ya4Var3 = new ya4();
                    if (bArr6 != null && bArr6.length > 0) {
                        ya4Var3.parseFrom(bArr6);
                    }
                    ws1Var.f413678n = ya4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
