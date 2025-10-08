package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u73 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411386d;

    /* renamed from: e, reason: collision with root package name */
    public gu4 f411387e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f411388f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u73)) {
            return false;
        }
        u73 u73Var = (u73) fVar;
        return oy0.f.a(this.BaseRequest, u73Var.BaseRequest) && oy0.f.a(this.f411386d, u73Var.f411386d) && oy0.f.a(this.f411387e, u73Var.f411387e) && oy0.f.a(Boolean.valueOf(this.f411388f), Boolean.valueOf(u73Var.f411388f));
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
            String str = this.f411386d;
            if (str != null) {
                aVar.j(2, str);
            }
            gu4 gu4Var = this.f411387e;
            if (gu4Var != null) {
                aVar.i(3, gu4Var.computeSize());
                this.f411387e.writeFields(aVar);
            }
            aVar.a(4, this.f411388f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f411386d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            gu4 gu4Var2 = this.f411387e;
            if (gu4Var2 != null) {
                i17 += gl5.a.i(3, gu4Var2.computeSize());
            }
            return i17 + gl5.a.a(4, this.f411388f);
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
        u73 u73Var = (u73) objArr[1];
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
                u73Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            u73Var.f411386d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            u73Var.f411388f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            gu4 gu4Var3 = new gu4();
            if (bArr2 != null && bArr2.length > 0) {
                gu4Var3.parseFrom(bArr2);
            }
            u73Var.f411387e = gu4Var3;
        }
        return 0;
    }
}
