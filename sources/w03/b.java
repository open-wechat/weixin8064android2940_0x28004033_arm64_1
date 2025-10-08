package w03;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b extends f {

    /* renamed from: d */
    public LinkedList f388252d = new LinkedList();

    /* renamed from: e */
    public String f388253e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f388252d, bVar.f388252d) && oy0.f.a(this.f388253e, bVar.f388253e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f388252d);
            String str = this.f388253e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f388252d) + 0;
            String str2 = this.f388253e;
            return str2 != null ? iG + gl5.a.j(2, str2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f388252d.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            bVar.f388253e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            a aVar4 = new a();
            if (bArr2 != null && bArr2.length > 0) {
                aVar4.parseFrom(bArr2);
            }
            bVar.f388252d.add(aVar4);
        }
        return 0;
    }
}
