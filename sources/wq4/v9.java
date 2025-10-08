package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class v9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412346d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f412347e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f412348f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v9)) {
            return false;
        }
        v9 v9Var = (v9) fVar;
        return oy0.f.a(Integer.valueOf(this.f412346d), Integer.valueOf(v9Var.f412346d)) && oy0.f.a(this.f412347e, v9Var.f412347e) && oy0.f.a(this.f412348f, v9Var.f412348f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412346d);
            aVar.g(2, 8, this.f412347e);
            String str = this.f412348f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412346d) + 0 + gl5.a.g(2, 8, this.f412347e);
            String str2 = this.f412348f;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f412347e.clear();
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
        v9 v9Var = (v9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v9Var.f412346d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            v9Var.f412348f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            it5 it5Var = new it5();
            if (bArr2 != null && bArr2.length > 0) {
                it5Var.parseFrom(bArr2);
            }
            v9Var.f412347e.add(it5Var);
        }
        return 0;
    }
}
