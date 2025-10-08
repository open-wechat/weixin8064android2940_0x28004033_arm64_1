package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class sz3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public rz3 f410318d;

    /* renamed from: e */
    public String f410319e;

    /* renamed from: f */
    public String f410320f;

    /* renamed from: g */
    public String f410321g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sz3)) {
            return false;
        }
        sz3 sz3Var = (sz3) fVar;
        return oy0.f.a(this.f410318d, sz3Var.f410318d) && oy0.f.a(this.f410319e, sz3Var.f410319e) && oy0.f.a(this.f410320f, sz3Var.f410320f) && oy0.f.a(this.f410321g, sz3Var.f410321g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            rz3 rz3Var = this.f410318d;
            if (rz3Var != null) {
                aVar.i(1, rz3Var.computeSize());
                this.f410318d.writeFields(aVar);
            }
            String str = this.f410319e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410320f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410321g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            rz3 rz3Var2 = this.f410318d;
            int i17 = rz3Var2 != null ? 0 + gl5.a.i(1, rz3Var2.computeSize()) : 0;
            String str4 = this.f410319e;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f410320f;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f410321g;
            return str6 != null ? i17 + gl5.a.j(4, str6) : i17;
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
        sz3 sz3Var = (sz3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                sz3Var.f410319e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                sz3Var.f410320f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            sz3Var.f410321g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            rz3 rz3Var3 = new rz3();
            if (bArr != null && bArr.length > 0) {
                rz3Var3.parseFrom(bArr);
            }
            sz3Var.f410318d = rz3Var3;
        }
        return 0;
    }
}
