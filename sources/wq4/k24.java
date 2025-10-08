package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class k24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402829d;

    /* renamed from: e, reason: collision with root package name */
    public String f402830e;

    /* renamed from: f, reason: collision with root package name */
    public om6 f402831f;

    /* renamed from: g, reason: collision with root package name */
    public float f402832g;

    /* renamed from: h, reason: collision with root package name */
    public float f402833h;

    /* renamed from: i, reason: collision with root package name */
    public ne0 f402834i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k24)) {
            return false;
        }
        k24 k24Var = (k24) fVar;
        return oy0.f.a(this.f402829d, k24Var.f402829d) && oy0.f.a(this.f402830e, k24Var.f402830e) && oy0.f.a(this.f402831f, k24Var.f402831f) && oy0.f.a(Float.valueOf(this.f402832g), Float.valueOf(k24Var.f402832g)) && oy0.f.a(Float.valueOf(this.f402833h), Float.valueOf(k24Var.f402833h)) && oy0.f.a(this.f402834i, k24Var.f402834i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402829d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402830e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            om6 om6Var = this.f402831f;
            if (om6Var != null) {
                aVar.i(4, om6Var.computeSize());
                this.f402831f.writeFields(aVar);
            }
            aVar.d(5, this.f402832g);
            aVar.d(6, this.f402833h);
            ne0 ne0Var = this.f402834i;
            if (ne0Var != null) {
                aVar.i(7, ne0Var.computeSize());
                this.f402834i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f402829d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f402830e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            om6 om6Var2 = this.f402831f;
            if (om6Var2 != null) {
                iJ += gl5.a.i(4, om6Var2.computeSize());
            }
            int iD = iJ + gl5.a.d(5, this.f402832g) + gl5.a.d(6, this.f402833h);
            ne0 ne0Var2 = this.f402834i;
            return ne0Var2 != null ? iD + gl5.a.i(7, ne0Var2.computeSize()) : iD;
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
        k24 k24Var = (k24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            k24Var.f402829d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            k24Var.f402830e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                om6 om6Var3 = new om6();
                if (bArr != null && bArr.length > 0) {
                    om6Var3.parseFrom(bArr);
                }
                k24Var.f402831f = om6Var3;
            }
            return 0;
        }
        if (iIntValue == 5) {
            k24Var.f402832g = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 6) {
            k24Var.f402833h = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 7) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ne0 ne0Var3 = new ne0();
            if (bArr2 != null && bArr2.length > 0) {
                ne0Var3.parseFrom(bArr2);
            }
            k24Var.f402834i = ne0Var3;
        }
        return 0;
    }
}
