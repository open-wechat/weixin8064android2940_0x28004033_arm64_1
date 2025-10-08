package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class uy4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412093d;

    /* renamed from: e, reason: collision with root package name */
    public String f412094e;

    /* renamed from: f, reason: collision with root package name */
    public String f412095f;

    /* renamed from: g, reason: collision with root package name */
    public wc6 f412096g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uy4)) {
            return false;
        }
        uy4 uy4Var = (uy4) fVar;
        return oy0.f.a(Integer.valueOf(this.f412093d), Integer.valueOf(uy4Var.f412093d)) && oy0.f.a(this.f412094e, uy4Var.f412094e) && oy0.f.a(this.f412095f, uy4Var.f412095f) && oy0.f.a(this.f412096g, uy4Var.f412096g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412093d);
            String str = this.f412094e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412095f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            wc6 wc6Var = this.f412096g;
            if (wc6Var != null) {
                aVar.i(4, wc6Var.computeSize());
                this.f412096g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412093d) + 0;
            String str3 = this.f412094e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f412095f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            wc6 wc6Var2 = this.f412096g;
            return wc6Var2 != null ? iE + gl5.a.i(4, wc6Var2.computeSize()) : iE;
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
        uy4 uy4Var = (uy4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uy4Var.f412093d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uy4Var.f412094e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            uy4Var.f412095f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            wc6 wc6Var3 = new wc6();
            if (bArr != null && bArr.length > 0) {
                wc6Var3.parseFrom(bArr);
            }
            uy4Var.f412096g = wc6Var3;
        }
        return 0;
    }
}
