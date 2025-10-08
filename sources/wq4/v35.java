package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class v35 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f412213d;

    /* renamed from: e */
    public pl3 f412214e;

    /* renamed from: f */
    public c60 f412215f;

    /* renamed from: g */
    public ul f412216g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v35)) {
            return false;
        }
        v35 v35Var = (v35) fVar;
        return oy0.f.a(Integer.valueOf(this.f412213d), Integer.valueOf(v35Var.f412213d)) && oy0.f.a(this.f412214e, v35Var.f412214e) && oy0.f.a(this.f412215f, v35Var.f412215f) && oy0.f.a(this.f412216g, v35Var.f412216g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412213d);
            pl3 pl3Var = this.f412214e;
            if (pl3Var != null) {
                aVar.i(2, pl3Var.computeSize());
                this.f412214e.writeFields(aVar);
            }
            c60 c60Var = this.f412215f;
            if (c60Var != null) {
                aVar.i(3, c60Var.computeSize());
                this.f412215f.writeFields(aVar);
            }
            ul ulVar = this.f412216g;
            if (ulVar != null) {
                aVar.i(4, ulVar.computeSize());
                this.f412216g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412213d) + 0;
            pl3 pl3Var2 = this.f412214e;
            if (pl3Var2 != null) {
                iE += gl5.a.i(2, pl3Var2.computeSize());
            }
            c60 c60Var2 = this.f412215f;
            if (c60Var2 != null) {
                iE += gl5.a.i(3, c60Var2.computeSize());
            }
            ul ulVar2 = this.f412216g;
            return ulVar2 != null ? iE + gl5.a.i(4, ulVar2.computeSize()) : iE;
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
        v35 v35Var = (v35) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v35Var.f412213d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                pl3 pl3Var3 = new pl3();
                if (bArr != null && bArr.length > 0) {
                    pl3Var3.parseFrom(bArr);
                }
                v35Var.f412214e = pl3Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                c60 c60Var3 = new c60();
                if (bArr2 != null && bArr2.length > 0) {
                    c60Var3.parseFrom(bArr2);
                }
                v35Var.f412215f = c60Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            ul ulVar3 = new ul();
            if (bArr3 != null && bArr3.length > 0) {
                ulVar3.parseFrom(bArr3);
            }
            v35Var.f412216g = ulVar3;
        }
        return 0;
    }
}
