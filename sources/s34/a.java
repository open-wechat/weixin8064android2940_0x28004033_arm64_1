package s34;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import wq4.f76;

/* loaded from: classes4.dex */
public class a extends f {

    /* renamed from: d */
    public String f351684d;

    /* renamed from: e */
    public LinkedList f351685e = new LinkedList();

    /* renamed from: f */
    public int f351686f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f351684d, aVar.f351684d) && oy0.f.a(this.f351685e, aVar.f351685e) && oy0.f.a(Integer.valueOf(this.f351686f), Integer.valueOf(aVar.f351686f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f351684d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.f351685e);
            aVar.e(3, this.f351686f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f351684d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, this.f351685e) + gl5.a.e(3, this.f351686f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f351685e.clear();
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aVar4.f351684d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            aVar4.f351686f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            f76 f76Var = new f76();
            if (bArr2 != null && bArr2.length > 0) {
                f76Var.parseFrom(bArr2);
            }
            aVar4.f351685e.add(f76Var);
        }
        return 0;
    }
}
