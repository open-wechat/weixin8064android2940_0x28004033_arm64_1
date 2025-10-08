package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f410503d;

    /* renamed from: e */
    public eg5 f410504e;

    /* renamed from: f */
    public jh5 f410505f;

    /* renamed from: g */
    public a20 f410506g;

    /* renamed from: h */
    public final LinkedList f410507h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t50)) {
            return false;
        }
        t50 t50Var = (t50) fVar;
        return oy0.f.a(Integer.valueOf(this.f410503d), Integer.valueOf(t50Var.f410503d)) && oy0.f.a(this.f410504e, t50Var.f410504e) && oy0.f.a(this.f410505f, t50Var.f410505f) && oy0.f.a(this.f410506g, t50Var.f410506g) && oy0.f.a(this.f410507h, t50Var.f410507h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410507h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410503d);
            eg5 eg5Var = this.f410504e;
            if (eg5Var != null) {
                aVar.i(2, eg5Var.computeSize());
                this.f410504e.writeFields(aVar);
            }
            jh5 jh5Var = this.f410505f;
            if (jh5Var != null) {
                aVar.i(3, jh5Var.computeSize());
                this.f410505f.writeFields(aVar);
            }
            a20 a20Var = this.f410506g;
            if (a20Var != null) {
                aVar.i(4, a20Var.computeSize());
                this.f410506g.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410503d) + 0;
            eg5 eg5Var2 = this.f410504e;
            if (eg5Var2 != null) {
                iE += gl5.a.i(2, eg5Var2.computeSize());
            }
            jh5 jh5Var2 = this.f410505f;
            if (jh5Var2 != null) {
                iE += gl5.a.i(3, jh5Var2.computeSize());
            }
            a20 a20Var2 = this.f410506g;
            if (a20Var2 != null) {
                iE += gl5.a.i(4, a20Var2.computeSize());
            }
            return iE + gl5.a.g(5, 8, linkedList);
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
        t50 t50Var = (t50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t50Var.f410503d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                eg5 eg5Var3 = new eg5();
                if (bArr2 != null && bArr2.length > 0) {
                    eg5Var3.parseFrom(bArr2);
                }
                t50Var.f410504e = eg5Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                jh5 jh5Var3 = new jh5();
                if (bArr3 != null && bArr3.length > 0) {
                    jh5Var3.parseFrom(bArr3);
                }
                t50Var.f410505f = jh5Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                a20 a20Var3 = new a20();
                if (bArr4 != null && bArr4.length > 0) {
                    a20Var3.parseFrom(bArr4);
                }
                t50Var.f410506g = a20Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
            a20 a20Var4 = new a20();
            if (bArr5 != null && bArr5.length > 0) {
                a20Var4.parseFrom(bArr5);
            }
            t50Var.f410507h.add(a20Var4);
        }
        return 0;
    }
}
