package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public s27 f394420d;

    /* renamed from: e, reason: collision with root package name */
    public String f394421e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a37)) {
            return false;
        }
        a37 a37Var = (a37) fVar;
        return oy0.f.a(this.f394420d, a37Var.f394420d) && oy0.f.a(this.f394421e, a37Var.f394421e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s27 s27Var = this.f394420d;
            if (s27Var != null) {
                aVar.i(1, s27Var.computeSize());
                this.f394420d.writeFields(aVar);
            }
            String str = this.f394421e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            s27 s27Var2 = this.f394420d;
            int i17 = s27Var2 != null ? 0 + gl5.a.i(1, s27Var2.computeSize()) : 0;
            String str2 = this.f394421e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        a37 a37Var = (a37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            a37Var.f394421e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            s27 s27Var3 = new s27();
            if (bArr != null && bArr.length > 0) {
                s27Var3.parseFrom(bArr);
            }
            a37Var.f394420d = s27Var3;
        }
        return 0;
    }
}
