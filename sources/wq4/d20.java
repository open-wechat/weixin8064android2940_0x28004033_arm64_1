package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class d20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f396979d;

    /* renamed from: e */
    public String f396980e;

    /* renamed from: f */
    public LinkedList f396981f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d20)) {
            return false;
        }
        d20 d20Var = (d20) fVar;
        return oy0.f.a(this.f396979d, d20Var.f396979d) && oy0.f.a(this.f396980e, d20Var.f396980e) && oy0.f.a(this.f396981f, d20Var.f396981f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396979d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396980e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, this.f396981f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f396979d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f396980e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 8, this.f396981f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396981f.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        d20 d20Var = (d20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d20Var.f396979d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d20Var.f396980e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            rb4 rb4Var = new rb4();
            if (bArr2 != null && bArr2.length > 0) {
                rb4Var.parseFrom(bArr2);
            }
            d20Var.f396981f.add(rb4Var);
        }
        return 0;
    }
}
