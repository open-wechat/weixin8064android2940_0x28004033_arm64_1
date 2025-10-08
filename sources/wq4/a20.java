package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f394370d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f394371e;

    /* renamed from: f */
    public wv4 f394372f;

    /* renamed from: g */
    public jh5 f394373g;

    /* renamed from: h */
    public cg5 f394374h;

    /* renamed from: i */
    public int f394375i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a20)) {
            return false;
        }
        a20 a20Var = (a20) fVar;
        return oy0.f.a(Integer.valueOf(this.f394370d), Integer.valueOf(a20Var.f394370d)) && oy0.f.a(this.f394371e, a20Var.f394371e) && oy0.f.a(this.f394372f, a20Var.f394372f) && oy0.f.a(this.f394373g, a20Var.f394373g) && oy0.f.a(this.f394374h, a20Var.f394374h) && oy0.f.a(Integer.valueOf(this.f394375i), Integer.valueOf(a20Var.f394375i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394370d);
            com.tencent.mm.protobuf.g gVar = this.f394371e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            wv4 wv4Var = this.f394372f;
            if (wv4Var != null) {
                aVar.i(3, wv4Var.computeSize());
                this.f394372f.writeFields(aVar);
            }
            jh5 jh5Var = this.f394373g;
            if (jh5Var != null) {
                aVar.i(4, jh5Var.computeSize());
                this.f394373g.writeFields(aVar);
            }
            cg5 cg5Var = this.f394374h;
            if (cg5Var != null) {
                aVar.i(5, cg5Var.computeSize());
                this.f394374h.writeFields(aVar);
            }
            aVar.e(6, this.f394375i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394370d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f394371e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            wv4 wv4Var2 = this.f394372f;
            if (wv4Var2 != null) {
                iE += gl5.a.i(3, wv4Var2.computeSize());
            }
            jh5 jh5Var2 = this.f394373g;
            if (jh5Var2 != null) {
                iE += gl5.a.i(4, jh5Var2.computeSize());
            }
            cg5 cg5Var2 = this.f394374h;
            if (cg5Var2 != null) {
                iE += gl5.a.i(5, cg5Var2.computeSize());
            }
            return iE + gl5.a.e(6, this.f394375i);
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
        a20 a20Var = (a20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                a20Var.f394370d = aVar3.g(iIntValue);
                return 0;
            case 2:
                a20Var.f394371e = aVar3.d(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wv4 wv4Var3 = new wv4();
                    if (bArr != null && bArr.length > 0) {
                        wv4Var3.parseFrom(bArr);
                    }
                    a20Var.f394372f = wv4Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    jh5 jh5Var3 = new jh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        jh5Var3.parseFrom(bArr2);
                    }
                    a20Var.f394373g = jh5Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    cg5 cg5Var3 = new cg5();
                    if (bArr3 != null && bArr3.length > 0) {
                        cg5Var3.parseFrom(bArr3);
                    }
                    a20Var.f394374h = cg5Var3;
                }
                return 0;
            case 6:
                a20Var.f394375i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
