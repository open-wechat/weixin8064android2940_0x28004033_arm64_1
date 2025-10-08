package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class k9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402980d;

    /* renamed from: e, reason: collision with root package name */
    public String f402981e;

    /* renamed from: f, reason: collision with root package name */
    public int f402982f;

    /* renamed from: g, reason: collision with root package name */
    public int f402983g;

    /* renamed from: h, reason: collision with root package name */
    public p9 f402984h;

    /* renamed from: i, reason: collision with root package name */
    public j9 f402985i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k9)) {
            return false;
        }
        k9 k9Var = (k9) fVar;
        return oy0.f.a(Integer.valueOf(this.f402980d), Integer.valueOf(k9Var.f402980d)) && oy0.f.a(this.f402981e, k9Var.f402981e) && oy0.f.a(Integer.valueOf(this.f402982f), Integer.valueOf(k9Var.f402982f)) && oy0.f.a(Integer.valueOf(this.f402983g), Integer.valueOf(k9Var.f402983g)) && oy0.f.a(this.f402984h, k9Var.f402984h) && oy0.f.a(this.f402985i, k9Var.f402985i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402980d);
            String str = this.f402981e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f402982f);
            aVar.e(4, this.f402983g);
            p9 p9Var = this.f402984h;
            if (p9Var != null) {
                aVar.i(5, p9Var.computeSize());
                this.f402984h.writeFields(aVar);
            }
            j9 j9Var = this.f402985i;
            if (j9Var != null) {
                aVar.i(6, j9Var.computeSize());
                this.f402985i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402980d) + 0;
            String str2 = this.f402981e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            int iE2 = iE + gl5.a.e(3, this.f402982f) + gl5.a.e(4, this.f402983g);
            p9 p9Var2 = this.f402984h;
            if (p9Var2 != null) {
                iE2 += gl5.a.i(5, p9Var2.computeSize());
            }
            j9 j9Var2 = this.f402985i;
            return j9Var2 != null ? iE2 + gl5.a.i(6, j9Var2.computeSize()) : iE2;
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
        k9 k9Var = (k9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k9Var.f402980d = aVar3.g(iIntValue);
                return 0;
            case 2:
                k9Var.f402981e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k9Var.f402982f = aVar3.g(iIntValue);
                return 0;
            case 4:
                k9Var.f402983g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    p9 p9Var3 = new p9();
                    if (bArr != null && bArr.length > 0) {
                        p9Var3.parseFrom(bArr);
                    }
                    k9Var.f402984h = p9Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    j9 j9Var3 = new j9();
                    if (bArr2 != null && bArr2.length > 0) {
                        j9Var3.parseFrom(bArr2);
                    }
                    k9Var.f402985i = j9Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
