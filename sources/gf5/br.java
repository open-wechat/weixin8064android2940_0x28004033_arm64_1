package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class br extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public zq f238675d;

    /* renamed from: e, reason: collision with root package name */
    public yq f238676e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f238677f = new boolean[3];

    static {
        new br();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public br parseFrom(byte[] bArr) {
        return (br) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof br)) {
            return false;
        }
        br brVar = (br) fVar;
        return oy0.f.a(this.f238675d, brVar.f238675d) && oy0.f.a(this.f238676e, brVar.f238676e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new br();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238677f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            zq zqVar = this.f238675d;
            if (zqVar != null && zArr[1]) {
                aVar.i(1, zqVar.computeSize());
                this.f238675d.writeFields(aVar);
            }
            yq yqVar = this.f238676e;
            if (yqVar != null && zArr[2]) {
                aVar.i(2, yqVar.computeSize());
                this.f238676e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            zq zqVar2 = this.f238675d;
            if (zqVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, zqVar2.computeSize());
            }
            yq yqVar2 = this.f238676e;
            return (yqVar2 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, yqVar2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                zq zqVar3 = new zq();
                if (bArr != null && bArr.length > 0) {
                    zqVar3.parseFrom(bArr);
                }
                this.f238675d = zqVar3;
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
            yq yqVar3 = new yq();
            if (bArr2 != null && bArr2.length > 0) {
                yqVar3.parseFrom(bArr2);
            }
            this.f238676e = yqVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
