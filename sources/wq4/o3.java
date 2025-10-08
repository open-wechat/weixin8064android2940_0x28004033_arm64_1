package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class o3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public b4 f406211d;

    /* renamed from: e */
    public String f406212e;

    /* renamed from: f */
    public long f406213f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f406214g;

    /* renamed from: h */
    public boolean f406215h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) fVar;
        return oy0.f.a(this.f406211d, o3Var.f406211d) && oy0.f.a(this.f406212e, o3Var.f406212e) && oy0.f.a(Long.valueOf(this.f406213f), Long.valueOf(o3Var.f406213f)) && oy0.f.a(this.f406214g, o3Var.f406214g) && oy0.f.a(Boolean.valueOf(this.f406215h), Boolean.valueOf(o3Var.f406215h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            b4 b4Var = this.f406211d;
            if (b4Var != null) {
                aVar.i(1, b4Var.computeSize());
                this.f406211d.writeFields(aVar);
            }
            String str = this.f406212e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f406213f);
            com.tencent.mm.protobuf.g gVar = this.f406214g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.a(5, this.f406215h);
            return 0;
        }
        if (i16 == 1) {
            b4 b4Var2 = this.f406211d;
            int i17 = b4Var2 != null ? 0 + gl5.a.i(1, b4Var2.computeSize()) : 0;
            String str2 = this.f406212e;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iH = i17 + gl5.a.h(3, this.f406213f);
            com.tencent.mm.protobuf.g gVar2 = this.f406214g;
            if (gVar2 != null) {
                iH += gl5.a.b(4, gVar2);
            }
            return iH + gl5.a.a(5, this.f406215h);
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
        o3 o3Var = (o3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                b4 b4Var3 = new b4();
                if (bArr != null && bArr.length > 0) {
                    b4Var3.parseFrom(bArr);
                }
                o3Var.f406211d = b4Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            o3Var.f406212e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o3Var.f406213f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            o3Var.f406214g = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        o3Var.f406215h = aVar3.c(iIntValue);
        return 0;
    }
}
