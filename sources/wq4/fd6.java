package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fd6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398998d;

    /* renamed from: e, reason: collision with root package name */
    public int f398999e;

    /* renamed from: f, reason: collision with root package name */
    public gd6 f399000f;

    /* renamed from: g, reason: collision with root package name */
    public int f399001g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fd6)) {
            return false;
        }
        fd6 fd6Var = (fd6) fVar;
        return oy0.f.a(this.f398998d, fd6Var.f398998d) && oy0.f.a(Integer.valueOf(this.f398999e), Integer.valueOf(fd6Var.f398999e)) && oy0.f.a(this.f399000f, fd6Var.f399000f) && oy0.f.a(Integer.valueOf(this.f399001g), Integer.valueOf(fd6Var.f399001g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398998d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398999e);
            gd6 gd6Var = this.f399000f;
            if (gd6Var != null) {
                aVar.i(3, gd6Var.computeSize());
                this.f399000f.writeFields(aVar);
            }
            aVar.e(4, this.f399001g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f398998d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f398999e);
            gd6 gd6Var2 = this.f399000f;
            if (gd6Var2 != null) {
                iJ += gl5.a.i(3, gd6Var2.computeSize());
            }
            return iJ + gl5.a.e(4, this.f399001g);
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
        fd6 fd6Var = (fd6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fd6Var.f398998d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fd6Var.f398999e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            fd6Var.f399001g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            gd6 gd6Var3 = new gd6();
            if (bArr != null && bArr.length > 0) {
                gd6Var3.parseFrom(bArr);
            }
            fd6Var.f399000f = gd6Var3;
        }
        return 0;
    }
}
