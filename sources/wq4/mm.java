package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class mm extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public j10 f405015d;

    /* renamed from: e, reason: collision with root package name */
    public l10 f405016e;

    /* renamed from: f, reason: collision with root package name */
    public e10 f405017f;

    /* renamed from: g, reason: collision with root package name */
    public int f405018g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mm)) {
            return false;
        }
        mm mmVar = (mm) fVar;
        return oy0.f.a(this.BaseRequest, mmVar.BaseRequest) && oy0.f.a(this.f405015d, mmVar.f405015d) && oy0.f.a(this.f405016e, mmVar.f405016e) && oy0.f.a(this.f405017f, mmVar.f405017f) && oy0.f.a(Integer.valueOf(this.f405018g), Integer.valueOf(mmVar.f405018g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            j10 j10Var = this.f405015d;
            if (j10Var != null) {
                aVar.i(2, j10Var.computeSize());
                this.f405015d.writeFields(aVar);
            }
            l10 l10Var = this.f405016e;
            if (l10Var != null) {
                aVar.i(3, l10Var.computeSize());
                this.f405016e.writeFields(aVar);
            }
            e10 e10Var = this.f405017f;
            if (e10Var != null) {
                aVar.i(4, e10Var.computeSize());
                this.f405017f.writeFields(aVar);
            }
            aVar.e(5, this.f405018g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            j10 j10Var2 = this.f405015d;
            if (j10Var2 != null) {
                i17 += gl5.a.i(2, j10Var2.computeSize());
            }
            l10 l10Var2 = this.f405016e;
            if (l10Var2 != null) {
                i17 += gl5.a.i(3, l10Var2.computeSize());
            }
            e10 e10Var2 = this.f405017f;
            if (e10Var2 != null) {
                i17 += gl5.a.i(4, e10Var2.computeSize());
            }
            return i17 + gl5.a.e(5, this.f405018g);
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
        mm mmVar = (mm) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                mmVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                j10 j10Var3 = new j10();
                if (bArr2 != null && bArr2.length > 0) {
                    j10Var3.parseFrom(bArr2);
                }
                mmVar.f405015d = j10Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                l10 l10Var3 = new l10();
                if (bArr3 != null && bArr3.length > 0) {
                    l10Var3.parseFrom(bArr3);
                }
                mmVar.f405016e = l10Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            mmVar.f405018g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            e10 e10Var3 = new e10();
            if (bArr4 != null && bArr4.length > 0) {
                e10Var3.parseFrom(bArr4);
            }
            mmVar.f405017f = e10Var3;
        }
        return 0;
    }
}
