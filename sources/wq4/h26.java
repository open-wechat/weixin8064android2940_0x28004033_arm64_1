package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h26 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f400487d;

    /* renamed from: e, reason: collision with root package name */
    public int f400488e;

    /* renamed from: f, reason: collision with root package name */
    public i26 f400489f;

    /* renamed from: g, reason: collision with root package name */
    public i26 f400490g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h26)) {
            return false;
        }
        h26 h26Var = (h26) fVar;
        return oy0.f.a(Long.valueOf(this.f400487d), Long.valueOf(h26Var.f400487d)) && oy0.f.a(Integer.valueOf(this.f400488e), Integer.valueOf(h26Var.f400488e)) && oy0.f.a(this.f400489f, h26Var.f400489f) && oy0.f.a(this.f400490g, h26Var.f400490g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f400487d);
            aVar.e(2, this.f400488e);
            i26 i26Var = this.f400489f;
            if (i26Var != null) {
                aVar.i(3, i26Var.computeSize());
                this.f400489f.writeFields(aVar);
            }
            i26 i26Var2 = this.f400490g;
            if (i26Var2 != null) {
                aVar.i(4, i26Var2.computeSize());
                this.f400490g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f400487d) + 0 + gl5.a.e(2, this.f400488e);
            i26 i26Var3 = this.f400489f;
            if (i26Var3 != null) {
                iH += gl5.a.i(3, i26Var3.computeSize());
            }
            i26 i26Var4 = this.f400490g;
            return i26Var4 != null ? iH + gl5.a.i(4, i26Var4.computeSize()) : iH;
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
        h26 h26Var = (h26) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h26Var.f400487d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h26Var.f400488e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                i26 i26Var5 = new i26();
                if (bArr != null && bArr.length > 0) {
                    i26Var5.parseFrom(bArr);
                }
                h26Var.f400489f = i26Var5;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            i26 i26Var6 = new i26();
            if (bArr2 != null && bArr2.length > 0) {
                i26Var6.parseFrom(bArr2);
            }
            h26Var.f400490g = i26Var6;
        }
        return 0;
    }
}
