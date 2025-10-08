package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public yi f246679d;

    /* renamed from: e, reason: collision with root package name */
    public cj f246680e;

    /* renamed from: f, reason: collision with root package name */
    public aj f246681f;

    /* renamed from: g, reason: collision with root package name */
    public xi f246682g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246683h = new boolean[5];

    static {
        new zi();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zi parseFrom(byte[] bArr) {
        return (zi) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zi)) {
            return false;
        }
        zi ziVar = (zi) fVar;
        return oy0.f.a(this.f246679d, ziVar.f246679d) && oy0.f.a(this.f246680e, ziVar.f246680e) && oy0.f.a(this.f246681f, ziVar.f246681f) && oy0.f.a(this.f246682g, ziVar.f246682g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zi();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246683h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yi yiVar = this.f246679d;
            if (yiVar != null && zArr[1]) {
                aVar.e(1, yiVar.f246405d);
            }
            cj cjVar = this.f246680e;
            if (cjVar != null && zArr[2]) {
                aVar.i(2, cjVar.computeSize());
                this.f246680e.writeFields(aVar);
            }
            aj ajVar = this.f246681f;
            if (ajVar != null && zArr[3]) {
                aVar.i(3, ajVar.computeSize());
                this.f246681f.writeFields(aVar);
            }
            xi xiVar = this.f246682g;
            if (xiVar != null && zArr[4]) {
                aVar.i(4, xiVar.computeSize());
                this.f246682g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            yi yiVar2 = this.f246679d;
            if (yiVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.e(1, yiVar2.f246405d);
            }
            cj cjVar2 = this.f246680e;
            if (cjVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, cjVar2.computeSize());
            }
            aj ajVar2 = this.f246681f;
            if (ajVar2 != null && zArr[3]) {
                i17 += gl5.a.i(3, ajVar2.computeSize());
            }
            xi xiVar2 = this.f246682g;
            return (xiVar2 == null || !zArr[4]) ? i17 : i17 + gl5.a.i(4, xiVar2.computeSize());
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
            int iG = aVar3.g(iIntValue);
            this.f246679d = iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? null : yi.KTV : yi.Game : yi.VoiceRoom : yi.PkBattle;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                cj cjVar3 = new cj();
                if (bArr != null && bArr.length > 0) {
                    cjVar3.parseFrom(bArr);
                }
                this.f246680e = cjVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                aj ajVar3 = new aj();
                if (bArr2 != null && bArr2.length > 0) {
                    ajVar3.parseFrom(bArr2);
                }
                this.f246681f = ajVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            xi xiVar3 = new xi();
            if (bArr3 != null && bArr3.length > 0) {
                xiVar3.parseFrom(bArr3);
            }
            this.f246682g = xiVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
