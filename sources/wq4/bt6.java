package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bt6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f395912d;

    /* renamed from: e */
    public ct6 f395913e;

    /* renamed from: f */
    public dt6 f395914f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bt6)) {
            return false;
        }
        bt6 bt6Var = (bt6) fVar;
        return oy0.f.a(Integer.valueOf(this.f395912d), Integer.valueOf(bt6Var.f395912d)) && oy0.f.a(this.f395913e, bt6Var.f395913e) && oy0.f.a(this.f395914f, bt6Var.f395914f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395912d);
            ct6 ct6Var = this.f395913e;
            if (ct6Var != null) {
                aVar.i(2, ct6Var.computeSize());
                this.f395913e.writeFields(aVar);
            }
            dt6 dt6Var = this.f395914f;
            if (dt6Var != null) {
                aVar.i(3, dt6Var.computeSize());
                this.f395914f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395912d) + 0;
            ct6 ct6Var2 = this.f395913e;
            if (ct6Var2 != null) {
                iE += gl5.a.i(2, ct6Var2.computeSize());
            }
            dt6 dt6Var2 = this.f395914f;
            return dt6Var2 != null ? iE + gl5.a.i(3, dt6Var2.computeSize()) : iE;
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
        bt6 bt6Var = (bt6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bt6Var.f395912d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ct6 ct6Var3 = new ct6();
                if (bArr != null && bArr.length > 0) {
                    ct6Var3.parseFrom(bArr);
                }
                bt6Var.f395913e = ct6Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            dt6 dt6Var3 = new dt6();
            if (bArr2 != null && bArr2.length > 0) {
                dt6Var3.parseFrom(bArr2);
            }
            bt6Var.f395914f = dt6Var3;
        }
        return 0;
    }
}
