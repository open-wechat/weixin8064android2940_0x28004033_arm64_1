package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class oi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ri f406579d;

    /* renamed from: e, reason: collision with root package name */
    public String f406580e;

    /* renamed from: f, reason: collision with root package name */
    public String f406581f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oi)) {
            return false;
        }
        oi oiVar = (oi) fVar;
        return oy0.f.a(this.f406579d, oiVar.f406579d) && oy0.f.a(this.f406580e, oiVar.f406580e) && oy0.f.a(this.f406581f, oiVar.f406581f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ri riVar = this.f406579d;
            if (riVar != null) {
                aVar.i(1, riVar.computeSize());
                this.f406579d.writeFields(aVar);
            }
            String str = this.f406580e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f406581f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            ri riVar2 = this.f406579d;
            int i17 = riVar2 != null ? 0 + gl5.a.i(1, riVar2.computeSize()) : 0;
            String str3 = this.f406580e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f406581f;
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
        oi oiVar = (oi) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                oiVar.f406580e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            oiVar.f406581f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            ri riVar3 = new ri();
            if (bArr != null && bArr.length > 0) {
                riVar3.parseFrom(bArr);
            }
            oiVar.f406579d = riVar3;
        }
        return 0;
    }
}
