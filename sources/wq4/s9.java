package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class s9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public wb4 f409704d;

    /* renamed from: e, reason: collision with root package name */
    public String f409705e;

    /* renamed from: f, reason: collision with root package name */
    public String f409706f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s9)) {
            return false;
        }
        s9 s9Var = (s9) fVar;
        return oy0.f.a(this.f409704d, s9Var.f409704d) && oy0.f.a(this.f409705e, s9Var.f409705e) && oy0.f.a(this.f409706f, s9Var.f409706f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wb4 wb4Var = this.f409704d;
            if (wb4Var != null) {
                aVar.i(1, wb4Var.computeSize());
                this.f409704d.writeFields(aVar);
            }
            String str = this.f409705e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409706f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            wb4 wb4Var2 = this.f409704d;
            int i17 = wb4Var2 != null ? 0 + gl5.a.i(1, wb4Var2.computeSize()) : 0;
            String str3 = this.f409705e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f409706f;
            return str4 != null ? i17 + gl5.a.j(3, str4) : i17;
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
        s9 s9Var = (s9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                s9Var.f409705e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            s9Var.f409706f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            wb4 wb4Var3 = new wb4();
            if (bArr != null && bArr.length > 0) {
                wb4Var3.parseFrom(bArr);
            }
            s9Var.f409704d = wb4Var3;
        }
        return 0;
    }
}
