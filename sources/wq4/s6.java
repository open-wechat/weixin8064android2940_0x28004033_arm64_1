package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class s6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409618d;

    /* renamed from: e, reason: collision with root package name */
    public kt3 f409619e;

    /* renamed from: f, reason: collision with root package name */
    public kt3 f409620f;

    /* renamed from: g, reason: collision with root package name */
    public int f409621g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s6)) {
            return false;
        }
        s6 s6Var = (s6) fVar;
        return oy0.f.a(this.f409618d, s6Var.f409618d) && oy0.f.a(this.f409619e, s6Var.f409619e) && oy0.f.a(this.f409620f, s6Var.f409620f) && oy0.f.a(Integer.valueOf(this.f409621g), Integer.valueOf(s6Var.f409621g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409618d;
            if (str != null) {
                aVar.j(1, str);
            }
            kt3 kt3Var = this.f409619e;
            if (kt3Var != null) {
                aVar.i(2, kt3Var.computeSize());
                this.f409619e.writeFields(aVar);
            }
            kt3 kt3Var2 = this.f409620f;
            if (kt3Var2 != null) {
                aVar.i(3, kt3Var2.computeSize());
                this.f409620f.writeFields(aVar);
            }
            aVar.e(4, this.f409621g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409618d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            kt3 kt3Var3 = this.f409619e;
            if (kt3Var3 != null) {
                iJ += gl5.a.i(2, kt3Var3.computeSize());
            }
            kt3 kt3Var4 = this.f409620f;
            if (kt3Var4 != null) {
                iJ += gl5.a.i(3, kt3Var4.computeSize());
            }
            return iJ + gl5.a.e(4, this.f409621g);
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
        s6 s6Var = (s6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s6Var.f409618d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                kt3 kt3Var5 = new kt3();
                if (bArr != null && bArr.length > 0) {
                    kt3Var5.parseFrom(bArr);
                }
                s6Var.f409619e = kt3Var5;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            s6Var.f409621g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            kt3 kt3Var6 = new kt3();
            if (bArr2 != null && bArr2.length > 0) {
                kt3Var6.parseFrom(bArr2);
            }
            s6Var.f409620f = kt3Var6;
        }
        return 0;
    }
}
