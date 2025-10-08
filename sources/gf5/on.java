package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class on extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public wl f243104d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f243105e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f243106f = new boolean[3];

    static {
        new on();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public on parseFrom(byte[] bArr) {
        return (on) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof on)) {
            return false;
        }
        on onVar = (on) fVar;
        return oy0.f.a(this.f243104d, onVar.f243104d) && oy0.f.a(this.f243105e, onVar.f243105e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new on();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243106f;
        LinkedList linkedList = this.f243105e;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wl wlVar = this.f243104d;
            if (wlVar != null && zArr[1]) {
                aVar.i(1, wlVar.computeSize());
                this.f243104d.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            wl wlVar2 = this.f243104d;
            if (wlVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, wlVar2.computeSize());
            }
            return i17 + gl5.a.g(2, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            linkedList.add(aVar3.k(iIntValue));
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            wl wlVar3 = new wl();
            if (bArr != null && bArr.length > 0) {
                wlVar3.parseFrom(bArr);
            }
            this.f243104d = wlVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
