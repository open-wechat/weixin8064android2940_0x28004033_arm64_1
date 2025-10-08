package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ue4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411564d;

    /* renamed from: e, reason: collision with root package name */
    public String f411565e;

    /* renamed from: f, reason: collision with root package name */
    public t86 f411566f;

    /* renamed from: g, reason: collision with root package name */
    public String f411567g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ue4)) {
            return false;
        }
        ue4 ue4Var = (ue4) fVar;
        return oy0.f.a(this.BaseRequest, ue4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f411564d), Integer.valueOf(ue4Var.f411564d)) && oy0.f.a(this.f411565e, ue4Var.f411565e) && oy0.f.a(this.f411566f, ue4Var.f411566f) && oy0.f.a(this.f411567g, ue4Var.f411567g);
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
            aVar.e(2, this.f411564d);
            String str = this.f411565e;
            if (str != null) {
                aVar.j(3, str);
            }
            t86 t86Var = this.f411566f;
            if (t86Var != null) {
                aVar.i(4, t86Var.computeSize());
                this.f411566f.writeFields(aVar);
            }
            String str2 = this.f411567g;
            if (str2 != null) {
                aVar.j(100, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411564d);
            String str3 = this.f411565e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            t86 t86Var2 = this.f411566f;
            if (t86Var2 != null) {
                i17 += gl5.a.i(4, t86Var2.computeSize());
            }
            String str4 = this.f411567g;
            return str4 != null ? i17 + gl5.a.j(100, str4) : i17;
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
        ue4 ue4Var = (ue4) objArr[1];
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
                ue4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ue4Var.f411564d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ue4Var.f411565e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 100) {
                return -1;
            }
            ue4Var.f411567g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            t86 t86Var3 = new t86();
            if (bArr2 != null && bArr2.length > 0) {
                t86Var3.parseFrom(bArr2);
            }
            ue4Var.f411566f = t86Var3;
        }
        return 0;
    }
}
