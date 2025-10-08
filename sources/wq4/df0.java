package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class df0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public yy6 f397334d;

    /* renamed from: e */
    public long f397335e;

    /* renamed from: f */
    public long f397336f;

    /* renamed from: g */
    public String f397337g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof df0)) {
            return false;
        }
        df0 df0Var = (df0) fVar;
        return oy0.f.a(this.f397334d, df0Var.f397334d) && oy0.f.a(Long.valueOf(this.f397335e), Long.valueOf(df0Var.f397335e)) && oy0.f.a(Long.valueOf(this.f397336f), Long.valueOf(df0Var.f397336f)) && oy0.f.a(this.f397337g, df0Var.f397337g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yy6 yy6Var = this.f397334d;
            if (yy6Var != null) {
                aVar.i(1, yy6Var.computeSize());
                this.f397334d.writeFields(aVar);
            }
            aVar.h(2, this.f397335e);
            aVar.h(3, this.f397336f);
            String str = this.f397337g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            yy6 yy6Var2 = this.f397334d;
            int i17 = (yy6Var2 != null ? 0 + gl5.a.i(1, yy6Var2.computeSize()) : 0) + gl5.a.h(2, this.f397335e) + gl5.a.h(3, this.f397336f);
            String str2 = this.f397337g;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        df0 df0Var = (df0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                df0Var.f397335e = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                df0Var.f397336f = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            df0Var.f397337g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            yy6 yy6Var3 = new yy6();
            if (bArr != null && bArr.length > 0) {
                yy6Var3.parseFrom(bArr);
            }
            df0Var.f397334d = yy6Var3;
        }
        return 0;
    }
}
