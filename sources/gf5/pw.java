package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public jx f243488d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f243489e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f243490f = new boolean[3];

    static {
        new pw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pw parseFrom(byte[] bArr) {
        return (pw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pw)) {
            return false;
        }
        pw pwVar = (pw) fVar;
        return oy0.f.a(this.f243488d, pwVar.f243488d) && oy0.f.a(this.f243489e, pwVar.f243489e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243490f;
        LinkedList linkedList = this.f243489e;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jx jxVar = this.f243488d;
            if (jxVar != null && zArr[1]) {
                aVar.i(1, jxVar.computeSize());
                this.f243488d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            jx jxVar2 = this.f243488d;
            if (jxVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jxVar2.computeSize());
            }
            return i17 + gl5.a.g(2, 8, linkedList);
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jx jxVar3 = new jx();
                if (bArr != null && bArr.length > 0) {
                    jxVar3.parseFrom(bArr);
                }
                this.f243488d = jxVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            qw qwVar = new qw();
            if (bArr2 != null && bArr2.length > 0) {
                qwVar.parseFrom(bArr2);
            }
            linkedList.add(qwVar);
        }
        zArr[2] = true;
        return 0;
    }
}
