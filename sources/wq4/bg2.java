package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bg2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f395542d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public f61 f395543e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bg2)) {
            return false;
        }
        bg2 bg2Var = (bg2) fVar;
        return oy0.f.a(this.f395542d, bg2Var.f395542d) && oy0.f.a(this.f395543e, bg2Var.f395543e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395542d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            f61 f61Var = this.f395543e;
            if (f61Var != null) {
                aVar.i(2, f61Var.computeSize());
                this.f395543e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            f61 f61Var2 = this.f395543e;
            return f61Var2 != null ? iG + gl5.a.i(2, f61Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        bg2 bg2Var = (bg2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ag2 ag2Var = new ag2();
                if (bArr2 != null && bArr2.length > 0) {
                    ag2Var.parseFrom(bArr2);
                }
                bg2Var.f395542d.add(ag2Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            f61 f61Var3 = new f61();
            if (bArr3 != null && bArr3.length > 0) {
                f61Var3.parseFrom(bArr3);
            }
            bg2Var.f395543e = f61Var3;
        }
        return 0;
    }
}
