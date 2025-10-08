package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bq0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f395813d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f395814e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public e54 f395815f;

    /* renamed from: g, reason: collision with root package name */
    public f61 f395816g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bq0)) {
            return false;
        }
        bq0 bq0Var = (bq0) fVar;
        return oy0.f.a(this.f395813d, bq0Var.f395813d) && oy0.f.a(this.f395814e, bq0Var.f395814e) && oy0.f.a(this.f395815f, bq0Var.f395815f) && oy0.f.a(this.f395816g, bq0Var.f395816g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395814e;
        LinkedList linkedList2 = this.f395813d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            aVar.g(2, 8, linkedList);
            e54 e54Var = this.f395815f;
            if (e54Var != null) {
                aVar.i(3, e54Var.computeSize());
                this.f395815f.writeFields(aVar);
            }
            f61 f61Var = this.f395816g;
            if (f61Var != null) {
                aVar.i(4, f61Var.computeSize());
                this.f395816g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0 + gl5.a.g(2, 8, linkedList);
            e54 e54Var2 = this.f395815f;
            if (e54Var2 != null) {
                iG += gl5.a.i(3, e54Var2.computeSize());
            }
            f61 f61Var2 = this.f395816g;
            return f61Var2 != null ? iG + gl5.a.i(4, f61Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        bq0 bq0Var = (bq0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                FinderObject finderObject = new FinderObject();
                if (bArr2 != null && bArr2.length > 0) {
                    finderObject.parseFrom(bArr2);
                }
                bq0Var.f395813d.add(finderObject);
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                l54 l54Var = new l54();
                if (bArr3 != null && bArr3.length > 0) {
                    l54Var.parseFrom(bArr3);
                }
                bq0Var.f395814e.add(l54Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                e54 e54Var3 = new e54();
                if (bArr4 != null && bArr4.length > 0) {
                    e54Var3.parseFrom(bArr4);
                }
                bq0Var.f395815f = e54Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
            f61 f61Var3 = new f61();
            if (bArr5 != null && bArr5.length > 0) {
                f61Var3.parseFrom(bArr5);
            }
            bq0Var.f395816g = f61Var3;
        }
        return 0;
    }
}
