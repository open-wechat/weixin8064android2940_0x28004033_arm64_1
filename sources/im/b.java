package im;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b extends f {

    /* renamed from: d, reason: collision with root package name */
    public c f270831d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f270832e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f270833f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f270831d, bVar.f270831d) && oy0.f.a(this.f270832e, bVar.f270832e) && oy0.f.a(this.f270833f, bVar.f270833f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f270833f;
        LinkedList linkedList2 = this.f270832e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c cVar = this.f270831d;
            if (cVar != null) {
                aVar.i(1, cVar.computeSize());
                this.f270831d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            c cVar2 = this.f270831d;
            return (cVar2 != null ? 0 + gl5.a.i(1, cVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                c cVar3 = new c();
                if (bArr2 != null && bArr2.length > 0) {
                    cVar3.parseFrom(bArr2);
                }
                bVar.f270831d = cVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                c cVar4 = new c();
                if (bArr3 != null && bArr3.length > 0) {
                    cVar4.parseFrom(bArr3);
                }
                bVar.f270832e.add(cVar4);
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            a aVar4 = new a();
            if (bArr4 != null && bArr4.length > 0) {
                aVar4.parseFrom(bArr4);
            }
            bVar.f270833f.add(aVar4);
        }
        return 0;
    }
}
