package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class dr extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f397520d;

    /* renamed from: e */
    public FinderJumpInfo f397521e;

    /* renamed from: f */
    public boolean f397522f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dr)) {
            return false;
        }
        dr drVar = (dr) fVar;
        return oy0.f.a(Integer.valueOf(this.f397520d), Integer.valueOf(drVar.f397520d)) && oy0.f.a(this.f397521e, drVar.f397521e) && oy0.f.a(Boolean.valueOf(this.f397522f), Boolean.valueOf(drVar.f397522f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397520d);
            FinderJumpInfo finderJumpInfo = this.f397521e;
            if (finderJumpInfo != null) {
                aVar.i(2, finderJumpInfo.computeSize());
                this.f397521e.writeFields(aVar);
            }
            aVar.a(3, this.f397522f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397520d) + 0;
            FinderJumpInfo finderJumpInfo2 = this.f397521e;
            if (finderJumpInfo2 != null) {
                iE += gl5.a.i(2, finderJumpInfo2.computeSize());
            }
            return iE + gl5.a.a(3, this.f397522f);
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
        dr drVar = (dr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            drVar.f397520d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            drVar.f397522f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            FinderJumpInfo finderJumpInfo3 = new FinderJumpInfo();
            if (bArr != null && bArr.length > 0) {
                finderJumpInfo3.parseFrom(bArr);
            }
            drVar.f397521e = finderJumpInfo3;
        }
        return 0;
    }
}
