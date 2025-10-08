package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class s44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409588d;

    /* renamed from: e, reason: collision with root package name */
    public v44 f409589e;

    /* renamed from: f, reason: collision with root package name */
    public u44 f409590f;

    /* renamed from: g, reason: collision with root package name */
    public t44 f409591g;

    /* renamed from: h, reason: collision with root package name */
    public r44 f409592h;

    /* renamed from: i, reason: collision with root package name */
    public w44 f409593i;

    /* renamed from: m, reason: collision with root package name */
    public x44 f409594m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s44)) {
            return false;
        }
        s44 s44Var = (s44) fVar;
        return oy0.f.a(Integer.valueOf(this.f409588d), Integer.valueOf(s44Var.f409588d)) && oy0.f.a(this.f409589e, s44Var.f409589e) && oy0.f.a(this.f409590f, s44Var.f409590f) && oy0.f.a(this.f409591g, s44Var.f409591g) && oy0.f.a(this.f409592h, s44Var.f409592h) && oy0.f.a(this.f409593i, s44Var.f409593i) && oy0.f.a(this.f409594m, s44Var.f409594m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409588d);
            v44 v44Var = this.f409589e;
            if (v44Var != null) {
                aVar.i(2, v44Var.computeSize());
                this.f409589e.writeFields(aVar);
            }
            u44 u44Var = this.f409590f;
            if (u44Var != null) {
                aVar.i(3, u44Var.computeSize());
                this.f409590f.writeFields(aVar);
            }
            t44 t44Var = this.f409591g;
            if (t44Var != null) {
                aVar.i(4, t44Var.computeSize());
                this.f409591g.writeFields(aVar);
            }
            r44 r44Var = this.f409592h;
            if (r44Var != null) {
                aVar.i(5, r44Var.computeSize());
                this.f409592h.writeFields(aVar);
            }
            w44 w44Var = this.f409593i;
            if (w44Var != null) {
                aVar.i(6, w44Var.computeSize());
                this.f409593i.writeFields(aVar);
            }
            x44 x44Var = this.f409594m;
            if (x44Var != null) {
                aVar.i(7, x44Var.computeSize());
                this.f409594m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409588d) + 0;
            v44 v44Var2 = this.f409589e;
            if (v44Var2 != null) {
                iE += gl5.a.i(2, v44Var2.computeSize());
            }
            u44 u44Var2 = this.f409590f;
            if (u44Var2 != null) {
                iE += gl5.a.i(3, u44Var2.computeSize());
            }
            t44 t44Var2 = this.f409591g;
            if (t44Var2 != null) {
                iE += gl5.a.i(4, t44Var2.computeSize());
            }
            r44 r44Var2 = this.f409592h;
            if (r44Var2 != null) {
                iE += gl5.a.i(5, r44Var2.computeSize());
            }
            w44 w44Var2 = this.f409593i;
            if (w44Var2 != null) {
                iE += gl5.a.i(6, w44Var2.computeSize());
            }
            x44 x44Var2 = this.f409594m;
            return x44Var2 != null ? iE + gl5.a.i(7, x44Var2.computeSize()) : iE;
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
        s44 s44Var = (s44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s44Var.f409588d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    v44 v44Var3 = new v44();
                    if (bArr != null && bArr.length > 0) {
                        v44Var3.parseFrom(bArr);
                    }
                    s44Var.f409589e = v44Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    u44 u44Var3 = new u44();
                    if (bArr2 != null && bArr2.length > 0) {
                        u44Var3.parseFrom(bArr2);
                    }
                    s44Var.f409590f = u44Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    t44 t44Var3 = new t44();
                    if (bArr3 != null && bArr3.length > 0) {
                        t44Var3.parseFrom(bArr3);
                    }
                    s44Var.f409591g = t44Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    r44 r44Var3 = new r44();
                    if (bArr4 != null && bArr4.length > 0) {
                        r44Var3.parseFrom(bArr4);
                    }
                    s44Var.f409592h = r44Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    w44 w44Var3 = new w44();
                    if (bArr5 != null && bArr5.length > 0) {
                        w44Var3.parseFrom(bArr5);
                    }
                    s44Var.f409593i = w44Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    x44 x44Var3 = new x44();
                    if (bArr6 != null && bArr6.length > 0) {
                        x44Var3.parseFrom(bArr6);
                    }
                    s44Var.f409594m = x44Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
