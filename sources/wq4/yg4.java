package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class yg4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415166d;

    /* renamed from: e, reason: collision with root package name */
    public String f415167e;

    /* renamed from: f, reason: collision with root package name */
    public String f415168f;

    /* renamed from: g, reason: collision with root package name */
    public i72 f415169g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yg4)) {
            return false;
        }
        yg4 yg4Var = (yg4) fVar;
        return oy0.f.a(this.f415166d, yg4Var.f415166d) && oy0.f.a(this.f415167e, yg4Var.f415167e) && oy0.f.a(this.f415168f, yg4Var.f415168f) && oy0.f.a(this.f415169g, yg4Var.f415169g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415166d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415167e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f415168f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            i72 i72Var = this.f415169g;
            if (i72Var != null) {
                aVar.i(4, i72Var.computeSize());
                this.f415169g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f415166d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f415167e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f415168f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            i72 i72Var2 = this.f415169g;
            return i72Var2 != null ? iJ + gl5.a.i(4, i72Var2.computeSize()) : iJ;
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
        yg4 yg4Var = (yg4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yg4Var.f415166d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yg4Var.f415167e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            yg4Var.f415168f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            i72 i72Var3 = new i72();
            if (bArr != null && bArr.length > 0) {
                i72Var3.parseFrom(bArr);
            }
            yg4Var.f415169g = i72Var3;
        }
        return 0;
    }
}
